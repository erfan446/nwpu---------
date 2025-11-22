package com.university.consult.gui;

import com.university.consult.export.*;
import com.university.consult.model.*;
import com.university.consult.repository.*;
import com.university.consult.util.Validator;
import com.university.consult.exception.InputValidationException;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.time.LocalDateTime;

public class MainFrame extends JFrame {
    private final ConsultantRepository consultantRepo;
    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;
    private final ConsultRecordRepository recordRepo;

    private final DefaultTableModel consultantTableModel = new DefaultTableModel(new String[]{"类型","姓名","身份证号","电话","简介"},0);
    private final DefaultTableModel roomTableModel = new DefaultTableModel(new String[]{"编号","校区","楼宇","房间号"},0);
    private final DefaultTableModel studentTableModel = new DefaultTableModel(new String[]{"学号","姓名","性别","学院","电话","生日"},0);
    private final DefaultTableModel recordTableModel = new DefaultTableModel(new String[]{"ID","咨询师","学生","咨询室","开始","结束","问题","结论"},0);

    public MainFrame(ConsultantRepository c, StudentRepository s, RoomRepository r, ConsultRecordRepository cr) {
        super("就业咨询预约系统 GUI");
        this.consultantRepo = c; this.studentRepo = s; this.roomRepo = r; this.recordRepo = cr;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000,600);
        setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane();
        tabs.add("咨询师", buildConsultantPanel());
        tabs.add("咨询室", buildRoomPanel());
        tabs.add("学生", buildStudentPanel());
        tabs.add("预约", buildAppointmentPanel());
        tabs.add("记录", buildRecordPanel());
        tabs.add("导出", buildExportPanel());
        refreshAllTables();
        setContentPane(tabs);
    }

    private JPanel buildConsultantPanel() {
        JTable table = new JTable(consultantTableModel);
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private JPanel buildRoomPanel() {
        JTable table = new JTable(roomTableModel);
        JPanel p = new JPanel(new BorderLayout());
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private JPanel buildStudentPanel() {
        JPanel form = new JPanel(new GridLayout(0,2,5,5));
        JTextField sid = new JTextField();
        JTextField name = new JTextField();
        JComboBox<Gender> gender = new JComboBox<>(Gender.values());
        JTextField college = new JTextField();
        JTextField phone = new JTextField();
        JTextField birthday = new JTextField("2000-01-01");
        form.add(new JLabel("学号")); form.add(sid);
        form.add(new JLabel("姓名")); form.add(name);
        form.add(new JLabel("性别")); form.add(gender);
        form.add(new JLabel("学院")); form.add(college);
        form.add(new JLabel("电话")); form.add(phone);
        form.add(new JLabel("生日")); form.add(birthday);
        JButton addBtn = new JButton("添加学生");
        addBtn.addActionListener(e -> {
            try {
                Student st = new Student(
                        Validator.requireNonEmpty(sid.getText(), "学号"),
                        Validator.requireNonEmpty(name.getText(), "姓名"),
                        (Gender) gender.getSelectedItem(),
                        Validator.requireNonEmpty(college.getText(), "学院"),
                        Validator.requireNonEmpty(phone.getText(), "电话"),
                        Validator.parseDate(birthday.getText(), "生日")
                );
                studentRepo.add(st);
                refreshStudents();
                JOptionPane.showMessageDialog(this, "学生添加成功");
            } catch (InputValidationException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        });
        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(addBtn, BorderLayout.SOUTH);
        JTable table = new JTable(studentTableModel);
        JPanel p = new JPanel(new BorderLayout());
        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private JPanel buildAppointmentPanel() {
        JPanel form = new JPanel(new GridLayout(0,2,5,5));
        JTextField studentName = new JTextField();
        JTextField consultantName = new JTextField();
        JTextField roomCode = new JTextField();
        JTextField startTime = new JTextField("2025-01-01 09:00");
        form.add(new JLabel("学生姓名")); form.add(studentName);
        form.add(new JLabel("咨询师姓名")); form.add(consultantName);
        form.add(new JLabel("咨询室编号")); form.add(roomCode);
        form.add(new JLabel("开始时间")); form.add(startTime);
        JButton createBtn = new JButton("预约");
        createBtn.addActionListener(e -> {
            try {
                Student stu = studentRepo.findByName(Validator.requireNonEmpty(studentName.getText(), "学生姓名"));
                if (stu == null) throw new InputValidationException("学生不存在");
                Consultant con = consultantRepo.findByName(Validator.requireNonEmpty(consultantName.getText(), "咨询师姓名"));
                if (con == null) throw new InputValidationException("咨询师不存在");
                Room room = roomRepo.findByCode(Validator.requireNonEmpty(roomCode.getText(), "咨询室编号"));
                if (room == null) throw new InputValidationException("咨询室不存在");
                LocalDateTime st = Validator.parseDateTime(startTime.getText(), "开始时间");
                ConsultRecord cr = recordRepo.createRecord(con, stu, room, st);
                refreshRecords();
                JOptionPane.showMessageDialog(this, "预约成功, ID=" + cr.getId());
            } catch (InputValidationException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        });
        JPanel p = new JPanel(new BorderLayout());
        p.add(form, BorderLayout.CENTER);
        p.add(createBtn, BorderLayout.SOUTH);
        return p;
    }

    private JPanel buildRecordPanel() {
        JPanel form = new JPanel(new GridLayout(0,2,5,5));
        JTextField recordId = new JTextField();
        JTextField endTime = new JTextField("2025-01-01 10:00");
        JTextField question = new JTextField();
        JTextField conclusion = new JTextField();
        form.add(new JLabel("记录ID")); form.add(recordId);
        form.add(new JLabel("结束时间")); form.add(endTime);
        form.add(new JLabel("问题")); form.add(question);
        form.add(new JLabel("结论")); form.add(conclusion);

        JButton finalizeBtn = new JButton("完善记录");
        finalizeBtn.addActionListener(e -> {
            try {
                long id = Long.parseLong(Validator.requireNonEmpty(recordId.getText(), "记录ID"));
                ConsultRecord cr = recordRepo.findById(id);
                if (cr == null) throw new InputValidationException("记录不存在");
                java.time.LocalDateTime et = Validator.parseDateTime(endTime.getText(), "结束时间");
                cr.finalizeRecord(et,
                        Validator.requireNonEmpty(question.getText(), "问题"),
                        Validator.requireNonEmpty(conclusion.getText(), "结论"));
                refreshRecords();
                JOptionPane.showMessageDialog(this, "记录完善成功");
            } catch (InputValidationException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        });

        JTable table = new JTable(recordTableModel);
        JScrollPane tableScroll = new JScrollPane(table);

        // 将表单与按钮放在上方，表格占据中心可滚动区域
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(finalizeBtn, BorderLayout.EAST);

        // 导出按钮
        JButton exportBtn = new JButton("导出记录");
        exportBtn.addActionListener(e -> {
            String[] options = new String[]{"JSON","XML","TXT"};
            String fmt = (String) JOptionPane.showInputDialog(this, "选择导出格式", "导出", JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
            if (fmt == null) return;
            JFileChooser chooser = new JFileChooser();
            chooser.setSelectedFile(new java.io.File("consult_records." + fmt.toLowerCase()));
            if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                java.io.File f = chooser.getSelectedFile();
                ExportStrategy strategy;
                switch (fmt) {
                    case "JSON": strategy = new com.university.consult.export.JsonExportStrategy(); break;
                    case "XML": strategy = new com.university.consult.export.XmlExportStrategy(); break;
                    case "TXT": strategy = new com.university.consult.export.TxtExportStrategy(); break;
                    default: strategy = new com.university.consult.export.JsonExportStrategy();
                }
                try {
                    strategy.export(recordRepo.findAll(), f.getAbsolutePath());
                    JOptionPane.showMessageDialog(this, "导出成功: " + f.getAbsolutePath());
                } catch (java.io.IOException ex) {
                    JOptionPane.showMessageDialog(this, "导出失败: " + ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(exportBtn, BorderLayout.EAST);

        JPanel p = new JPanel(new BorderLayout());
        p.add(topPanel, BorderLayout.NORTH);
        p.add(tableScroll, BorderLayout.CENTER);
        p.add(bottom, BorderLayout.SOUTH);
        return p;
    }

    private JPanel buildExportPanel() {
        JPanel p = new JPanel(new GridLayout(0,2,5,5));
        JComboBox<String> format = new JComboBox<>(new String[]{"JSON","XML","TXT"});
        JTextField path = new JTextField("consult_records.json");
        JButton exportBtn = new JButton("导出");
        exportBtn.addActionListener(e -> {
            try {
                String fmt = (String) format.getSelectedItem();
                ExportStrategy strategy;
                switch (fmt) {
                    case "JSON": strategy = new JsonExportStrategy(); break;
                    case "XML": strategy = new XmlExportStrategy(); break;
                    case "TXT": strategy = new TxtExportStrategy(); break;
                    default: throw new InputValidationException("未知格式");
                }
                strategy.export(recordRepo.findAll(), path.getText());
                JOptionPane.showMessageDialog(this, "导出成功: " + path.getText());
            } catch (IOException | InputValidationException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "错误", JOptionPane.ERROR_MESSAGE);
            }
        });
        p.add(new JLabel("格式")); p.add(format);
        p.add(new JLabel("文件路径")); p.add(path);
        p.add(exportBtn); p.add(new JLabel());
        return p;
    }

    private void refreshAllTables() { refreshConsultants(); refreshRooms(); refreshStudents(); refreshRecords(); }
    private void refreshConsultants() {
        consultantTableModel.setRowCount(0);
        for (Consultant c : consultantRepo.findAll()) {
            consultantTableModel.addRow(new Object[]{c.getType(), c.getName(), c.getIdNumber(), c.getPhone(), c.getBio()});
        }
    }
    private void refreshRooms() {
        roomTableModel.setRowCount(0);
        for (Room r : roomRepo.findAll()) {
            roomTableModel.addRow(new Object[]{r.getCode(), r.getCampus(), r.getBuilding(), r.getRoomNumber()});
        }
    }
    private void refreshStudents() {
        studentTableModel.setRowCount(0);
        for (Student s : studentRepo.findAll()) {
            studentTableModel.addRow(new Object[]{s.getStudentId(), s.getName(), s.getGender(), s.getCollege(), s.getPhone(), s.getBirthday()});
        }
    }
    private void refreshRecords() {
        recordTableModel.setRowCount(0);
        for (ConsultRecord r : recordRepo.findAll()) {
            recordTableModel.addRow(new Object[]{r.getId(), r.getConsultant().getName(), r.getStudent().getName(), r.getRoom().getCode(), r.getStartTime(), r.getEndTime(), r.getQuestion(), r.getConclusion()});
        }
    }
}
