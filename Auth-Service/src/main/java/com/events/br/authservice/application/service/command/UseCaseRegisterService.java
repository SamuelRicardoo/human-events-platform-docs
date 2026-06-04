package com.events.br.authservice.application.service.command;

import com.events.br.authservice.adapters.in.dto.request.UserRequestRegister;
import com.events.br.authservice.adapters.in.mapper.UserMapper;
import com.events.br.authservice.adapters.in.usecases.UseCaseRegister;
import com.events.br.authservice.adapters.out.persistence.adapter.command.user.UserCommandRepositoryImpl;
import com.events.br.authservice.domain.model.User;
import org.springframework.stereotype.Service;

@Service
public class UseCaseRegisterService implements UseCaseRegister {

    private final UserCommandRepositoryImpl repository;

    private final UserMapper mapper;


    public UseCaseRegisterService(UserCommandRepositoryImpl repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public void register(UserRequestRegister registerUser) {

        repository.save(mapper.toDomaInRegisterDTO(registerUser));

    }
}
