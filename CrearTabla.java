/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

/**
 *
 * @author Mario Ramos
 */

import java.sql.Connection;
import java.sql.Statement;

public class CrearTabla {
    
   public static void crear() {


        String sql = """
                CREATE TABLE IF NOT EXISTS frases(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                texto_original TEXT,
                texto_encriptado TEXT,
                configuracion BLOB,
                fecha DATETIME
                )
                """;

        try {

            Connection cn = Conexion.conectar();

            Statement st = cn.createStatement();

            st.execute(sql);

            System.out.println("Tabla creada correctamente");

            st.close();
            cn.close();

        } catch (Exception e) {

            System.out.println("Error al crear tabla: " + e.getMessage());
        }
    }

    
}
