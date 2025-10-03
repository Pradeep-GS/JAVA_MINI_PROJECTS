import java.util.*;

class Patient {
    private String name;
    private int age;
    private String disease;
    private boolean isadmit;

    Patient(String name, int age, String disease) {
        this.name = name;
        this.age = age;
        this.isadmit = false;
        this.disease = disease;
    }

    public String getName() {
        return name;
    }

    public String getDisease() {
        return disease;
    }

    public int getAge() {
        return age;
    }

    public String getIsadmit() {
        return isadmit ? "Discharged" : "Admitted";
    }

    public void change() {
        this.isadmit = !isadmit;
    }
}

public class Hospital_Patient_Management_System {
    static ArrayList<Patient> patientArrayList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addPatient() {
        sc.nextLine();
        System.out.print("Enter The Patient Name : ");
        String name = sc.nextLine();
        System.out.print("Enter The Patient Age : ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter The Patient Disease");
        String disease = sc.nextLine();
        patientArrayList.add(new Patient(name, age, disease));
    }

    public static void displayPatient() {
        int f = 1;
        if (patientArrayList.isEmpty()) {
            System.out.println("No Patient Record Is Found");
            return;
        }
        for (Patient p : patientArrayList) {
            System.out.println(f++ + p.getName() + " And The Status Is " + p.getIsadmit());
        }
    }

    public static void SearchPatients() {
        sc.nextLine();
        System.out.print("Enter The Patient Name To See Record : ");
        String name = sc.next();
        for (Patient p : patientArrayList) {
            if (name.equalsIgnoreCase(p.getName())) {
                System.out.printf("Name : %s\nAge : %d\nDisease : %s\n", p.getName(), p.getAge(), p.getDisease());
                return;
            }
        }
        System.out.println("No Record Found");
    }

    public static void removePatient() {
        System.out.print("Enter The Patient Id To Remove");
        int id = sc.nextInt();
        if (id > 0 && id <= patientArrayList.size()) {
            patientArrayList.remove(id - 1);
        }
    }

    public static void updatePatient() {
        System.out.print("Enter The Patient Id To Update Record : ");
        int id = sc.nextInt();
        if (id > 0 && id <= patientArrayList.size()) {
            patientArrayList.get(id - 1).change();
        }
    }

    public static void main(String[] args) {
        int i = 1;
        while (i != 6) {
            System.out.println("******************************");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patient");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Remove Patient");
            System.out.println("6. Exit System");
            System.out.print("Enter Your Option : ");
            i = sc.nextInt();
            int op = i;
            System.out.println("******************************");
            switch (op) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    displayPatient();
                    break;
                case 3:
                    SearchPatients();
                    break;
                case 4:
                    displayPatient();
                    updatePatient();
                    break;
                case 5:
                    displayPatient();
                    removePatient();
                    break;
                default:
                    System.out.println("Thank You");
            }
        }
    }
}