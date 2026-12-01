package restaurant.ui;

import restaurant.common.Inspection;
import restaurant.common.RestaurantSummary;
import restaurant.processor.RestaurantProcessor;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class UI {
    private static final String NO_DATA = "No data found";

    private RestaurantProcessor processor;

    public UI(RestaurantProcessor rp){
        this.processor = rp;
    }

    public void doInspectionForRestaurant(Scanner scanner){
        System.out.println("Enter a restaurant name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println(NO_DATA);
            return;
        }
        Optional<Inspection> inspection = processor.getInspectionForRestaurant(name.toUpperCase());
        System.out.println(inspection.map(Inspection::toString).orElse(NO_DATA));
    }

    public void doRestaurantInfo(Scanner scanner){
        System.out.println("Enter a restaurant name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println(NO_DATA);
            return;
        }
        Optional<RestaurantSummary> summary = processor.getRestaurantInfo(name);
        System.out.println(summary.map(RestaurantSummary::toString).orElse(NO_DATA));
    }

    public void doRestaurantsInNeighborhood(Scanner scanner){
        System.out.println("Enter a neighborhood name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println(NO_DATA);
            return;
        }
        List<RestaurantSummary> list = processor.getRestaurantsInNeighborhood(name);
        if (list.isEmpty()) {
            System.out.println(NO_DATA);
        } else {
            list.forEach(r -> System.out.println(r));
        }
    }

    public void showMenu(){
        System.out.println("1: Show inspection for restaurant\n2: Show restaurant info\n3: Get restaurants in neighborhood\n0: Exit");
    }

    public void start() {

        Scanner scanner = new Scanner(System.in);
        while (true){
            showMenu();
            System.out.println("Hello! Please select an option: ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();
            if (input.equals("1")){
                doInspectionForRestaurant(scanner);
            } else if (input.equals("2")){
                doRestaurantInfo(scanner);
            } else if (input.equals("3")){
                doRestaurantsInNeighborhood(scanner);
            } else if (input.equals("0")){
                break;
            } else {
                System.out.println("Invalid selection");
            }
        }

    }
}
