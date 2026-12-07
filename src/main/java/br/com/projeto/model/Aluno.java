package br.com.projeto.model;

import java.util.ArrayList;
import java.util.List;

public class Aluno {

    private int id;
    private String nome;
    private String email;
    private int idade;


    public Aluno() {
    }

    public Aluno(int id, String nome, String email, int idade) {
        setId(id);
        setNome(nome);
        setEmail(email);
        setIdade(idade);
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                    "O ID deve ser maior que zero."
            );
        }

        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "O nome não pode estar vazio."
            );
        }

        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null ||
                !email.matches("^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {

            throw new IllegalArgumentException(
                    "O email informado é inválido."
            );
        }

        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if (idade <= 0) {
            throw new IllegalArgumentException(
                    "A idade deve ser maior que zero."
            );
        }

        this.idade = idade;
    }

    // Relacionamento

    private List<Curso> cursos = new ArrayList<>();

    public List<Curso> getCursos() {
        return cursos;
    }

    public void adicionarCurso(Curso curso) {
        if (curso == null) {
            throw new IllegalArgumentException("O curso não pode ser nulo.");
        }

        if (!cursos.contains(curso)) {
            cursos.add(curso);
            curso.adicionarAluno(this);
        }
    }

    public void removerCurso(Curso curso) {
        if (cursos.remove(curso)) {
            curso.removerAluno(this);
        }
    }

    public boolean estaMatriculado(Curso curso) {
        return cursos.contains(curso);
    }


}



