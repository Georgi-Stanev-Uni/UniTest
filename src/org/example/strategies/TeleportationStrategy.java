package org.example.strategies;

public class TeleportationStrategy implements ArrivalStrategy {
    @Override
    public String arrive() {
        return "Пристига чрез телепортация.";
    }
}