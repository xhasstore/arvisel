import java.time.LocalTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RestaurantApp {

    /* ===================== KLASA TABLE ===================== */
    static class Table {
        int number;
        int seats;
        boolean free;

        // Konstruktor
        Table(int number, int seats) {
            this.number = number;
            this.seats = seats;
            this.free = true;
        }

        void occupy() {
            free = false;
        }

        void release() {
            free = true;
        }

        @Override
        public String toString() {
            return "Table " + number +
                    " | Seats: " + seats +
                    " | Status: " + (free ? "FREE" : "OCCUPIED");
        }
    }

    /* ===================== KLASA ORDER ===================== */
    static class Order {
        int id;
        int tableNumber;
        String description;
        boolean completed;
        LocalTime time;

        Order(int id, int tableNumber, String description) {
            this.id = id;
            this.tableNumber = tableNumber;
            this.description = description;
            this.completed = false;
            this.time = LocalTime.now();
        }

        void complete() {
            completed = true;
        }

        @Override
        public String toString() {
            return "Order #" + id +
                    " | Table: " + tableNumber +
                    " | " + description +
                    " | Time: " + time +
                    " | Status: " + (completed ? "Completed" : "Pending");
        }
    }

    /* ===================== KLASA MANAGER ===================== */
    static class RestaurantManager {
        List<Table> tables = new ArrayList<>();
        List<Order> orders = new ArrayList<>();

        // shto tavolina
        void addTable(Table t) {
            tables.add(t);
        }

        // krijo porosi
        void createOrder(Order o) {
            for (Table t : tables) {
                if (t.number == o.tableNumber && t.free) {
                    t.occupy();
                    orders.add(o);
                    System.out.println("Order added: " + o);
                    return;
                }
            }
            System.out.println("Table not available!");
        }

        // përfundo porosi
        void completeOrder(int orderId) {
            for (Order o : orders) {
                if (o.id == orderId && !o.completed) {
                    o.complete();
                    freeTable(o.tableNumber);
                    System.out.println("Order completed: " + o);
                    return;
                }
            }
        }

        // liro tavolinën
        void freeTable(int tableNumber) {
            for (Table t : tables) {
                if (t.number == tableNumber) {
                    t.release();
                }
            }
        }

        // shfaq tavolinat
        void showTables() {
            System.out.println("\n--- TABLE STATUS ---");
            for (Table t : tables) {
                System.out.println(t);
            }
        }

        // shfaq porositë aktive
        void showActiveOrders() {
            System.out.println("\n--- ACTIVE ORDERS ---");
            for (Order o : orders) {
                if (!o.completed) {
                    System.out.println(o);
                }
            }
        }
    }

    /* ===================== MAIN ===================== */
    public static void main(String[] args) {

        RestaurantManager manager = new RestaurantManager();

        // krijo 5 tavolina si në foto
        manager.addTable(new Table(1, 4));
        manager.addTable(new Table(2, 4));
        manager.addTable(new Table(3, 4));
        manager.addTable(new Table(4, 4));
        manager.addTable(new Table(5, 4));

        manager.showTables();

        // shto porosi
        manager.createOrder(new Order(1, 2, "peshk tav dheu"));
        manager.createOrder(new Order(2, 4, "makarona buk e thekur"));

        manager.showActiveOrders();
        manager.showTables();

        // përfundo porosi
        manager.completeOrder(1);

        manager.showTables();
    }
}
