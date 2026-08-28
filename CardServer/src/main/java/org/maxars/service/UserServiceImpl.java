package org.maxars.service;

import org.maxars.model.User;
import org.maxars.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public void add(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));

            this.userRepository.save(user);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Пользователь уже существует");
        }
    }

    @Override
    public User addHash(User user) {
        return this.userRepository.save(user);
    }

    @Override
    public List<User> get() {
        return this.userRepository.findAll();
    }

    @Override
    public User get(long id) {
        return this.userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Пользователя с таким ID не существует"));
    }

    @Override
    public User get(String login) {
        return this.userRepository.findByLogin(login)
                .orElseThrow(() -> new IllegalArgumentException("Пользователя с таким логином не существует"));
    }

    @Override
    public User update(User user) {
        try {
            User old = this.get(user.getId());

            old.setLogin(user.getLogin());
            old.setPassword(user.getPassword());
            old.setHash(user.getHash());

            return this.userRepository.save(old);
        } catch (DataIntegrityViolationException e) {
            throw new IllegalArgumentException("Пользователь с таким логином уже существует");
        }
    }

    @Override
    public User delete(long id) {
        User user = this.get(id);

        this.userRepository.delete(user);

        return user;
    }
}
