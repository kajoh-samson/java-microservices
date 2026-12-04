package com.wep.job.service;

import com.wep.job.payload.AuthResponse;
import com.wep.job.payload.LoginRequest;
import com.wep.job.payload.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request) throws Exception;
    AuthResponse login(LoginRequest request) throws Exception;
}
