package programmer.zaman.now.application;

import programmer.zaman.now.data.HelloWord;

public class HelloWordApp {
    static void main() {

        HelloWord english = new HelloWord() {

            public void sayHello() {
                System.out.println("Hello");
            }

            public void sayHello(String name) {
                System.out.println("Hello " + name);
            }
        };

        english.sayHello();
        english.sayHello("Eko");
    }
}
