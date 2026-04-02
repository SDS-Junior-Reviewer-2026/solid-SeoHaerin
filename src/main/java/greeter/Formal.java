package greeter;

public class Formal implements Strategy {
    @Override
    public String greet() {
        return "Good evening, sir.";
    }
}

