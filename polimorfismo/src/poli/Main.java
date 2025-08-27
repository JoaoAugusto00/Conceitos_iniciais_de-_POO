package poli;

public class Main {

	public static void main(String[] args) {
		String nome = "Paulo";
		int mat = 123;
		String proj = "Feiras";
		String disc = "Programação";

		Bolsista b = new Bolsista(nome, mat, proj, disc);
		System.out.println(b.getNome() + " " + b.getMatricula() + " " + b.getProjeto() + " " + b.getDisciplina());

	}

}
