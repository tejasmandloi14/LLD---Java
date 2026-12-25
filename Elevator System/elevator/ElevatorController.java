import java.util.*;

class ElevatorController {

    private List<Elevator> elevators;
    private ElevatorSelectionStrategy strategy;

    public ElevatorController(
            List<Elevator> elevators,
            ElevatorSelectionStrategy strategy
    ) {
        this.elevators = elevators;
        this.strategy = strategy;
    }

    // External request: user calls elevator
    public Elevator requestElevator(int floor, Direction direction) {

        Elevator elevator = strategy.selectElevator(
                elevators, floor, direction
        );

        if (elevator == null) {
            throw new IllegalStateException("No elevators available");
        }

        System.out.println("Elevator " + elevator.getId()
                + " assigned to floor " + floor);

        elevator.addRequest(floor);

        return elevator;
    }

    // Internal request: user selects destination
    public void selectFloor(int elevatorId, int floor) {

        for (Elevator elevator : elevators) {

            if (elevator.getId() == elevatorId) {
                elevator.addRequest(floor);
                return;
            }
        }

        throw new IllegalArgumentException("Invalid elevator ID");
    }

    public void runElevators() {
        for (Elevator elevator : elevators) {
            elevator.run();
        }
    }
}