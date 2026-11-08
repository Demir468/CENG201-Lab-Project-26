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
}
