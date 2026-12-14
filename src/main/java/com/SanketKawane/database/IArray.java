package com.SanketKawane.database;

import com.SanketKawane.exception.IncompatibleTypeException;
import com.SanketKawane.exception.KeyNotFoundException;

public interface IArray {

    boolean put(Object object) throws KeyNotFoundException;

    Object get(int index);

    String getString(int index) throws IncompatibleTypeException;

    int getInt(int index) throws IncompatibleTypeException;

    Double getDouble(int index) throws IncompatibleTypeException;

    IArray getArray(int index) throws IncompatibleTypeException;

    ICustomObject getObject(int index) throws IncompatibleTypeException;

    Object remove(int index) throws Exception;
}