package com.wei.Test;

public class Myclass<T> {
    private T name;

    public Myclass(T name) {
        this.name = name;
    }

    public T getName() {
        return name;
    }

    public void setName(T name) {
        this.name = name;
    }

    public static void main(String[] args) {
        Myclass<String> myclass = new Myclass<>("wei");
        System.out.println(myclass.getName());
    }
}
