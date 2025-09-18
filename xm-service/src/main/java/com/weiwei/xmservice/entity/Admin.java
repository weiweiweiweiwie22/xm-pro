package com.weiwei.xmservice.entity;

public class Admin extends Account {

    // 不需要重新声明任何字段！它们已经从 Account 继承了。

    // 提供构造函数，用于调用父类的构造函数来初始化继承来的字段。
    public Admin(Integer id, String username, String password, String role, String name,String newPassword, String avatar) {
        // 'super()' 用于调用父类(Account)的构造函数。
        super(id, username, password, role, name,newPassword, avatar);
    }

    // 提供一个默认的无参构造函数
    public Admin() {
        super(); // 调用父类的无参构造函数
    }

    // 同样，不需要重写 getter 和 setter！它们也已经继承了。
    // 当你调用一个 Admin 对象的 getId() 方法时，会自动调用 Account 类中定义的那个方法。
}