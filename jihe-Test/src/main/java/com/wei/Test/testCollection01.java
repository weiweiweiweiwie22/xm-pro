package com.wei.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/**
 * 测试Collection便利
 *
 */
public class testCollection01 {
    public static void main(String[] args) {
        Collection c = new ArrayList();
        c.add(100);
        Collection c1 = new ArrayList();
        c1.add(200);
        c1.add(300);
        c.addAll(c1);

        Iterator iterator = c.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }


    }
}
