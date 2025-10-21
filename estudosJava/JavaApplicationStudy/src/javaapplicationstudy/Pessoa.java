package javaapplicationstudy;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Pessoa {
    private String nome;
    private String cpf;
    private int idade;
    
    public Pessoa(String nome, String cpf, int idade){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setNome(String novoNome) {
        this.nome = novoNome;
    }

    public void setIdade(int novaIdade){
        if (novaIdade >=0) {
            this.idade = novaIdade;
        }else {
            System.out.println("Erro: Idade não pode ser negativa.");
        }
    }
    
    public void exibirInformacoes() {
        System.out.println("--- Dados da Pessoa");
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade + " anos");
    }
    
}
