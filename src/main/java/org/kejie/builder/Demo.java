package org.kejie.builder;

/**
 * @author guokejie
 * @Date 2025/8/27 21:56
 */
public class Demo {
    public static void main(String[] args) {
        System.out.println(SQL.select("name", "age").from("user").where("age = 1").buildSql());
        System.out.println(SQL.update().table("user").where("sex = '男'").set("age", "1").set("name", "张三").buildSql());
    }
}
