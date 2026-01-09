import java.util.Scanner;

public class SchoolGamebook {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ráno přicházíš do školy.");
        System.out.println("Sedíš ve třídě na svém místě.");
        System.out.println("Učitel zatím nepřišel, ve třídě je klid.");
        System.out.println();
        System.out.println("Rozhoduješ se, jak tento čas využiješ.");

        System.out.println();
        System.out.println("1 - Vezmu do ruky telefon");
        System.out.println("2 - Podívám se do poznámek");
        System.out.println("3 - Začnu si plánovat den");

        int choice = sc.nextInt();
        System.out.println();

        switch (choice) {
            case 1:
                phonePath(sc);
                break;
            case 2:
                notesPath(sc);
                break;
            case 3:
                planPath(sc);
                break;
            default:
                System.out.println("Neudělal jsi žádnou konkrétní volbu.");
                System.out.println("Čas ve třídě plyne dál.");
        }

        System.out.println();
        System.out.println("Příběh pro tuto část dne končí.");
        sc.close();
    }

    static void phonePath(Scanner sc) {
        System.out.println("Bereš do ruky telefon.");
        System.out.println("Na obrazovce se objevují nové zprávy a upozornění.");
        System.out.println("Čas před začátkem hodiny se postupně zkracuje.");

        System.out.println();
        System.out.println("1 - Telefon odložím");
        System.out.println("2 - Pokračuji v používání telefonu");

        int choice = sc.nextInt();
        System.out.println();

        if (choice == 1) {
            System.out.println("Telefon ukládáš zpět.");
            System.out.println("Sedíš v lavici a čekáš na začátek hodiny.");
            System.out.println("Pozornost se vrací do třídy.");
        } else {
            System.out.println("Zůstáváš u telefonu.");
            System.out.println("Učitel přichází do třídy.");
            System.out.println("Hodina začíná a ty přesouváš pozornost k výuce.");
        }
    }

    static void notesPath(Scanner sc) {
        System.out.println("Otevíráš sešit s poznámkami.");
        System.out.println("Procházíš zápisy z minulé hodiny.");
        System.out.println("Snažíš se vybavit si souvislosti.");

        System.out.println();
        System.out.println("Učitel přichází a klade otázku.");

        System.out.println();
        System.out.println("1 - Pokusím se odpovědět");
        System.out.println("2 - Zůstanu potichu");

        int choice = sc.nextInt();
        System.out.println();

        if (choice == 1) {
            System.out.println("Zvedáš ruku a odpovídáš.");
            System.out.println("Odpověď zazní před celou třídou.");
            System.out.println("Hodina pokračuje dál.");
        } else {
            System.out.println("Zůstáváš sedět a posloucháš.");
            System.out.println("Otázku zodpoví někdo jiný.");
            System.out.println("Výklad pokračuje.");
        }
    }

    static void planPath(Scanner sc) {
        System.out.println("Sedíš v lavici a přemýšlíš o zbytku dne.");
        System.out.println("Po škole tě čekají různé povinnosti a aktivity.");
        System.out.println("Zvažuješ, kdy se budeš věnovat domácímu úkolu.");

        System.out.println();
        System.out.println("1 - Udělám úkol hned po škole");
        System.out.println("2 - Nechám úkol na pozdější dobu");

        int choice = sc.nextInt();
        System.out.println();

        if (choice == 1) {
            System.out.println("Po vyučování se věnuješ školnímu úkolu.");
            System.out.println("Postupně procházíš zadání a zapisuješ řešení.");
            System.out.println("Úkol je dokončen ještě během odpoledne.");
            System.out.println("Večerní čas zůstává bez školních povinností.");
        } else {
            System.out.println("Po vyučování se věnuješ jiným činnostem.");
            System.out.println("Domácí úkol zůstává nevyřešený.");
            System.out.println("K úkolu se vracíš později během dne.");
            System.out.println("Večerní čas je částečně využit na školní práci.");
        }
    }
}
