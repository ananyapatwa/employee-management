package jdk8;

public class lamb {
    public static void main(String[] args) {
        System.out.println("Here it comes");
    inter i =( a, b) -> a+b;
        System.out.println(i.sum(2,4));
        System.out.println(i.sum(5,7));
        inter2 j = () ->System.out.println("hello from sayhello()");
        j.sayHello();
    }

}
