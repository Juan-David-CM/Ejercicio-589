/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopagina589;

import java.util.Vector;

/**
 *
 * @author tomas
 */
public class ListaContactos {
    Vector lista;

    ListaContactos() {
        lista = new Vector();
    }

    void agregarContacto(Contacto contacto) {
        lista.add(contacto);
    }
}
