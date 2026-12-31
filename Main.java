public class Main {
    public static void main(String[] args) {
        String[] roads = {"North Road", "East Road", "South Road", "West Road"};

        for (String road : roads) {
            TrafficSignal signal = new TrafficSignal(road, 30, 5, 20);
            signal.changeLight();
            System.out.println();
        }
    }
}
