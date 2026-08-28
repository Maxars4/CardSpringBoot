package org.maxars.program;

import org.maxars.model.User;
import org.maxars.repository.CardRepository;
import org.maxars.repository.CategoryRepository;
import org.maxars.repository.UserRepository;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        CategoryRepository categoryRepository = new CategoryRepository();
        CardRepository cardRepository = new CardRepository();

        try {
            /*User user = new User("1", "1", "1");
            userRepository.add(user);
            System.out.println(user);

            User user2 = new User("2", "2", "2");
            userRepository.add(user2);
            System.out.println(user2);*/

            List<User> list = userRepository.getUserList();
            System.out.println(list);

            User getUserById = userRepository.getById(1);
            System.out.println(getUserById);

            User getUserByLoginAndPassword = userRepository.getByLoginAndPassword("1", "1");
            System.out.println(getUserByLoginAndPassword);

            User delete = userRepository.delete(1);
            System.out.println(delete);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}