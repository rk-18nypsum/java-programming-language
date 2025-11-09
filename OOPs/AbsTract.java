package OOPs;

public class AbsTract {
    public static void main(String[] args) {
        // Horse h1 = new Horse();
        // h1.eat();
        // h1.walk();
        // Chicken c1 = new Chicken();
        // c1.eat();
        // c1.walk(); // walk depends on the object which is created like it is deifferent in horse and chicken
        SheraHoky s1 = new SheraHoky();
        // Animal -> Horse -> SheraHoky

        // we just created an object of SheraHoky class but the constructor calls are in the order of inheritance that is line by line first parent  then child  then grandchild
    }
    
}
abstract class Animal{
    Animal(){
        System.out.println("animal constructor is called");
    }
    void eat(){ // non abstract methods

        System.out.println("animal eats");
    }
    abstract void walk(); // abstract methods are those methods which do not have implementation 

}
class Horse extends Animal{
    Horse(){
        System.out.println("horse constructor is called");
    }
    void walk(){
        System.out.println("horse walks on 4 legs");
    }
}
class Chicken extends Animal{
    void walk(){
        System.out.println("chicken walks on 2 legs");
    }
}
class SheraHoky extends Horse {
    SheraHoky(){
        System.out.println("Shera hoky constructor is called");
    }

}
