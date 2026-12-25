public class Main {
    public static void main(String[] args) {


        String station = "SFO";
        String flightNumber = "BR027";
        int totalTasks = 8;
        int completedTasks = 6;

        double completionRate = (double) completedTasks / totalTasks * 100;
        int pendingTasks = totalTasks - completedTasks;

        System.out.println("================================");
        System.out.println("   Airport Operations Manager");
        System.out.println("================================");

        System.out.println("Station: " + station);
        System.out.println("System Status: Online");
        System.out.println("Version: 0.1");
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Total Tasks: " + totalTasks);
        System.out.println("Completed Tasks: " + completedTasks);
        System.out.println("Pending Tasks: " + pendingTasks);
        System.out.printf("Completion Rate: %.2f%%%n" , completionRate);
        
    }
    
}
