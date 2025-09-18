package com.wei.Test;

import java.util.*;

public class SequencedCollectionTest {
    public static void main(String[] args) {
//        SequencedCollection c = new ArrayList();
//        c.add(100);
//        Collection c1 = new ArrayList();
//        c1.add(200);
//        c1.add(300);
//        c.addAll(c1);
//
//        c.addFirst("魏");
//        c.addLast("王");
//
//        Iterator iterator = c.iterator();
//
//        while (iterator.hasNext()) {
//            System.out.println(iterator.next());
//        }
//
//        SequencedCollection reversed = c.reversed();
//        Iterator iterator1 = reversed.iterator();
//        while (iterator1.hasNext()) {
//            System.out.println(iterator1.next());
//        }

//        Collection<User> users = new ArrayList<>();
//
//        users.add(new User("王"));
//        users.add(new User("王1"));
//        users.add(new User("王2"));
//        users.add(new User("王3"));
//
//        Iterator<User> iterator = users.iterator();
//        while (iterator.hasNext()) {
//            User user = iterator.next();
//            user.pay();
//        }
//        collection1.get(0);
//        Collection<String> collection = new ArrayList<>();
//
//
//
//        collection.add("1");
//        collection.add("2");
//        collection.add("3");
//        collection.add("4");
//
//        Iterator<String> iterator = collection.iterator();
//        while (iterator.hasNext()) {
//            String next = iterator.next();
//            if ("2".equals(next)){
////                collection.remove(next);
//                iterator.remove();
//            }
//            System.out.println( next);
//        }

        List<String> collection1 = new ArrayList<>();
        collection1.add("1");
        collection1.add("2");
        collection1.add("3");
        collection1.add("4");
        collection1.add("5");

        collection1.add(2, "6");
        collection1.set(2, "7");
        collection1.remove(2);

        ListIterator<String> stringListIterator = collection1.listIterator();

        while (stringListIterator.hasNext()) {
            String next = stringListIterator.next();
            System.out.println(next);
        }
        System.out.println(collection1);


    }
}
