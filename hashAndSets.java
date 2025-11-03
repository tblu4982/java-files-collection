import java.util.HashSet;

public class hashAndSets {
    public static void main (String[] args){
        HashSet<String> animals = new HashSet<String>();

        animals.add("Dog");
        animals.add("Cat");
        animals.add("Cow");
        
        for (String animal : animals){
            System.out.println(animal);
        }
    }
}