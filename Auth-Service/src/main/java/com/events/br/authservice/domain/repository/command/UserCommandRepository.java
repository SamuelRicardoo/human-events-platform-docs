package com.events.br.authservice.domain.repository.command;

import com.events.br.authservice.domain.model.User;

public interface UserCommandRepository {
    void save(User user);
}
