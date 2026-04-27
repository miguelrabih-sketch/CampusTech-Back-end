package com.projectCap.CampusTech.model.dto;

import java.util.UUID;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private UUID id;
    private String nombre;
    private String email;
    private String password;
    private String direccion;
    private UUID roleId;
}
