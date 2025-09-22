package br.senai.jandira.alunos.model;

import java.util.Scanner;

public class Media {

    String nome;
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    double valormedia;
    String situacao;



    public void obterDados() {

        Scanner leitorString = new Scanner(System.in);
        Scanner leitordouble = new Scanner(System.in);

        System.out.print("Digite o nome do(a) aluno(a):");
        nome = leitorString.nextLine();

        System.out.print("Digite sua primeira nota: ");
        nota1 = leitordouble.nextDouble();

        System.out.print("Digite sua segunda nota: ");
        nota2 = leitordouble.nextDouble();

        System.out.print("Digite sua terceira nota: ");
        nota3 = leitordouble.nextDouble();

        System.out.print("Digite sua quarta nota: ");
        nota4 = leitordouble.nextDouble();


        exibirResultados();

    }

    public void calcularmedia() {
        valormedia = (nota1 + nota2 + nota3 + nota4) / 4;

        if (valormedia >=5){
            situacao = "Aprovado";
        }else {
            situacao = "Reprovado";
        }

    }




    public void exibirResultados() {
        calcularmedia();
        System.out.println("*****************************************************");
        System.out.println("Nome do(a) aluno(a) : " + nome);
        System.out.println("A média do(a) aluno(a) é: " + valormedia);
        System.out.println("Situação do aluno(a) é: " + situacao);
        System.out.println("Programa encerrado.");
        System.out.println("*****************************************************");
    }
}