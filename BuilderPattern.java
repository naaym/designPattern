
class User {
    String name;
    int age;
    String email;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
    }
    static class Builder {
        private String name;
        private int age;
        private String email;
        public Builder (){};

        public Builder Name(String name) {
            this.name = name;
            return this;
        }

        public Builder Age(int age) {
            this.age = age;
            return this;
        }

        public Builder Email(String email) {
            this.email = email;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}


public class BuilderPattern {
    public static void main(String[] args) {

    User u = new User.Builder()
            .Age(10)
            .Email("email@email.com")
            .Name("name")
            .build();
    System.out.println(u.email);
    }
}
