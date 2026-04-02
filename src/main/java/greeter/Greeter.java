package greeter;

public class Greeter {
    private Strategy Strategy;

    public Greeter(Strategy strategy) {
        this.Strategy = strategy;
    }

    public String greet() {
        return Strategy.greet();
    }

    public void setGreetingStrategy(Strategy strategy) {
        this.Strategy = strategy;
    }
}