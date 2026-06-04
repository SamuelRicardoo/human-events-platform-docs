package com.events.br.authservice.adapters.in.usecases;

import com.events.br.authservice.adapters.in.dto.request.UserRequestRegister;

public interface UseCaseRegister {
    void register(UserRequestRegister registerUser);
}
