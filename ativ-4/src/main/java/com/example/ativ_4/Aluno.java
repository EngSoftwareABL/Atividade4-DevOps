package com.example.ativ_4;

public class Aluno {
    private String nome;
    private boolean cursoConcluido;
    private int mediaFinal;
    private int cursosDisponiveis;

    public Aluno(String nome, int cursosDisponiveis) {
        this.setNome(nome);
        this.cursosDisponiveis = cursosDisponiveis;
    }

    public boolean isCursoConcluido() {
        return cursoConcluido;
    }

    public void setCursoConcluido(boolean cursoConcluido) {
        this.cursoConcluido = cursoConcluido;
    }

    public int getMediaFinal() {
        return mediaFinal;
    }

    public void setMediaFinal(int mediaFinal) {
        this.mediaFinal = mediaFinal;
    }

    public int getCursosDisponiveis() {
        return cursosDisponiveis;
    }

    public void adicionarCursos(int qtd) {
        this.cursosDisponiveis += qtd;
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}
