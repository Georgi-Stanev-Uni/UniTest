package org.example.strategies;

public class SleepingInBusStrategy implements ArrivalStrategy {
    @Override
    public String arrive() {
        return "Пристига след спане в автобус.";
    }
}