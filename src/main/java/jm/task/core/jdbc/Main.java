package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // реализуйте алгоритм здесь
        List<User> initList = new ArrayList<>();
        initList.add(new User("Иван", "Иванов" , (byte) 25));
        initList.add(new User("Петр", "Петров" , (byte) 27));
        initList.add(new User("Василий", "Васильев" , (byte) 28));
        initList.add(new User("Михаил", "Михайлов" , (byte) 30));

        UserService userService = new UserServiceImpl();
        userService.createUsersTable();
        for (User user : initList) {
            userService.saveUser(user.getName(), user.getLastName(), user.getAge());
            System.out.printf("User с именем — %s добавлен в базу данных%n", user.getName());
        }
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            System.out.println(user);
        }
        userService.cleanUsersTable();
        userService.dropUsersTable();
        Util.closeConnection();
    }
}
