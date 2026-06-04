package com.events.br.authservice.adapters.in.mapper;

import com.events.br.authservice.adapters.in.dto.request.UserRequestRegister;
import com.events.br.authservice.adapters.out.persistence.entity.UserEntity;
import com.events.br.authservice.domain.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain(UserEntity entity) {
        if (entity == null) {
            return null;
        }

        User user = new User();
        user.setId(entity.getId());
        user.setUserName(entity.getUserName());
        user.setEmail(entity.getEmail());
        user.setPassword(entity.getPassword());
        user.setRole(entity.getRole());
        return user;
    }

    public UserEntity toEntity(User user) {
        if (user == null) {
            return null;
        }

        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setUserName(user.getUserName());
        entity.setEmail(user.getEmail());
        entity.setPassword(user.getPassword());
        entity.setRole(user.getRole());
        return entity;
    }

    public User toDomaInRegisterDTO(UserRequestRegister dto){
        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setEmail(dto.email());
        user.setUserName(dto.userName());
        user.setPassword(dto.password());
        return user;
    }

}
