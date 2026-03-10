public class PersonApp {
    static void main() {

        var person1 = new Person("Eko", "Subang" );
        // person1.country = "Amerika"; Bakal Erorr karena sudah final

        System.out.println(person1.name);
        System.out.println(person1.address);
        System.out.println(person1.country);

        person1.sayHello("Alvin ");

        Person person2 = new Person("Budi");
        Person person3;
           person3 = new Person();
        person3.name = "Joko";
        person3.sayHello("Alvin ");

    }
}
