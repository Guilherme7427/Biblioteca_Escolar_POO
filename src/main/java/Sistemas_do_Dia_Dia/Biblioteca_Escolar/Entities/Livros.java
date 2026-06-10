package Sistemas_do_Dia_Dia.Biblioteca_Escolar.Entities;

import Sistemas_do_Dia_Dia.Biblioteca_Escolar.Enums.StatusLivro;

public class Livros extends Aluno {
    private String nomeLivro;
    private int idLivro;
    private StatusLivro disponivel;

    public Livros(String nomeLivro, int idLivro, StatusLivro disponivel) {
        this.nomeLivro = nomeLivro;
        this.idLivro = idLivro;
        this.disponivel = disponivel;
    }

    public Livros(int numMatricula, int numMultas, int numLivros, String nomeLivro, int idLivro, StatusLivro disponivel) {
        super(numMatricula, numMultas, numLivros);
        this.nomeLivro = nomeLivro;
        this.idLivro = idLivro;
        this.disponivel = disponivel;
    }

    public static Livros[] livros = {
            new Livros("Harry potter", 1, StatusLivro.DISPONIVEL),
            new Livros("Batman", 2, StatusLivro.INDISPONIVEL),
            new Livros("Diario de um Banana", 3, StatusLivro.INDISPONIVEL),
            new Livros("Vidas Secas", 4, StatusLivro.DISPONIVEL)
    };


    public int getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public static StatusLivro verificarIdDoLivro(int id) {
        for (int i = 0; i < livros.length; i++) {
            if (id == livros[i].getIdLivro()) {
                id = i;
                return StatusLivro.DISPONIVEL;
            }
        }
        return StatusLivro.INDISPONIVEL;
    }
    @Override
    public String toString(){
        return "Livro emprestado: "+nomeLivro;
    }
}