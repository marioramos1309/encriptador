/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

/**
 *
 * @author Mario Ramos
 */

import modelo.Frase;
import modelo.ArchivoConfiguracion;

import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.sql.ResultSet;
import java.util.ArrayList;



public class FrasesDAO {
   
     public void guardar(Frase frase, ArchivoConfiguracion configuracion) {


        String sql = """
                INSERT INTO frases
                (texto_original, texto_encriptado, configuracion, fecha)
                VALUES (?, ?, ?, ?)
                """;
        try {

            Connection cn = Conexion.conectar();

            PreparedStatement ps = cn.prepareStatement(sql);

            // Convertir objeto ArchivoConfiguracion a BLOB

            ByteArrayOutputStream salida = new ByteArrayOutputStream();

            ObjectOutputStream objeto = new ObjectOutputStream(salida);


            objeto.writeObject(configuracion);


            objeto.close();


            byte[] datosBlob = salida.toByteArray();

            ps.setString(1, frase.getTextoOriginal());

            ps.setString(2, frase.getTextoEncriptado());

            ps.setBytes(3, datosBlob);

            ps.setString(4, frase.getFecha());

            ps.executeUpdate();
            
            System.out.println("Filas insertadas: " + ps.getUpdateCount());

            System.out.println("Frase guardada correctamente");

        } catch (Exception e) {

            System.out.println("Error al guardar: " + e.getMessage());

        }
    }
    
     public ArrayList<Frase> listar() {

    ArrayList<Frase> lista = new ArrayList<>();

    String sql = "SELECT id, texto_original, texto_encriptado, fecha FROM frases";


    try {

        Connection cn = Conexion.conectar();

        PreparedStatement ps = cn.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();


        while(rs.next()) {


            Frase frase = new Frase();


            frase.setId(rs.getInt("id"));

            frase.setTextoOriginal(
                    rs.getString("texto_original")
            );

            frase.setTextoEncriptado(
                    rs.getString("texto_encriptado")
            );

            frase.setFecha(
                    rs.getString("fecha")
            );


            lista.add(frase);

        }


    } catch(Exception e) {

        System.out.println(
                "Error al listar: " + e.getMessage()
        );

    }


    return lista;

}
     
     
     public ArchivoConfiguracion obtenerConfiguracion(int id) {

    ArchivoConfiguracion configuracion = null;

    String sql = "SELECT configuracion FROM frases WHERE id = ?";


    try {


        Connection cn = Conexion.conectar();

        PreparedStatement ps = cn.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {


            byte[] datos = rs.getBytes("configuracion");



            ByteArrayInputStream entrada =
                    new ByteArrayInputStream(datos);



            ObjectInputStream objeto =
                    new ObjectInputStream(entrada);



            configuracion =
                    (ArchivoConfiguracion)objeto.readObject();


            objeto.close();


        }



    } catch(Exception e) {


        System.out.println(
                "Error al recuperar configuración: "
                + e.getMessage()
        );


    }



    return configuracion;

}
     
         
     
}
