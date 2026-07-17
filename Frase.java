/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Mario Ramos
 */

import java.io.Serializable;


public class Frase implements Serializable {
    
     private int id;
    private String textoOriginal;
    private String textoEncriptado;
    private String fecha;


    public Frase() {
    }


    public Frase(String textoOriginal, String textoEncriptado, String fecha) {

        this.textoOriginal = textoOriginal;
        this.textoEncriptado = textoEncriptado;
        this.fecha = fecha;
    }


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getTextoOriginal() {
        return textoOriginal;
    }


    public void setTextoOriginal(String textoOriginal) {
        this.textoOriginal = textoOriginal;
    }


    public String getTextoEncriptado() {
        return textoEncriptado;
    }


    public void setTextoEncriptado(String textoEncriptado) {
        this.textoEncriptado = textoEncriptado;
    }


    public String getFecha() {
        return fecha;
    }


    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    
   
}
