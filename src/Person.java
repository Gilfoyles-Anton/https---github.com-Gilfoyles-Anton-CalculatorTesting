public class Person {

    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;  // 修正：将 age 赋值给 this.age
    }

    public void displayInfo(){
        System.out.println("Name: " + name + ", Age: " + age);
    }
    
    public static void main(String[] args) {
        Person person = new Person("Alice", 30);
        person.displayInfo();
        System.out.println("thank you very much!");
    }
}