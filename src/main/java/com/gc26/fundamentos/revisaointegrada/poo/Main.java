package com.gc26.fundamentos.revisaointegrada.poo;

public class Main {

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("2026001", "Ana Silva", 8.0, 7.5, 9.0);
        Aluno aluno2 = new Aluno("2026002", "Bruno Costa", 5.0, 6.0, 5.5);

        exibirResultado(aluno1);
        exibirResultado(aluno2);
    }

    private static void exibirResultado(Aluno aluno) {
        System.out.printf("Matrícula: %s | Nome: %s%n", aluno.getMatricula(), aluno.getNome());
        System.out.printf("Média: %.2f%n", aluno.media());
        System.out.printf("Nota necessária na final: %.2f%n%n", aluno.notaFinal());
    }
}
