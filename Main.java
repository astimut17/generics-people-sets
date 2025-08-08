import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class Copil {
    private String nume;
    private int varsta;

    public Copil(String nume, int varsta) {
        this.nume = nume;
        this.varsta = varsta;
    }

    public String getNume() {
        return nume;
    }

    public int getVarsta() {
        return varsta;
    }
}

class Adult {
    private String nume;
    private int varsta;

    public Adult(String nume, int varsta) {
        this.nume = nume;
        this.varsta = varsta;
    }

    public String getNume() {
        return nume;
    }

    public int getVarsta() {
        return varsta;
    }
}

class Pensionar {
    private String nume;
    private int varsta;

    public Pensionar(String nume, int varsta) {
        this.nume = nume;
        this.varsta = varsta;
    }

    public String getNume() {
        return nume;
    }

    public int getVarsta() {
        return varsta;
    }
}

class SetterGetter<T> {
    private T obj;

    public void set(T obj) {
        this.obj = obj;
    }

    public T get() {
        return obj;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Set<Copil> copii = new HashSet<>();
        Set<Adult> adulti = new HashSet<>();
        Set<Pensionar> pensionari = new HashSet<>();

        System.out.println("nr copii: ");
        int nCopii = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < nCopii; i++) {
            System.out.println("Copil " + (i + 1) + ": Nume:");
            String nume = scanner.nextLine();
            System.out.println("Copil " + (i + 1) + ": Varsta:");
            int varsta = scanner.nextInt();
            scanner.nextLine();
            copii.add(new Copil(nume, varsta));
        }

        System.out.println("nr adulti");
        int nAdulti = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < nAdulti; i++) {
            System.out.println("Adult " + (i + 1) + ": Nume:");
            String nume = scanner.nextLine();
            System.out.println("Adult " + (i + 1) + ": Varsta:");
            int varsta = scanner.nextInt();
            scanner.nextLine();
            adulti.add(new Adult(nume, varsta));
        }

        System.out.println("nr pensionari?");
        int nPensionari = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i < nPensionari; i++) {
            System.out.println("Pensionar " + (i + 1) + ": Nume:");
            String nume = scanner.nextLine();
            System.out.println("Pensionar " + (i + 1) + ": Varsta:");
            int varsta = scanner.nextInt();
            scanner.nextLine();
            pensionari.add(new Pensionar(nume, varsta));
        }

        System.out.println("\nAfisare copii:");
        for (Copil c : copii) {
            SetterGetter<Copil> sg = new SetterGetter<>();
            sg.set(c);
            Copil copil = sg.get();
            System.out.println("Nume: " + copil.getNume() + ", Varsta: " + copil.getVarsta());
        }

        System.out.println("\nAfisare adulti:");
        for (Adult a : adulti) {
            SetterGetter<Adult> sg = new SetterGetter<>();
            sg.set(a);
            Adult adult = sg.get();
            System.out.println("Nume: " + adult.getNume() + ", Varsta: " + adult.getVarsta());
        }

        System.out.println("\nAfisare pensionari:");
        for (Pensionar p : pensionari) {
            SetterGetter<Pensionar> sg = new SetterGetter<>();
            sg.set(p);
            Pensionar pensionar = sg.get();
            System.out.println("Nume: " + pensionar.getNume() + ", Varsta: " + pensionar.getVarsta());
        }

        scanner.close();
    }
}