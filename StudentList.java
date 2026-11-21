// Custom Singly Linked List to keep track of registered students
// Using custom Node class since java.util.LinkedList is not allowed

public class StudentList {

    // inner node class for singly linked list
    private class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public StudentList() {
        this.head = null;
        this.size = 0;
    }

    // adds a new student to the end of the linked list
    public void addStudent(Student s) {
        if (s == null) {
            return;
        }
        // avoid adding duplicate student IDs
        if (findStudent(s.studentId) != null) {
            System.out.println("Student ID " + s.studentId + " is already in the list.");
            return;
        }
        Node newNode = new Node(s);
        if (head == null) {
            head = newNode;
            size++;
            System.out.println("Added to list: " + s.name);
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        size++;
        System.out.println("Added to list: " + s.name);
    }

    // removes a student matching the given studentId
    public boolean removeStudent(int id) {
        if (head == null) {
            System.out.println("List is empty, cannot remove ID: " + id);
            return false;
        }

        // check if the student to remove is at the head
        if (head.data.studentId == id) {
            System.out.println("Removed student: " + head.data.name + " (ID: " + id + ")");
            head = head.next;
            size--;
            return true;
        }

        Node current = head;
        while (current.next != null && current.next.data.studentId != id) {
            current = current.next;
        }

        if (current.next == null) {
            System.out.println("Student with ID " + id + " not found.");
            return false;
        }

        System.out.println("Removed student: " + current.next.data.name + " (ID: " + id + ")");
        current.next = current.next.next;
        size--;
        return true;
    }

    // returns number of students in the list
    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    // helper to copy list into a plain array (used for sorting later)
    public Student[] toArray() {
        Student[] result = new Student[size];
        Node current = head;
        int idx = 0;
        while (current != null) {
            result[idx] = current.data;
            idx++;
            current = current.next;
        }
        return result;
    }

    // returns a new array of students sorted by gpa (highest first) using merge sort
    public Student[] getSortedByGpa() {
        Student[] arr = toArray();
        if (arr.length <= 1) {
            return arr;
        }
        mergeSort(arr, 0, arr.length - 1);
        return arr;
    }

    // recursive merge sort without using Arrays.sort or Collections.sort
    private void mergeSort(Student[] arr, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    // merges two sorted halves in descending gpa order
    private void merge(Student[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Student[] leftArr = new Student[n1];
        Student[] rightArr = new Student[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            // higher gpa comes first; if tied, lower id comes first
            if (leftArr[i].gpa > rightArr[j].gpa
                    || (leftArr[i].gpa == rightArr[j].gpa && leftArr[i].studentId < rightArr[j].studentId)) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    // searches for a student by ID and returns the Student object
    public Student findStudent(int id) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == id) {
                return current.data;
            }
            current = current.next;
        }
        return null; // not found
    }

    // prints all students currently in the linked list
    public void printList() {
        if (head == null) {
            System.out.println("Student list is currently empty.");
            return;
        }
        System.out.println("--- Registered Students (Snezhnaya Academy) ---");
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("-----------------------------------------------");
    }
}
