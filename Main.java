public class Main {
    public static void main(String[] args) {
        System.out.println("=== TASK 1: STUDENT LINKED LIST TEST ===");
        StudentList fatuiList = new StudentList();

        fatuiList.addStudent(new Student(101, "Il Capitano", "Combat & Vanguard Division", 3.98, 140));
        fatuiList.addStudent(new Student(102, "Il Dottore", "Bio-Alchemy & Heresy", 3.92, 135));
        fatuiList.addStudent(new Student(103, "Columbina", "Damselette Choir Studies", 3.85, 110));
        fatuiList.addStudent(new Student(104, "Arlecchino", "House of the Hearth Intel", 3.88, 125));
        fatuiList.addStudent(new Student(106, "Scaramouche", "Inazuma Puppetry & Mech", 3.45, 95));

        System.out.println("\nInitial List:");
        fatuiList.printList();

        System.out.println("\nRemoving student with ID 106...");
        fatuiList.removeStudent(106);

        System.out.println("\nSearching for student with ID 104...");
        Student found = fatuiList.findStudent(104);
        if (found != null) {
            System.out.println("Found -> " + found);
        }

        System.out.println("\nFinal Student List after operations:");
        fatuiList.printList();

        // ---------------------------------------------------------
        System.out.println("\n=== TASK 2: COURSE REGISTRATION QUEUE TEST ===");
        RegistrationQueue regQueue = new RegistrationQueue();
        long baseTime = 1730000000L;

        regQueue.enqueue(new RegistrationRequest(101, "FATUI-101: Delusion Mastery", baseTime + 10));
        regQueue.enqueue(new RegistrationRequest(102, "ABYSS-202: Irminsul Data Mining", baseTime + 25));
        regQueue.enqueue(new RegistrationRequest(103, "SNEZ-305: Cryo Archon Diplomacy", baseTime + 40));
        regQueue.enqueue(new RegistrationRequest(104, "HEARTH-104: Covert Espionage", baseTime + 55));
        regQueue.enqueue(new RegistrationRequest(105, "MECH-210: Ruin Guard Engineering", baseTime + 70));
        regQueue.enqueue(new RegistrationRequest(108, "DIPLO-301: Gnosis Negotiation", baseTime + 85));
        regQueue.enqueue(new RegistrationRequest(109, "ECON-401: Northland Bank Finance", baseTime + 100));
        regQueue.enqueue(new RegistrationRequest(111, "COMBAT-109: Foul Legacy Tactics", baseTime + 115));

        System.out.println("\nProcessing 3 requests from the queue...");
        regQueue.dequeue();
        regQueue.dequeue();
        regQueue.dequeue();

        System.out.println("\nRemaining Queue after processing 3 requests:");
        regQueue.printQueue();

        // ---------------------------------------------------------
        System.out.println("\n=== TASK 3: COURSE DROP STACK TEST ===");
        DropStack dropStack = new DropStack();

        // Adding 5 course-drop records
        dropStack.push(new DropRecord(106, "SNEZ-305: Cryo Archon Diplomacy", baseTime + 200));
        dropStack.push(new DropRecord(108, "COMBAT-109: Foul Legacy Tactics", baseTime + 250));
        dropStack.push(new DropRecord(111, "ECON-401: Northland Bank Finance", baseTime + 310));
        dropStack.push(new DropRecord(102, "HEARTH-104: Covert Espionage", baseTime + 380));
        dropStack.push(new DropRecord(104, "MECH-210: Ruin Guard Engineering", baseTime + 420));

        System.out.println("\nTop record before popping (peek): " + dropStack.peek());

        // Processing (popping) 2 records
        System.out.println("\nPopping 2 drop records...");
        dropStack.pop();
        dropStack.pop();

        System.out.println("\nRemaining DropStack after popping 2 records:");
        dropStack.printStack();

        // ---------------------------------------------------------
        System.out.println("\n=== TASK 4: INTEGRATED UNIVERSITY REGISTRATION SYSTEM ===");
        UniversitySystem academy = new UniversitySystem();

        // adding 10 Fatui Harbinger students to the integrated system
        academy.addStudent(new Student(101, "Il Capitano", "Combat & Vanguard Division", 3.98, 140));
        academy.addStudent(new Student(102, "Il Dottore", "Bio-Alchemy & Heresy", 3.92, 135));
        academy.addStudent(new Student(103, "Columbina", "Damselette Choir Studies", 3.85, 110));
        academy.addStudent(new Student(104, "Arlecchino", "House of the Hearth Intel", 3.88, 125));
        academy.addStudent(new Student(105, "Pulcinella", "Snezhnaya Civic Strategy", 3.74, 130));
        academy.addStudent(new Student(106, "Scaramouche", "Inazuma Puppetry & Mech", 3.45, 95));
        academy.addStudent(new Student(107, "Sandrone", "Ruin Automaton Engineering", 3.81, 118));
        academy.addStudent(new Student(108, "La Signora", "Crimson Flame Diplomacy", 3.69, 122));
        academy.addStudent(new Student(109, "Pantalone", "Northland Bank Economics", 3.95, 138));
        academy.addStudent(new Student(111, "Tartaglia", "Abyssal Combat Tactics", 3.52, 102));

        // adding 5 course registration requests
        System.out.println("\nAdding 5 course registration requests...");
        long sysTime = 1733300000L;
        academy.addRegistrationRequest(new RegistrationRequest(101, "FATUI-101: Delusion Mastery", sysTime + 15));
        academy.addRegistrationRequest(new RegistrationRequest(104, "HEARTH-104: Covert Espionage", sysTime + 30));
        academy.addRegistrationRequest(new RegistrationRequest(107, "MECH-210: Ruin Guard Engineering", sysTime + 45));
        academy.addRegistrationRequest(new RegistrationRequest(109, "ECON-401: Northland Bank Finance", sysTime + 60));
        academy.addRegistrationRequest(new RegistrationRequest(111, "COMBAT-109: Foul Legacy Tactics", sysTime + 75));

        // adding 2 course drop records
        System.out.println("\nAdding 2 course drop records...");
        academy.addDropRecord(new DropRecord(106, "SNEZ-305: Cryo Archon Diplomacy", sysTime + 120));
        academy.addDropRecord(new DropRecord(108, "ABYSS-202: Irminsul Data Mining", sysTime + 150));

        // processing 4 registration requests in FIFO order
        System.out.println("\nProcessing 4 registration requests...");
        for (int i = 0; i < 4; i++) {
            academy.processRegistrationRequest();
        }

        // display final integrated system state
        academy.printSystemState();

        // display students sorted by gpa (custom merge sort)
        System.out.println();
        academy.printStudentsSortedByGpa();
    }
}
