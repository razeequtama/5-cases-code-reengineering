import java.util.*;

interface RoomPricingPolicy {
    double basePrice(int hours);
}

class StandardRoomPricing implements RoomPricingPolicy {
    private static final double HOURLY_RATE = 50_000;

    @Override
    public double basePrice(int hours) {
        return hours * HOURLY_RATE;
    }
}

class MeetingRoomPricing implements RoomPricingPolicy {
    private static final double HOURLY_RATE = 120_000;

    @Override
    public double basePrice(int hours) {
        return hours * HOURLY_RATE;
    }
}

class HallRoomPricing implements RoomPricingPolicy {
    private static final double HOURLY_RATE = 300_000;

    @Override
    public double basePrice(int hours) {
        return hours * HOURLY_RATE;
    }
}

class RoomPricingPolicies {
    private static final int HIGH_FLOOR_THRESHOLD = 5;
    private static final double HIGH_FLOOR_MULTIPLIER = 1.2;
    private static final RoomPricingPolicy DEFAULT_POLICY = new HallRoomPricing();
    private static final Map<String, RoomPricingPolicy> POLICIES = Map.of(
        "standard", new StandardRoomPricing(),
        "meeting", new MeetingRoomPricing(),
        "hall", DEFAULT_POLICY
    );

    static double calculatePrice(Room room, int hours) {
        double price = POLICIES.getOrDefault(room.type, DEFAULT_POLICY).basePrice(hours);
        if (room.floor >= HIGH_FLOOR_THRESHOLD) {
            price *= HIGH_FLOOR_MULTIPLIER;
        }
        return price;
    }
}
