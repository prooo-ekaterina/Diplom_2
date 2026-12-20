package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class UserModel {
private String name;
private String email;
private String password;

public UserModel(String email, String password) {
    this.email = email;
    this.password = password;
}
}
