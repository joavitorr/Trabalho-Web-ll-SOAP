package br.com.projeto.model;

import java.util.ArrayList;
import java.util.List;

public class Curso {

    private  int id;
    private String nome;
    private int cargaHoraria;
    private String descricao;


    public Curso() {

    }

    public Curso(int id, String nome, int cargaHoraria, String descricao) {
        setId(id);
        setNome(nome);
        setCargaHoraria(cargaHoraria);
        setDescricao(descricao);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID deve ser maior que zero e não pode ser nulo");
        };

        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode estar vazio");
        }

        this.nome = nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        if(cargaHoraria <= 0) {
            throw new IllegalArgumentException("Carga horária deve ser maior que zero");
        }
        this.cargaHoraria = cargaHoraria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("A Descrição do curso não pode ficar vazia");
        }
        this.descricao = descricao;
    }

    // Relacionamentos

    private List<Aluno> alunos = new ArrayList<>();

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("O aluno não pode ser nulo");
        }

        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
            aluno.adicionarCurso(this); // mantém os dois lados do relacionamento
        }
    }

    public void removerAluno(Aluno aluno) {
        if (alunos.remove(aluno)) {
            aluno.removerCurso(this);
        }
    }

    public boolean possuiAlunos() {
        return !alunos.isEmpty();
    }
}
