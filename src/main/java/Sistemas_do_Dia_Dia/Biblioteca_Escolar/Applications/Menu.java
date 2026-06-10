package Sistemas_do_Dia_Dia.Biblioteca_Escolar.Applications;
import Sistemas_do_Dia_Dia.Biblioteca_Escolar.Entities.Aluno;
import Sistemas_do_Dia_Dia.Biblioteca_Escolar.Entities.Livros;
import Sistemas_do_Dia_Dia.Biblioteca_Escolar.Enums.StatusLivro;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);
    Aluno aluno = new Aluno();

    public void menuPrincipal() {

        try {

            System.out.println("Digite sua matricula");

            int matricula = sc.nextInt();

            if (aluno.verificarMatricula(matricula)) {

                System.out.println("Matricula Encontrada!");

                System.out.println(aluno);

                if (aluno.verificarMultas()) {

                    throw new IllegalArgumentException("Emprestimo bloqueado por multa!");

                } else {

                    if (aluno.verificarLivros()) {
                        throw new IllegalArgumentException("Você tem muitoa livros! Emprestimo bloqueado");
                    } else {
                        System.out.println("Digite o id do livro que você deseja:");
                        int idLivro = sc.nextInt();
                        if (Livros.verificarIdDoLivro(idLivro) == StatusLivro.DISPONIVEL) {
                            System.out.println("Livro disponivel para emprestimo!");
                            System.out.println(Livros.livros[idLivro]);
                        } else {
                            System.out.println("Livro "+idLivro+ " não disponivel");
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Matricula não encontrada!");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Erro!" +e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro de digitação!" +e.getMessage());

        }

    }

}