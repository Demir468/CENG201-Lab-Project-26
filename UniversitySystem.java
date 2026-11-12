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
        studentList.addStudent(student);
    }

    // puts a new course registration request into the waiting queue
    public void addRegistrationRequest(RegistrationRequest request) {
        registrationQueue.enqueue(request);
    }

    // pushes a dropped course record onto the drop stack
    public void addDropRecord(DropRecord record) {
        dropStack.push(record);
    }

    // quick lookup wrapper
    public Student findStudent(int studentId) {
        return studentList.findStudent(studentId);
    }

    // dequeues the next request and checks if the student exists in the system
    public RegistrationRequest processRegistrationRequest() {
        RegistrationRequest req = registrationQueue.dequeue();
        if (req == null) {
            return null;
        }

        Student student = studentList.findStudent(req.studentId);
        if (student != null) {
            System.out.println("Approved registration -> " + student.name + " (ID: " + student.studentId
                    + ") enrolled in " + req.courseCode);
        } else {
            System.out.println("Rejected registration -> Student ID " + req.studentId
                    + " not found in Snezhnaya Academy records.");
        }
        return req;
    }

    // prints current state of all three data structures
    public void printSystemState() {
        System.out.println("\n================ SYSTEM STATE ================");
        studentList.printList();
        registrationQueue.printQueue();
        dropStack.printStack();
        System.out.println("==============================================");
    }
}
