/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Mario Ramos
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.Serializable;
import java.util.HashMap;

public class ArchivoConfiguracion implements Serializable {


    private HashMap<Character, Character> configuracion;


    public ArchivoConfiguracion() {

        configuracion = new HashMap<>();
    }

    public void cargarArchivo(String ruta) {

        try {

            BufferedReader br = new BufferedReader(
                    new FileReader(ruta)
            );

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 2) {

                    char original = datos[0].charAt(0);

                    char cifrado = datos[1].charAt(0);


                    configuracion.put(original, cifrado);
                }
            }
            br.close();

            System.out.println("Configuración cargada correctamente");

        } catch (Exception e) {

            System.out.println(
                    "Error al cargar configuración: "
                    + e.getMessage()
            );
        }
    }

    public HashMap<Character, Character> getConfiguracion() {

        return configuracion;

    }


    public void agregarCaracter(char original, char cifrado) {

        configuracion.put(original, cifrado);

    }

}