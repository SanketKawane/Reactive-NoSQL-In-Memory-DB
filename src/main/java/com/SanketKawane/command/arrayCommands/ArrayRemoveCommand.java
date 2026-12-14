package com.SanketKawane.command.arrayCommands;

import com.SanketKawane.command.IDatabaseCommands;
import com.SanketKawane.database.Array;


import java.io.Serializable;

public class ArrayRemoveCommand implements IDatabaseCommands, Serializable {
    private int index;
    private Array array;
    private Object removedValue;

    public ArrayRemoveCommand(int index) {
        this.index = index;
    }

    public Object execute(Object array) {
        this.array = (Array) array;
        removedValue =  this.array.remove(this.index);
        return removedValue;
    }

    public Object undo() {
        return array.put(removedValue);
    }

}
