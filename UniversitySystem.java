// CENG 201 Lab Project - Task 4
// Integrated University Registration System combining List, Queue and Stack

public class UniversitySystem {
    private StudentList studentList;
    private RegistrationQueue registrationQueue;
    private DropStack dropStack;

    public UniversitySystem() {
        this.studentList = new StudentList();
        this.registrationQueue = new RegistrationQueue();
        this.dropStack = new DropStack();
    }

    // registers a new student into the academy list
    public void addStudent(Student student) {
        if (student == null) {
            System.out.println("Cannot add null student.");
            return;
        }
        studentList.addStudent(student);
    }

    public boolean removeStudent(int studentId) {
        return studentList.removeStudent(studentId);
    }

    // puts a new course registration request into the waiting queue
    public void addRegistrationRequest(RegistrationRequest request) {
        if (request == null) {
            System.out.println("Cannot enqueue null request.");
            return;
        }
        registrationQueue.enqueue(request);
    }

    // pushes a dropped course record onto the drop stack
    public void addDropRecord(DropRecord record) {
        if (record == null) {
            System.out.println("Cannot push null drop record.");
            return;
        }
        dropStack.push(record);
    }

    // quick lookup wrapper
    public Student findStudent(int studentId) {
        return studentList.findStudent(studentId);
    }

    public int getStudentCount() {
        return studentList.getSize();
    }

    public int getPendingRequestCount() {
        return registrationQueue.size();
    }

    public int getDropRecordCount() {
        return dropStack.size();
    }

    // array getters for gui tables (built from custom nodes, no java.util)
    public Student[] getAllStudents() {
        return studentList.toArray();
    }

    public RegistrationRequest[] getPendingRequests() {
        return registrationQueue.toArray();
    }

    public DropRecord[] getDropRecords() {
        return dropStack.toArray();
    }

    // dequeues the next request and checks if the student exists in the system
    public RegistrationRequest processRegistrationRequest() {
        RegistrationRequest req = registrationQueue.dequeue();
        if (req == null) {
            System.out.println("No pending registration requests to process.");
            return null;
        }

        Student student = studentList.findStudent(req.studentId);
        if (student != null) {
            System.out.println("  -> APPROVED: " + student.name + " (ID: " + student.studentId
                    + ") enrolled in " + req.courseCode);
        } else {
            System.out.println("  -> REJECTED: Student ID " + req.studentId
                    + " not found in Snezhnaya Academy records.");
        }
        return req;
    }

    // prints current state of all three data structures
    public void printSystemState() {
        System.out.println("\n========= SNEZHNAYA ACADEMY SYSTEM STATE =========");
        studentList.printList();
        System.out.println();
        registrationQueue.printQueue();
        System.out.println();
        dropStack.printStack();
        System.out.println("==================================================");
    }

    // returns students sorted by gpa from highest to lowest
    public Student[] getSortedStudentsByGpa() {
        return studentList.getSortedByGpa();
    }

    // prints students ranked by gpa using our custom merge sort
    public void printStudentsSortedByGpa() {
        Student[] sorted = studentList.getSortedByGpa();
        if (sorted.length == 0) {
            System.out.println("No students to sort.");
            return;
        }
        System.out.println("--- Students Sorted by GPA (Highest to Lowest) ---");
        for (int i = 0; i < sorted.length; i++) {
            System.out.println((i + 1) + ". " + sorted[i]);
        }
        System.out.println("--------------------------------------------------");
    }
}
