package com.SanketKawane.command;

import com.SanketKawane.exception.KeyNotFoundException;

public interface IDatabaseCommands {

    Object execute (Object object) throws KeyNotFoundException;

    Object undo() throws KeyNotFoundException;
}
