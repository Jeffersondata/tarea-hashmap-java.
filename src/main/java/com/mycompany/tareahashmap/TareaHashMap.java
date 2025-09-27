/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareahashmap;
import java.util.HashMap;
import java.util.Map;
/**
 *
 * @author HP
 */
public class TareaHashMap {

    public static void main(String[] args) {
        Map<String, Object> informacionPersonal= new HashMap<>();
        informacionPersonal.put(" Nombre ", " Jefferson ");
        informacionPersonal.put("edad", "26");
        informacionPersonal.put(" Ciudad de origen ", " Santo Domingo ");
         informacionPersonal.put(" Estado civil ", " Soltero ");
        String ciudadOrigen= (String) informacionPersonal.get(" Ciudad de origen ");
         System.out.println("Ciudad origen:" + ciudadOrigen);
         informacionPersonal.put(" Ciudad actual ", " Quito ");
        informacionPersonal.put(" Profesion ", " Ingeniero en Sistemas ");
        if (informacionPersonal.containsKey(" Telefono ")){
        System.out.println("'Telefono' disponible: " + informacionPersonal.get("Telefono"));
        } else {
            informacionPersonal.putIfAbsent(" Telefono ", " 0978717262 ");
        }
        informacionPersonal.remove("edad"); 
        System.out.println("\nContenido final del HashMap:");
        System.out.println(informacionPersonal);
            System.out.println("\nClaves y valores:");
            informacionPersonal.forEach((k, v) -> System.out.println(k + "=" + v));
        }
    }

