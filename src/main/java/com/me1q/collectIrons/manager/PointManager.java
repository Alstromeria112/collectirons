package com.me1q.collectIrons.manager;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PointManager {
    private final Map<UUID, Integer> points = new HashMap<>();

    public void addPoints(UUID playerId, int amount) {
        points.put(playerId, getPoints(playerId) + amount);
    }

    public int getPoints(UUID playerId) {
        return points.getOrDefault(playerId, 0);
    }

    public void setPoints(UUID playerId, int amount) {
        points.put(playerId, amount);
    }
}
