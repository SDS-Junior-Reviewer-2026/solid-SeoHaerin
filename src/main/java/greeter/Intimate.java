package greeter;

public class Intimate implements Strategy {
    @Override
    public String greet() {
        return "Hello Darling!";
    }
}