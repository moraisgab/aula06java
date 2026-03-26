package br.techcorp.main;

import br.techcorp.departamento.Departamento;
import br.techcorp.funcionario.Funcionario;

//mockup -> dados ficticios criados para testar um software
public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("f001", "Gabriel", "Delegado", 25000);
        Funcionario f2 = new Funcionario("f002", "Ana", "Diretor", 65000);
        Funcionario f3 = new Funcionario("f003", "Caio", "Estagiário", 900);

        Departamento dp = new Departamento("26", "26º DP", 20);
        dp.adicionarFuncionario(f1);
        dp.adicionarFuncionario(f2);
        dp.adicionarFuncionario(f3);

        System.out.println(dp.buscarFuncionario("f012"));


    }
}
