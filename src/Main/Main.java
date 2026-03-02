/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;
import javax.swing.*;
import Metodo.Metodo;

public class Main {
    public static void main (String args[]){
    int numero;
    Metodo m = new Metodo();
    
    do{
    numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero impar"));
    }while(numero % 2 == 0);
    int res = m.FatorialImpar(numero);
    System.out.println("FATORIAL " + numero + "!! é :" + res);
    }
}
