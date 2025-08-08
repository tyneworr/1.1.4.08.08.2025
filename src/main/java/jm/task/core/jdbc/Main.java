package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Ваня", "Петров", (byte) 20);
        System.out.println("User с именем — Ваня добавлен в базу данных");
        userService.saveUser("Дима", "Крылов", (byte) 25);
        System.out.println("User с именем — Дима добавлен в базу данных");
        userService.saveUser("Денис", "Калинин", (byte) 31);
        System.out.println("User с именем — Денис добавлен в базу данных");
        userService.saveUser("Петр", "Минин", (byte) 38);
        System.out.println("User с именем — Петр добавлен в базу данных");

        userService.removeUserById(1);

        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }

        userService.cleanUsersTable();
        userService.dropUsersTable();
    }
}