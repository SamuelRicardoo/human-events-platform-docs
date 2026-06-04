package com.events.br.authservice.adapters.out.persistence.adapter.command.user;

import com.events.br.authservice.adapters.in.mapper.UserMapper;
import com.events.br.authservice.adapters.out.persistence.entity.UserEntity;
import com.events.br.authservice.adapters.out.persistence.repository.UserRepository;
import com.events.br.authservice.domain.model.User;
import com.events.br.authservice.domain.repository.command.UserCommandRepository;
import org.springframework.stereotype.Component;

@Component
public class UserCommandRepositoryImpl implements UserCommandRepository {

    private final UserRepository jpa;
    private final UserMapper mapper;

    public UserCommandRepositoryImpl(UserRepository jpa, UserMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public void save(User user) {
        UserEntity entity = mapper.toEntity(user);
        jpa.save(entity);
    }
}
