/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciopagina589;

import java.time.LocalDate;

/**
 *
 * @author tomas
 */
public class Contacto {
    String nombres;
    String apellidos;
    LocalDate fechaNacimiento;
    String direccion;
    String telefono;
    String correo;

    Contacto(String nombres, String apellidos, LocalDate fechaNacimiento, String direccion, String telefono, String correo) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
    }
}
