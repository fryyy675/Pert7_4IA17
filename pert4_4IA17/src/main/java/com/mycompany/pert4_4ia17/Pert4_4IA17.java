package com.mycompany.pert4_4ia17;

import javax.swing.SwingUtilities;
import MahasiswaController.MahasiswaController;
import view.MahasiswaView;

public class Pert4_4IA17 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MahasiswaView view = new MahasiswaView();
            new MahasiswaController(view);
            view.setVisible(true);
        });
    }
}
