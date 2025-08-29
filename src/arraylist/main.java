/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arraylist;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        ArrayList<String> nombres = new ArrayList<>(); 
        nombres.add("aurelio");
        nombres.add("marta");
        nombres.add("roberto");
        nombres.add("sergio");
        nombres.add("ricardo");
        
        System.out.println("lista nombres: "+nombres);
        
        System.out.println("tamaño de la lista: "+nombres.size());
        System.out.println("nombre: "+nombres.get(3));
     
        ArrayList<Integer>  numeros = new ArrayList<>();
        numeros.add(1);
        numeros.add(2);
        numeros.add(3);
        numeros.add(4);
        numeros.add(5);
        numeros.add(6);
        int acumulador = numeros.get(0)* numeros.get(1)+numeros.get(2)+numeros.get(3)+numeros.get(4)+numeros.get(5);
        System.out.println("lista de numeros:"+numeros);
        System.out.println("contenido de la lista de numeros: "+numeros.size());
        System.out.println("numero selecionado: "+numeros.get(2));
        System.out.println("sumatoria: "+ acumulador);
    }
    
}
