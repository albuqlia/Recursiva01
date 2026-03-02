package view;

import controller.Controlador;
import javax.swing.*;
public class Principal {
	public static void main (String [] args) {
		Controlador C = new Controlador();
		int A = Integer.parseInt(JOptionPane.showInputDialog("INFORME O PRIMEIRO NÚMERO DA MULTIPLICAÇÃO:"));
		int B = Integer.parseInt(JOptionPane.showInputDialog("INFORME O SEGUNDO NÚMERO DA MULTIPLICAÇÃO:"));
		int RES = C.FuncaoMulti(A, B);
		System.out.println(A + " X " + B + " = " + RES);
	}
}
