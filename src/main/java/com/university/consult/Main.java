package com.university.consult;

import com.university.consult.console.ConsoleMenu;
import com.university.consult.gui.MainFrame;
import com.university.consult.io.DataLoader;
import com.university.consult.repository.*;

import javax.swing.*;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        ConsultantRepository cRepo = new ConsultantRepository();
        StudentRepository sRepo = new StudentRepository();
        RoomRepository rRepo = new RoomRepository();
        ConsultRecordRepository crRepo = new ConsultRecordRepository();
        DataLoader.load("info.csv", cRepo, rRepo);

        if (args.length > 0 && args[0].equalsIgnoreCase("console")) {
            new ConsoleMenu(cRepo, sRepo, rRepo, crRepo).start();
        } else {
            SwingUtilities.invokeLater(() -> new MainFrame(cRepo, sRepo, rRepo, crRepo).setVisible(true));
        }
    }
}
