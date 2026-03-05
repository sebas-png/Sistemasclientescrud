/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.formmaterial;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.DefaultListModel;

/**
 *
 * @author shdez
 */
public class mArticulo {
    
    public void insertar(String cadenaArticulo, char[] registro){
        
        try {
            // Esta linea crea el archivo donde se guarda la informacion
            FileWriter archivo = new FileWriter("listado_articulos.txt,true");
            // Escribe en el archivo de texto
            try ( // Buffer temporal que se encarga de guardar los datos en el archivo
                    BufferedWriter buffer = new BufferedWriter(archivo)) {
                // Escribe en el archivo de texto
                buffer.write(cadenaArticulo);
                // Agrega un salto de linea al registro
                buffer.newLine();
                // Guarda los registros en el archivo
                buffer.close();
            }
            lblSaludo.setText("¡Archivo guardado con éxito!");

        } catch (IOException e) {
          lblSaludo.setText("Error al guardar el archivo: " + e.getMessage());
        }
      
      }
    
        public ArrayList<String> consultar() throws FileNotFoundException, IOException{
            // Variable donde se guarda los registros de mi archivo
            ArrayList<String> listaRegistros = new ArrayList<>();
            
            try(BufferedReader br = new BufferedReader( new FileReader("listado_articulos.txt"))){
                // Recorrido de registros en el archivo
                String linea;
                while ((linea = br.readLine()) != null){
                // Separa el dato guardado por un caracter especial
                   String[] datos = linea.split("\\!");
                   // Crea un String formateando como lo necesitas
                   String datoBonito = "Codigo: "+ datos[0] + "Descripción: "+ datos[1] +  " Precio: " + datos[2];
                   listaRegistros.add(datoBonito);
             }
            
         }catch(IOException e){
             System.out.println("Mensaje de error"+ e.getMessage());
             listaRegistros.add("Error al cargar los datos");
            }
            System.out.println(listaRegistros);
        return listaRegistros;
        }
        
        // Guardar información
            public void guardar(){
            //  Instanciando la clade de MOdelo
            mArticulo article = new mArticulo();
            // Enviamos la cadena de texto para guardar en el archivo
            article.insertar(this.aTexto());
        
            System.out.println(this.aTexto());
        }
  
        public DefaultListModel llenarLista() throws IOException{
            // Instancia desde los datos
            mArticulo mArticle = new mArticulo();
            // Llenamos la variable con los datos desde el modelo
            ArrayList<String> datos = mArticle.consultar();
            
        // Creamos la plantilla en blanco para el modelo    
        DefaultListModel<String> modelLista = new DefaultListModel<>();
        // llenamos la plantilla con los datos del modelo
        for (String registro: datos){
             modelLista.addElement(registro);
        }
         
        // devolvemos los datos cargados en el modelo de lista
        return modelLista;
        }

    private boolean aTexto() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void insertar(boolean aTexto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}