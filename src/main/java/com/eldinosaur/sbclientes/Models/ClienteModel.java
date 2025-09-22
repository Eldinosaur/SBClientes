package com.eldinosaur.sbclientes.Models;

import jakarta.persistence.*;

@Entity
// "\"Clientes\"" <- Eso hará que identifique cuando sea mayusculas, lo mismo para las columnas
@Table(name="clientes")
public class ClienteModel {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int ID;
    @Column(name = "tipo")
    private int Tipo;
    @Column(name = "numero")
    private String Numero;
    @Column(name = "nombre")
    private String Nombre;
    @Column(name = "apellido")
    private String Apellido;
    @Column(name = "correo")
    private String Correo;
    @Column(name = "celular")
    private String Celular;

    public ClienteModel() {
    }

    public ClienteModel(int ID, int tipo, String numero, String nombre, String apellido, String correo, String celular) {
        this.ID = ID;
        Tipo = tipo;
        Numero = numero;
        Nombre = nombre;
        Apellido = apellido;
        Correo = correo;
        Celular = celular;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public int getTipo() {
        return Tipo;
    }

    public void setTipo(int tipo) {
        Tipo = tipo;
    }

    public String getNumero() {
        return Numero;
    }

    public void setNumero(String numero) {
        Numero = numero;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public String getCelular() {
        return Celular;
    }

    public void setCelular(String celular) {
        Celular = celular;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String correo) {
        Correo = correo;
    }
}
