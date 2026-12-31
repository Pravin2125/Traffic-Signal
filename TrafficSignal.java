public class TrafficSignal {
    String roadName;
    int redTime;
    int yellowTime;
    int greenTime;

    TrafficSignal(String roadName, int redTime, int yellowTime, int greenTime) {
        this.roadName = roadName;
        this.redTime = redTime;
        this.yellowTime = yellowTime;
        this.greenTime = greenTime;
    }

    void changeLight() {
        System.out.println(roadName + " Red: " + redTime + " seconds");
        System.out.println(roadName + " Yellow: " + yellowTime + " seconds");
        System.out.println(roadName + " Green: " + greenTime + " seconds");
        System.out.println(roadName + " can go");
    }
}