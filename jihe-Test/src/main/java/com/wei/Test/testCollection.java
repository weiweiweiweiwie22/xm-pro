package com.wei.Test;

import java.util.ArrayList;
import java.util.Collection;

/**
 * 测试Collection常用的方法
 *
 */
public class testCollection {
    public static void main(String[] args) {
        Collection c = new ArrayList();
        c.add(100);

        Collection c1 = new ArrayList();
        c1.add(200);
        c1.add(300);

        c.addAll(c1);

        String s = c.toString();

//        System.out.println(c.contains(100));
//        System.out.println(c.size());

        Object[] array = c.toArray();
        for (Object o : array){
            System.out.println(o);
        }

//        c.clear();
//        System.out.println(c.size());
//        System.out.println(c.isEmpty());
    }
}
