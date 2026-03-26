package br.techcorp.departamento;

import br.techcorp.funcionario.Funcionario;

public class Departamento {
    private String codigo;
    private String nome;
    private Funcionario[] funcionarios;
    private int index;

    public Departamento(String codigo, String nome, int nFuncionarios) {
        this.codigo = codigo;
        this.nome = nome;
        this.funcionarios = new Funcionario[nFuncionarios];
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarFuncionario(Funcionario f){
        if (index < funcionarios.length) {
            if (f.isAtivo()) {
                this.funcionarios[index] = f;
                index++;
            } else System.out.println("Erro. Funcionário inativo.");
        } else {
            System.out.println("Erro. Número limite de funcionários do departamento atingido.");
        }
    }

    public Funcionario buscarFuncionario(String matricula){
        for (int i = 0; i < index; i++) {
            if (funcionarios[i].getMatricula().equals(matricula)){
                return funcionarios[i];
            }
        }
        return null;
    }


}
