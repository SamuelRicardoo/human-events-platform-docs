package com.events.br.authservice.adapters.in.usecases;

import com.events.br.authservice.adapters.in.dto.request.UserRequestLogin;
import com.events.br.authservice.adapters.in.dto.response.LoginResponse;

public interface UseCaseLogin {
    public LoginResponse login (UserRequestLogin requestLogin);
}
