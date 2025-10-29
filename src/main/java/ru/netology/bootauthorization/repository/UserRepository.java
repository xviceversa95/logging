package ru.netology.bootauthorization.repository;

import ru.netology.bootauthorization.service.Authorities;

import java.util.*;

public class UserRepository {
//захардкодим чтобы можно было потестить
    public Map<String, String> credentials = Map.of(("Anna"), "password");
    public Map<String, List<Authorities>> authorities = Map.of(("Anna"),
                                                        List.of(Authorities.WRITE, Authorities.DELETE));



    public List<Authorities> getUserAuthorities(String user, String password) {;
        if (credentials.containsKey(user)) {
            if (password.equals(credentials.get(user))) {
                return authorities.get(user);
            }
        }
        return Collections.emptyList();
    }
}
