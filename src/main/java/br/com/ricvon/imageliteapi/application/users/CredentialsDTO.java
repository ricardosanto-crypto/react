package br.com.ricvon.imageliteapi.application.users;

import lombok.Data;

@Data 
public class CredentialsDTO {
    private String name;
    private String email;
    private String password;
}
