/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quatro_metodos;

/**
 *
 * @author Admin
 */
public class QuatroMetodos { 
    
    public int dobrarNumero(int numero){
        int resultado = numero * 2;
        System.out.println("Dobro: " + resultado);
        return resultado;
    }
    
    public double calcularDesconto (double preco){
        
        double resultado = preco * 0.9;
        System.out.println ("Preco com desconto: " + resultado);
        return resultado;
    }
    
    public String saudacao(String nome){
        String mensagem = "Ola, " + nome + "!";
        
        System.out.println (mensagem);
        return mensagem;
        
        
    }
    
    public boolean inverterValor (boolean valor){
        boolean resultado =  !valor;
        System.out.println("Valor invertido: " + resultado);
        return resultado;
    }
           
}
