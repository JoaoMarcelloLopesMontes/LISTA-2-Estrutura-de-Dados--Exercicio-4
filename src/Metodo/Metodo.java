/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Metodo;

public class Metodo {
    public Metodo(){
    super();
    }
    
    
    public int FatorialImpar(int num){
    if(num == 1 )return 1;
    return num * FatorialImpar(num - 2);
    
    
    
    
    }
}
