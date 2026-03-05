/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.formmaterial;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


/**
 *
 * @author shdez
 */
public class RecorridoSecuencial {
    
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args){
            
     System.out.println("--- INICIANDO REPRODUCCIÓN DEL CASETE ---");
     try {
         // 1. cargar archivo fisico
         FileReader archivoFisico = new FileReader("cinta.txt");
         BufferedReader lectorLogico = new BufferedReader(archivoFisico);
      
          String lineaLeida;
          int contador = 1;
          
          // =================================================
          // ALGORITMO UNIVERSAL DE LECTURA SECUENCIAL
          // =================================================
          while ((lineaLeida = lectorLogico.readLine()) != null){
              
              System.out.println("Canción " + contador + ": " + lineaLeida);
              contador++;
          }
              
lectorLogico.close();
     
System.out.println("--- FIN DE LA CINTA. Se leyeron " + (contador - 1) + " canciones ---");

     } catch (IOException e) {
         
System.out.println("Error: No se pudo leer la cinta. " + e.getMessage());
     }
    }
}    
