import java.util.*;

class NearestElevatorStrategy implements ElevatorSelectionStrategy {

    @Override
    public Elevator selectElevator(
            List<Elevator> elevators,
            int floor,
            Direction direction
    ) {

        Elevator selected = null;
        int minDistance = Integer.MAX_VALUE;

        // Prefer elevators that can serve this request
        for (Elevator elevator : elevators) {

            if (!elevator.canServe(floor, direction)) {
                continue;
            }

            int distance = Math.abs(
                    elevator.getCurrentFloor() - floor
            );

            if (distance < minDistance) {
                minDistance = distance;
                selected = elevator;
            }
        }

        // Fallback: choose the nearest elevator
        if (selected == null) {
            for (Elevator elevator : elevators) {

                int distance = Math.abs(
                        elevator.getCurrentFloor() - floor
                );

                if (distance < minDistance) {
                    minDistance = distance;
                    selected = elevator;
                }
            }
        }

        return selected;
    }
}