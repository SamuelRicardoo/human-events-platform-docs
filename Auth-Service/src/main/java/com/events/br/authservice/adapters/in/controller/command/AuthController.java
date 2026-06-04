package com.events.br.authservice.adapters.in.controller.command;

import com.events.br.authservice.adapters.in.controller.BaseController;
import com.events.br.authservice.adapters.in.dto.request.UserRequestLogin;
import com.events.br.authservice.adapters.in.dto.response.LoginResponse;
import com.events.br.authservice.adapters.in.usecases.UseCaseLogin;
import com.events.br.authservice.shared.response.BaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class AuthController extends BaseController {

    private final UseCaseLogin useCaseLogin;


    public AuthController(UseCaseLogin useCaseLogin) {
        this.useCaseLogin = useCaseLogin;
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'CLIENT')")
    @RequestMapping("login")
    public ResponseEntity<BaseResponse<LoginResponse>> login(@RequestBody UserRequestLogin userLogin){
        return ok(useCaseLogin.login(userLogin));
    }
}
