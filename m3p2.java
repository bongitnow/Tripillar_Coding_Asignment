//program to demonstrate single inheritance with a base class Animal and derived class Dog
class Animal{
    void eat(){
    System.out.println("class animal");}
}
class Dog extends Animal{
    void bark(){
        System.out.println("class dog");}
    }
class m3p2{
    public static void main(String[] args){
        Dog d= new Dog();
        d.eat();
        d.bark();
    }
}