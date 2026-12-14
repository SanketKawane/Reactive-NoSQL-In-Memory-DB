package com.SanketKawane.command.databaseCommands;

import com.SanketKawane.command.IDatabaseCommands;
import com.SanketKawane.database.Database;
import com.SanketKawane.exception.KeyNotFoundException;

import java.io.Serializable;

public class DatabasePutCommand implements IDatabaseCommands, Serializable {

    private final Object object;
    private Database database;
    private String key;

    public DatabasePutCommand(String key, Object object) {
        this.key = key;
        this.object = object;
    }

    @Override
    public Object execute(Object database) {
        this.database = (Database) database;
        return this.database.put(key, object);
    }

    public Object undo() throws KeyNotFoundException {
        return database.remove(key);
    }
}
