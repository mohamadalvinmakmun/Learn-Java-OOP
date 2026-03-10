public class ManagerApp {
    static void main() {

        var manager = new Manager("Eko");
        manager.sayHello("Alvin");;

        var vp = new VicePresident("Joko");
        vp.sayHello("Alvin");

        System.out.println(manager);
        System.out.println(manager.toString());
        System.out.println(vp);
        System.out.println(vp.toString());
    }
}
