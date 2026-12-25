
import java.util.*;


public class Main {

    public static void main(String[] args) {

        Elevator e1 = new Elevator(1);
        Elevator e2 = new Elevator(2);

        List<Elevator> elevators = Arrays.asList(e1, e2);

        ElevatorController controller =
                new ElevatorController(
                        elevators,
                        new NearestElevatorStrategy()
                );

        // External requests
        Elevator assigned = controller.requestElevator(
                5, Direction.UP
        );

        // Internal request
        controller.selectFloor(assigned.getId(), 8);

        Elevator assigned2 = controller.requestElevator(
                3, Direction.DOWN
        );

        controller.selectFloor(assigned2.getId(), 1);

        // Run elevators
        controller.runElevators();
    }
}
