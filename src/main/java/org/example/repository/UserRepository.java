package org.example.repository;


import org.example.db.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    public UserRepository(DatabaseConnection databaseConnection) {
        this.databaseConnection = databaseConnection;
    }

    private DatabaseConnection databaseConnection;

    public List<String> findAll() {
        return databaseConnection.getUsers();

    }

    public void save(String user) {
        databaseConnection.addUser(user);
    }

}
