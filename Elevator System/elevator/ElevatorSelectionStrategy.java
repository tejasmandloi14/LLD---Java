import java.util.*;

interface ElevatorSelectionStrategy {

    Elevator selectElevator(
            List<Elevator> elevators,
            int floor,
            Direction direction
    );
}
