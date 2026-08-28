package org.maxars.service;

import org.maxars.model.User;

import java.util.List;

public interface UserService {
    void add(User user);

    User addHash(User user);

    List<User> get();

    User get(long id);

    User get(String login);

    User update(User user);

    User delete(long id);
}
