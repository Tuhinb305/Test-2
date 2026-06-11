import java.util.*;
import java.util.stream.Collectors;

class User {
    String name;
    int age;

    User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    int getAge() {
        return age;
    }
}

public class GroupingElements {
    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("Rahul", 25),
                new User("Amit", 30),
                new User("Priya", 25)
        );

        Map<Integer, List<User>> map =
                users.stream()
                        .collect(Collectors.groupingBy(User::getAge));

        System.out.println(map);
    }
}