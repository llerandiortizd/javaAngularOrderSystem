package com.example.ordersystem.util;

public class PdfCache extends GenericCache<byte[]> {

    private static PdfCache instance;

    private PdfCache(){
        super();
    }

    public static synchronized PdfCache getInstance(){
        if(instance == null){
            instance = new PdfCache();
        }
        return instance;
    }

    public void store(Long id, byte[] pdf){
        super.put(toKey(id), pdf);
    }

    public byte[] retrieve(Long id){
        return super.get(toKey(id));
    }

    public boolean contains(Long id){
        return super.contains(toKey(id));
    }

    private String toKey(Long id){
        return id.toString();
    }

}