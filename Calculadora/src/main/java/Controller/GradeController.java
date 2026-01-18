package Controller;

import Model.ICalculable;
import View.MainFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GradeController implements ActionListener {

    private ICalculable Model;
    private MainFrame View;

    public GradeController(ICalculable Model, MainFrame View) {
        this.Model = Model;
        this.View = View;

        this.View.addCalcularListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        double n1 = View.getNota1();
        double n2 = View.getNota2();
        double n3 = View.getNota3();

        double promedio = Model.calcularPromedio(n1, n2, n3);

        View.setResultado("Promedio: " + promedio);
    }
}
