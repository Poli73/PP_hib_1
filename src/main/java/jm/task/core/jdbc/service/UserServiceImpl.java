package jm.task.core.jdbc.service;

import jm.task.core.jdbc.dao.UserDao;


import jm.task.core.jdbc.dao.UserHibernateDaoImpl;
import jm.task.core.jdbc.model.User;

import java.sql.SQLException;
import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDao userDaoHib = new UserHibernateDaoImpl();

    @Override
    public void createUsersTable() {
        userDaoHib.createUsersTable();

    }

    @Override
    public void dropUsersTable() {
        userDaoHib.dropUsersTable();

    }

    @Override
    public void saveUser(String name, String lastName, byte age) throws SQLException {
        userDaoHib.saveUser(name, lastName, age);
    }

    @Override
    public void removeUserById(long id) {
        userDaoHib.removeUserById(id);

    }

    @Override
    public List<User> getAllUsers() {return userDaoHib.getAllUsers();
    }

    @Override
    public void cleanUsersTable() {
        userDaoHib.cleanUsersTable();

    }
}



