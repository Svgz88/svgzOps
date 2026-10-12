package com.example.demo.user.domain.port.out;

import com.example.demo.user.domain.model.TokenPayLoad;
import com.example.demo.user.domain.model.User;

import java.util.Optional;

public interface TokenProviderPort {
    // Generera en JWT sträng baserat på användaren(email)
    //Varför port.out? För att beroende till infrastrukturen ligger utanför min affärslogik,
    String generateToken(User user);

    Optional<TokenPayLoad> extractPayLoad(String token);
}
