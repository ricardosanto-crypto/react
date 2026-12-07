package br.com.ricvon.imageliteapi.infra.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.ricvon.imageliteapi.domain.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

    User findByEmail(String email);

}
