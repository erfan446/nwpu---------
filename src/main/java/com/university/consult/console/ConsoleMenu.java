package com.university.consult.console;

import com.university.consult.exception.InputValidationException;
import com.university.consult.export.*;
import com.university.consult.model.*;
import com.university.consult.repository.*;
import com.university.consult.util.Validator;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class ConsoleMenu {
    private final ConsultantRepository consultantRepo;
    private final StudentRepository studentRepo;
    private final RoomRepository roomRepo;
    private final ConsultRecordRepository recordRepo;

    public ConsoleMenu(ConsultantRepository c, StudentRepository s, RoomRepository r, ConsultRecordRepository cr) {
        this.consultantRepo = c; this.studentRepo = s; this.roomRepo = r; this.recordRepo = cr;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== 就业咨询预约系统 菜单 =====");
            System.out.println("1. 显示所有咨询师(JSON)");
            System.out.println("2. 显示所有咨询室(JSON)");
            System.out.println("3. 增加学生");
            System.out.println("4. 咨询预约");
            System.out.println("5. 完成咨询记录");
            System.out.println("6. 导出咨询记录(XML/JSON/TXT)");
            System.out.println("0. 退出");
            System.out.print("选择: ");
            String choice = sc.nextLine();
            try {
                switch (choice) {
                    case "1": showConsultantsJson(); break;
                    case "2": showRoomsJson(); break;
                    case "3": addStudent(sc); break;
                    case "4": createRecord(sc); break;
                    case "5": finalizeRecord(sc); break;
                    case "6": exportRecords(sc); break;
                    case "0": return;
                    default: System.out.println("无效选择");
                }
            } catch (InputValidationException | IOException e) {
                System.out.println("错误: " + e.getMessage());
            }
        }
    }

    private void showConsultantsJson() {
        System.out.println("[");
        boolean first = true;
        for (Consultant c : consultantRepo.findAll()) {
            if (!first) System.out.println(",");
            first = false;
            System.out.println("  {\"type\":\"" + c.getType() + "\",\"name\":\"" + c.getName() + "\",\"idNumber\":\"" + c.getIdNumber() + "\",\"phone\":\"" + c.getPhone() + "\",\"bio\":\"" + c.getBio() + "\"}");
        }
        System.out.println("]");
    }

    private void showRoomsJson() {
        System.out.println("[");
        boolean first = true;
        for (Room r : roomRepo.findAll()) {
            if (!first) System.out.println(",");
            first = false;
            System.out.println("  {\"code\":\"" + r.getCode() + "\",\"campus\":\"" + r.getCampus() + "\",\"building\":\"" + r.getBuilding() + "\",\"roomNumber\":\"" + r.getRoomNumber() + "\"}");
        }
        System.out.println("]");
    }

    private void addStudent(Scanner sc) {
        System.out.print("学号: "); String sid = Validator.requireNonEmpty(sc.nextLine(), "学号");
        System.out.print("姓名: "); String name = Validator.requireNonEmpty(sc.nextLine(), "姓名");
        System.out.print("性别(MALE/FEMALE/OTHER): "); Gender gender = Gender.valueOf(Validator.requireNonEmpty(sc.nextLine(), "性别"));
        System.out.print("学院: "); String college = Validator.requireNonEmpty(sc.nextLine(), "学院");
        System.out.print("联系电话: "); String phone = Validator.requireNonEmpty(sc.nextLine(), "联系电话");
        System.out.print("生日(yyyy-MM-dd): "); LocalDate bd = Validator.parseDate(sc.nextLine(), "生日");
        studentRepo.add(new Student(sid, name, gender, college, phone, bd));
        System.out.println("学生添加成功");
    }

    private void createRecord(Scanner sc) {
        System.out.print("学生姓名: "); Student stu = studentRepo.findByName(Validator.requireNonEmpty(sc.nextLine(), "学生姓名"));
        if (stu == null) throw new InputValidationException("学生不存在");
        System.out.print("咨询师姓名: "); Consultant con = consultantRepo.findByName(Validator.requireNonEmpty(sc.nextLine(), "咨询师姓名"));
        if (con == null) throw new InputValidationException("咨询师不存在");
        System.out.print("咨询室编号: "); Room room = roomRepo.findByCode(Validator.requireNonEmpty(sc.nextLine(), "咨询室编号"));
        if (room == null) throw new InputValidationException("咨询室不存在");
        System.out.print("开始时间(yyyy-MM-dd HH:mm): "); LocalDateTime start = Validator.parseDateTime(sc.nextLine(), "开始时间");
        ConsultRecord cr = recordRepo.createRecord(con, stu, room, start);
        System.out.println("预约成功, 记录ID: " + cr.getId());
    }

    private void finalizeRecord(Scanner sc) {
        System.out.print("记录ID: "); long id = Long.parseLong(Validator.requireNonEmpty(sc.nextLine(), "记录ID"));
        ConsultRecord cr = recordRepo.findById(id);
        if (cr == null) throw new InputValidationException("记录不存在");
        System.out.print("结束时间(yyyy-MM-dd HH:mm): "); LocalDateTime end = Validator.parseDateTime(sc.nextLine(), "结束时间");
        System.out.print("咨询问题: "); String q = Validator.requireNonEmpty(sc.nextLine(), "咨询问题");
        System.out.print("咨询结论: "); String concl = Validator.requireNonEmpty(sc.nextLine(), "咨询结论");
        cr.finalizeRecord(end, q, concl);
        System.out.println("记录完善成功");
    }

    private void exportRecords(Scanner sc) throws IOException {
        System.out.print("格式(JSON/XML/TXT): "); String fmt = sc.nextLine().trim().toUpperCase();
        ExportStrategy strategy;
        switch (fmt) {
            case "JSON": strategy = new JsonExportStrategy(); break;
            case "XML": strategy = new XmlExportStrategy(); break;
            case "TXT": strategy = new TxtExportStrategy(); break;
            default: throw new InputValidationException("未知格式");
        }
        String filePath = "consult_records." + fmt.toLowerCase();
        strategy.export(recordRepo.findAll(), filePath);
        System.out.println("导出成功 -> " + filePath);
    }
}
