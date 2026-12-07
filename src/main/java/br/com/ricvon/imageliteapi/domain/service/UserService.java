package br.com.ricvon.imageliteapi.domain.service;

import br.com.ricvon.imageliteapi.domain.AccessToken;
import br.com.ricvon.imageliteapi.domain.entity.User;

public interface UserService {
    User getByEmail(String email);
    User save(User user);
    AccessToken authenticate(String email, String password);

}
