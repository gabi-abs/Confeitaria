package com.projetoconfeitaria.demo.dto;

import com.projetoconfeitaria.demo.entity.Role;

import java.util.List;

public record RecoveryUserDto(
        Long id,
        String login,
        List<Role> roles
) {
}
