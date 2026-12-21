abstract class RobotModule {
    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module " + moduleId + " initialized");
    }

    abstract void execute();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    void execute() {
        System.out.println("Navigation module: Finding the route");
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }

    void execute() {
        System.out.println("Object detection module: Detecting objects");
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }

    void execute() {
        System.out.println("Obstacle avoidance module: Avoiding obstacles");
    }
}

public class AutonomousRobotControlSystem {
    public static void main(String[] args) {
        RobotModule r1 = new Navigation(1);
        RobotModule r2 = new ObjectDetection(2);
        RobotModule r3 = new ObstacleAvoidance(3);

        r1.initialize();
        r1.execute();

        r2.initialize();
        r2.execute();

        r3.initialize();
        r3.execute();
    }
}
