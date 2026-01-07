/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

import javax.swing.JOptionPane;

/**
 *
 * @author KEVIN
 */
public class listasejemplo {



public class segundoejemplo {
    public static void main(String[] args){
        
            int n = 4;
            String [] listados = new String [5];
            String [] Listauno = new String [5];
            String [] listatres = new String [5];
    for(int i = 0; i <5 ; i++ ){
        Listauno[i] = JOptionPane.showInputDialog("ingrese una palabra");
        listados[n] = Listauno[i];
        n--;
        
        
    }
    
        int y=0;
        for (String puntero : Listauno) {
            
            String reversa = "";
            
            for (int i = puntero.length() - 1; i >= 0; i--){
                reversa += puntero.charAt(i);
                
               
            }
                
              
              listatres[y]=reversa;
                y++;   
            
            System.out.println("puntero:"+ puntero);
            
        }
        
        for (String puntero : listados) {
            System.out.println("puntero2:"+puntero);
            
        }
        
        for (String puntero : listatres) {
            System.out.println("puntero3:"+puntero);
            
        }
    
    
   
    
}
    
}
    
}
