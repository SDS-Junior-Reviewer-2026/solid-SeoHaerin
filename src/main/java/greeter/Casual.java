package greeter;

public class Casual implements Strategy {
    @Override
    public String greet() {
        return "Sup bro?";
    }
}