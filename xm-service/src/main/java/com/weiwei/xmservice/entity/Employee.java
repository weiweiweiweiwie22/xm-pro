package com.weiwei.xmservice.entity;

public class Employee extends Account {

    // 不要重新声明 id, username, password, role, name。

    // 只声明 Employee 类独有的字段。
    private String sex;
    private String no;
    private Integer age;
    private String description;
    private Integer departmentId;
    private String departmentName;

    // 默认构造函数
    public Employee() {
        super();
    }

    // 一个可以初始化所有字段的构造函数。
    // 它接收所有参数，并将通用参数传递给父类去处理。
    public Employee(Integer id, String username, String password, String role, String name, String sex, String no, Integer age, String description, Integer departmentId,String newPassword, String avatar) {
        // 使用 super() 初始化父类的字段。这必须是构造函数的第一行代码。
        super(id, username, password, role, name,newPassword, avatar);

        // 然后，再初始化本类独有的字段。
        this.sex = sex;
        this.no = no;
        this.age = age;
        this.description = description;
        this.departmentId = departmentId;
    }

    // 只需要为新增加的字段提供 Getters 和 Setters。
    // id, name 等字段的 getter/setter 会从 Account 类继承。
    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}