package br.techcorp.funcionario;

public class Funcionario {
    private String matricula;
    private String nome;
    private String cargo;
    private double salarioBase;
    private double percentualBonus;
    private boolean ativo;

    public Funcionario(String matricula, String nome, String cargo, double salarioBase) {
        this.matricula = matricula;
        this.nome = nome;
        this.cargo = cargo;
        this.salarioBase = salarioBase;
        this.ativo = true;
    }

    public void definirBonus(double percentual) {
        if (percentual < 0) {
            System.out.println("Erro. O bônus não pode ser um valor negativo");
        } else {
            this.percentualBonus = percentual;
        }
    }

    public void aplicarAumento(double percentual) {
        if (percentual > 0 && percentual <= 30) {
            this.salarioBase *= (1 + percentual / 100);
        } else {
            System.out.println("Aumento de salário não permitido.");
        }
    }

    public double calcularSalarioLiquido() {
        return this.salarioBase * (1 + percentualBonus/100) * 0.85;
    }

    public void desligar() {
        this.ativo = false;
        definirBonus(0);
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void exibirResumo() {
        System.out.println(matricula + "\t" + this.nome + "\t" +
                this.cargo + "\t" + calcularSalarioLiquido());
    }


    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


}
