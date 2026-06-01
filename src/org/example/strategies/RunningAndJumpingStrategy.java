package org.example.strategies;

public class RunningAndJumpingStrategy implements ArrivalStrategy {
    @Override
    public String arrive() {
        return "Пристига с тичане и подскачане.";
    }
}