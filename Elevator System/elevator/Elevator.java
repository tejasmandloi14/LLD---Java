import java.util.*;

class Elevator {

    private int id;
    private int currentFloor;
    private Direction direction;
    private ElevatorStatus status;

    private TreeSet<Integer> requests;
    private Door door;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.direction = Direction.IDLE;
        this.status = ElevatorStatus.IDLE;
        this.requests = new TreeSet<>();
        this.door = new Door();
    }

    public int getId() {
        return id;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public Direction getDirection() {
        return direction;
    }

    public ElevatorStatus getStatus() {
        return status;
    }

    public void addRequest(int floor) {
        requests.add(floor);

        if (direction == Direction.IDLE && floor != currentFloor) {
            direction = floor > currentFloor
                    ? Direction.UP : Direction.DOWN;
        }
    }

    public boolean canServe(int floor, Direction requestedDirection) {

        if (direction == Direction.IDLE) {
            return true;
        }

        if (direction != requestedDirection) {
            return false;
        }

        if (direction == Direction.UP && floor >= currentFloor) {
            return true;
        }

        return direction == Direction.DOWN && floor <= currentFloor;
    }

    // Move elevator by one floor
    public void move() {

        if (requests.isEmpty()) {
            direction = Direction.IDLE;
            status = ElevatorStatus.IDLE;
            return;
        }

        // Serve current floor first
        if (requests.remove(currentFloor)) {
            status = ElevatorStatus.DOOR_OPEN;
            door.open();

            System.out.println("Elevator " + id +
                    " stopped at floor " + currentFloor);

            door.close();
            status = ElevatorStatus.MOVING;
        }

        // Find next stop in current direction
        Integer nextFloor = null;

        if (direction == Direction.UP) {
            nextFloor = requests.higher(currentFloor);

            if (nextFloor == null) {
                direction = Direction.DOWN;
            }
        }

        if (direction == Direction.DOWN) {
            nextFloor = requests.lower(currentFloor);

            if (nextFloor == null) {
                direction = Direction.UP;
            }
        }

        // No more requests
        if (nextFloor == null) {
            if (requests.isEmpty()) {
                direction = Direction.IDLE;
                status = ElevatorStatus.IDLE;
            }
            return;
        }

        status = ElevatorStatus.MOVING;

        if (nextFloor > currentFloor) {
            currentFloor++;
        } else {
            currentFloor--;
        }

        System.out.println("Elevator " + id +
                " moving " + direction +
                " | Current floor: " + currentFloor);
    }

    public boolean hasRequests() {
        return !requests.isEmpty();
    }

    public void run() {
        while (hasRequests()) {
            move();
        }

        status = ElevatorStatus.IDLE;
        direction = Direction.IDLE;
    }
}