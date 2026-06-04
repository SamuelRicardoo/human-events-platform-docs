package com.events.br.authservice.application.service.command;

import com.events.br.authservice.adapters.in.dto.request.UserRequestLogin;
import com.events.br.authservice.adapters.in.dto.response.LoginResponse;
import com.events.br.authservice.adapters.in.usecases.UseCaseLogin;
import com.events.br.authservice.adapters.out.persistence.adapter.command.user.UserCommandRepositoryImpl;
import org.springframework.stereotype.Service;

@Service
public class UseCaseLoginService implements UseCaseLogin {

    private UserCommandRepositoryImpl repository;

    @Override
    public LoginResponse login(UserRequestLogin requestLogin) {
        return null;
    }
}
