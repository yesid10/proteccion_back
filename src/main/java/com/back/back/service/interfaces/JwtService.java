package com.back.back.service.interfaces;

import com.back.back.model.Usuario;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    public String getToken(Usuario usuario);
    public String getUsernameFromToken(String token);
    public boolean isTokenValid(String token, UserDetails userDetails);
}
