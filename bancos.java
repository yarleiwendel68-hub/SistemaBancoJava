/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bancos;

import java.util.Scanner;

 class dadosBancarios{
    
    public String nome;
    public String sobrenome;
    public String cpf;
    public double saldo;

    public dadosBancarios (String nome, String sobrenome, String cpf){
    
       this.nome = nome;    
       this.sobrenome = sobrenome;     
       this.cpf = cpf;
       this.saldo = 0.0;
    
}

    public double mostrarSaldo(){
    return saldo;    
    
    }

    public void depositar(double valor){
        
        saldo += valor;
        System.out.println("Deposito no valor de R$" + valor + "realizado com sucesso!");
        
    }

    
    
    
    public void sacar(double valor){
        
    if(valor <= saldo){      
      saldo -= valor;
      System.out.println("Saque no valor de R$" + valor + "realizado com sucesso!");
    }else{}
      System.out.println("Saque negado! Ssaldo insufuciente!");
      System.out.println("Saque atual: R$" + saldo);
    }



    public void exibirMenu(){
    
    Scanner scam = new Scanner(System.in);
    int opcao;
    
    do{
        System.out.println("\n------MENU------");
        System.out.println("\n1 DIGITE 1-Para consultar saldo.");
        System.out.println("\n1 DIGITE 2-Para realizar um deposito.");
        System.out.println("\n1 DIGITE 3-Para realizar um saque.");
        System.out.println("\n1 DIGITE 4-Para encerrar o atendimento.");
        System.out.println("\n1 Qual opção desejada:");
        opcao = scam.nextInt();
        
        switch(opcao){
            case 1:
                    System.out.println("Saldo R$" + mostrarSaldo());
                    break;
            case 2:
                    System.out.println("Digite o valor do depósito: R$");
            double valorDeposito = scam.nextDouble();
            depositar(valorDeposito);
            break;
            case 3:
                    System.out.println("Digite o valor do saque: R$");
            double valorSaque = scam.nextDouble();
            sacar(valorSaque);
            break;
            case 4:
                    System.out.println("ATENDIMENTO FINALIZADO!");
                    break;
            default:
                    System.out.println("Oao invalida!");
        }
        
        
        
    }while(opcao !=4);
    
    scam.close();
    }



public class banco {

    public static void main(String[] args) {
      
    Scanner scam = new Scanner(System.in); 
        
    System.out.println("Atendimento iniciado!");
    System.out.println("Digite seu nome:");
    String nome = scam.nextLine();
    System.out.println("Digite seu sobrenome:");
    String sobrenome = scam.nextLine();
    System.out.println("Digite seu CPF:");
    String cpf = scam.nextLine();
    
    
    dadosBancarios conta = new dadosBancarios(nome,sobrenome,cpf);
    
    conta.exibirMenu();
    
    System.out.println("Obrigado por ultilizar nossos serviços!");
    scam.close();
    
    }
}
}