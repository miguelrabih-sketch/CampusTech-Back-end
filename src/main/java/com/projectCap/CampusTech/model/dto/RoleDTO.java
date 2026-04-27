package com.projectCap.CampusTech.model.dto;

import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class RoleDTO {
    private UUID id;
    private String nombreRol;
}
