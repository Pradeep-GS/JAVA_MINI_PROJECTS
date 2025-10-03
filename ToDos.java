import java.util.*;

class todo {
    private final String list;
    private boolean iscomplete;

    todo(String list) {
        this.list = list;
        this.iscomplete = false;
    }

    public void markcomplete() {
        this.iscomplete = true;
    }

    public String gettitle() {
        return list;
    }

    public String getstatus() {
        return iscomplete ? "Completed" : "Not Completed";
    }
}

public class ToDos {
    static ArrayList<todo> todoArrayList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addTask() {
        sc.nextLine();
        System.out.print("Enter Your Task Here : ");
        String list = sc.nextLine();
        todoArrayList.add(new todo(list));

    }

    public static void display() {
        if (todoArrayList.isEmpty()) {
            System.out.println("No Items Is Found");
        }
        int f = 1;
        for (todo t : todoArrayList) {
            System.out.println(f++ + " " + t.gettitle() + " Status Is " + t.getstatus());
        }
    }

    public static void update() {
        System.out.print("Enter Task Number to Update : ");
        int num = sc.nextInt();
        if (todoArrayList.isEmpty()) {
            System.out.println("No Item Found");
            return;
        }
        if (num > 0 && num <= todoArrayList.size()) {
            todoArrayList.get(num - 1).markcomplete();
        }
    }

    public static void remove() {
        System.out.print("Enter Task Number to Remove : ");
        int num = sc.nextInt();
        if (todoArrayList.isEmpty()) {
            System.out.println("No Item Found");
            return;
        }
        if (num > 0 && num <= todoArrayList.size()) {
            todoArrayList.remove(num - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println("Welcome To ToDo's");
        int i = 1;
        while (i != 5) {
            System.out.println("##############################################");
            System.out.println("1.Add Task");
            System.out.println("2.View Task");
            System.out.println("3.Update Task");
            System.out.println("4.Delete Task");
            System.out.println("5.Exit");
            System.out.print("Enter Your Option : ");
            i = sc.nextInt();
            System.out.println("##############################################");
            int op = i;
            switch (op) {
                case 1:
                    addTask();
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    display();
                    update();
                    break;
                case 4:
                    display();
                    remove();
                    break;
                default:
                    System.out.println("### Thank You ###");
            }
        }
    }
}