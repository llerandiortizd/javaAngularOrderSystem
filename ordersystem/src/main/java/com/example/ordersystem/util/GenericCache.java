package com.example.ordersystem.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GenericCache<T>{

    private final Map<String, T> store = new ConcurrentHashMap<>();

    public void put(String key, T value){
        store.put(key, value);
    }

    public T get(String key){
        return store.get(key);
    }

    public boolean contains(String key){
        return store.containsKey(key);
    }

}
