//cria duas classes: Person e PersonExample
//a classe PersonExample é a aplicação em que em que o método main vai criar um objeto da classe Person e mostrar como usar suas funcionalidades

class Person {
    private String name;
    private static int count;

    Person(String aName) {
        this.name = aName;
        Person.count++;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String aName) {
        this.name = aName;
    }
    
    public static int getCount(){
        return Person.count;
    }
}

public class PersonExample {
    public static void main(String[] args) {
        Person p1 = new Person("Renata");
        Person p2 = new Person("João");
        System.out.println(p1.getName()); //Renata
        System.out.println(p2.getName()); //João
        System.out.println(Person.getCount()); //2
        p1.setName("Renata Rodrigues Coelho");
        p2.setName("João Silva");
        System.out.println(p1.getName()); //Renata Rodrigues Coelho
        System.out.println(p2.getName()); //joão Silva
    }
}