package org.kejie.builder;


/**
 * @author guokejie
 * @Date 2025/8/27 21:40
 */
public class User {
    private String name;
    private int age;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public static class Builder {
        private String name;
        private int age;

        private Builder() {
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public User build() {
            User user = new User(this);
            if (age < 10 && "Tom".equals(name)) {
                throw new IllegalArgumentException("");
            }
            if (age > 10 && "Jerry".equals(name)) {
                throw new IllegalArgumentException("");
            }
            return user;
        }
    }
}
