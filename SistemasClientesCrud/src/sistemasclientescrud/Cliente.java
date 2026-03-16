/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemasclientescrud;

/**
 *
 * @author shdez
 */
public class Cliente {
    private int noCliente;
    private String nombre;
    private String tipoCliente;
    private String razonSocial;
    
    // Constructor
    public Cliente(int noCliente, String nombre, String tipoCliente, String razonSocial){
        this.noCliente = noCliente;
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.razonSocial = razonSocial;
    }
    
    // Getters y Setters
    public int getNoCliente() { return noCliente; }
    public String getNombre() { return nombre; }
    public String getTipoCliente() { return tipoCliente; }
    public String getRazonSocial() { return razonSocial; }
    
    // Metódo para guardar en el archivo con un formato limpio
    @Override
    public String toString(){
        return noCliente + "," + nombre + "," + tipoCliente + "," + razonSocial;
    }
}
