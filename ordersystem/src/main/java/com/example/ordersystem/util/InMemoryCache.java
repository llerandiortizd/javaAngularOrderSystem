package com.example.ordersystem.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCache<T> extends GenericCache<T>{

    private static InMemoryCache<?> instance;

    private InMemoryCache() {
        super();
    }

    // Método para obtener la instancia singleton genérica
    @SuppressWarnings("unchecked")
    public static synchronized <T> InMemoryCache<T> getInstance() {
        if (instance == null) {
            instance = new InMemoryCache<>();
        }
        return (InMemoryCache<T>) instance;
    }

}
