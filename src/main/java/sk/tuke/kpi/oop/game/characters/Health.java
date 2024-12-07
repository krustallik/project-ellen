package sk.tuke.kpi.oop.game.characters;

import java.util.ArrayList;
import java.util.List;

public class Health {
    private int value;
    private final int maxValue;
    private final List<FatigueEffect> fatigueEffects;

    public Health(int initialValue, int maxValue) {
        if (initialValue < 0 || maxValue <= 0 || initialValue > maxValue) {
            throw new IllegalArgumentException("Invalid health values");
        }
        this.value = initialValue;
        this.maxValue = maxValue;
        this.fatigueEffects = new ArrayList<>();
    }

    public Health(int maxValue) {
        this(maxValue, maxValue);
    }

    public int getValue() {
        return value;
    }

    public void refill(int amount) {
        if (amount > 0) {
            value = Math.min(value + amount, maxValue);
        }
    }

    public void restore() {
        value = maxValue;
    }

    public void drain(int amount) {
        if (amount > 0) {
            value = Math.max(value - amount, 0);
            if (value == 0) {
                triggerFatigueEffects();
            }
        }
    }

    public void exhaust() {
        if (value > 0) {
            value = 0;
            triggerFatigueEffects();
        }
    }

    public void onFatigued(FatigueEffect effect) {
        fatigueEffects.add(effect);
    }

    private void triggerFatigueEffects() {
        if (!fatigueEffects.isEmpty()) {
            for (FatigueEffect effect : fatigueEffects) {
                effect.apply();
            }
            fatigueEffects.clear();
        }
    }

    @FunctionalInterface
    public interface FatigueEffect {
        void apply();
    }
}
