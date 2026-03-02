package controller;

public class Controlador {
	
	public Controlador() {
		super();
	}
	
	public int FuncaoMulti (int A, int B) {
		if (B == 1) {
			return A;
			
		}
		else {
			int RES = A + FuncaoMulti(A, B-1);
			return RES;
		}
	}
}
