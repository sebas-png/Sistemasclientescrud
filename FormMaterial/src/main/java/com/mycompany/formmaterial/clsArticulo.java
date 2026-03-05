/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.formmaterial;

/**
 *
 * @author shdez
 */
public class clsArticulo {
    //Atributos que necesita que tenga mi objeto articulo
    private final String codigo;
    private final String descripcion;
    private Double precio1;
    
    //Constructor
    public clsArticulo(String codigo, String descripcion, Double precio){
        this.codigo = codigo;
        this.descripcion = descripcion;
    }
    //Sobrecarga de metodo constructor
    public clsArticulo(java.lang.String codigo, java.lang.String descripcion){
        this.codigo = codigo;
        this.descripcion = descripcion;
        
    }
    
    //imprimir en consola los datos del articulo.
    public String aTexto(){
            return this.codigo + "!" + this.descripcion + "!" + this.precio1;
    }
    
//Guardar información    
public void guardar( mArticulo mArticulo_article){
        // Instanciando la clase de Modelo
         mArticulo_article = new mArticulo();
         // Enviamos la cadena de texto para guardar en el archivo
         article.insertar();
    }
    
}
