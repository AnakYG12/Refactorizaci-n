package ec.edu.espe;

import Controller.GradeController;
import Model.GradeManager;
import View.MainFrame;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MainFrame view = new MainFrame();
        GradeManager model = new GradeManager();
        new GradeController(model, view);

        view.setVisible(true);
    }
}