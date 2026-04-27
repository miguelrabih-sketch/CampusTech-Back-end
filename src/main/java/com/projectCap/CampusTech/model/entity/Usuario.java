package com.projectCap.CampusTech.model.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity //Indica que esta clase es una entidad de la base de datos
@Getter //Genera automáticamente los métodos getter(obtener los valores de los atributos)
@Setter //Genera automáticamente los métodos setter(editar los valores de los atributos)
@NoArgsConstructor //Genera un constructor sin argumentos
@AllArgsConstructor //Genera un constructor con todos los argumentos
public class Usuario {

    @Id //Indica que es la clave primaria de la entidad
    @GeneratedValue(generator = "UUID") //Indica que el valor del id se generará automáticamente utilizando un generador de UUID
    @Column(nullable = false, updatable = false) 
    private UUID id;

    @Column(name = "nombre", nullable = false) //Indica que el nombre de la columna en la base de datos será "nombre" y que no puede ser nulo
    private String nombre;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "direccion", nullable = false)
    private String direccion;

    /*Indica que hay una relación de muchos a uno entre Usuario y 
    Role, es decir, un usuario puede tener un rol, pero un rol puede ser 
    asignado a muchos usuarios*/
    @ManyToOne 
    /*Indica que la columna que se utilizará para unir las tablas Usuario y Role se 
    llamará "role_id" y que no puede ser nula*/
    @JoinColumn(name = "role_id", nullable = false) 
    private Role role;
}
