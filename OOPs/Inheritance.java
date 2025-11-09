package OOPs;

public class Inheritance {
    public static void main(String[] args) {
        Army a1 = new Army();
        a1.duty();
        a1.defence();
     
        CRPF c1 = new CRPF();
        c1.war();
        c1.control();
        c1.eat();
    }

    
}
class ArmedForce{
    void duty(){
        System.out.println("maintain the sovereignty of nation");
    }
    void defence (){
        System.out.println("defend the nation from external threats");

    }
    void eat(){
        System.out.println("eat healthy");
    }
}
class Army extends ArmedForce{
    void  run(){        
        System.out.println("Army runs in combat field");
    }
    void war(){
        System.out.println("Army fights war on land");
    }
}

class CRPF extends Army{
    void  control(){
        System.out.println("CRPF controls riots and crowd");
    }
    void  assist(){
        System.out.println("CRPF assists the police");
    }
}
