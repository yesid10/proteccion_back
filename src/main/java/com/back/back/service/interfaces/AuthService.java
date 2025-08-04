package com.back.back.service.interfaces;

import com.back.back.controller.auth.AuthResponse;
import com.back.back.controller.auth.LoginRequest;
import com.back.back.controller.auth.RegisterRequest;

public interface AuthService {

    //login
    public AuthResponse login(LoginRequest request);

    //register
    public AuthResponse register(RegisterRequest request);
}
