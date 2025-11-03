#include <iostream>
#include <string>
using namespace std;

struct Student {
    int rollNo;
    string name;
    float marks;
};

class StudentRecord {
private:
    Student students[100];
    int count;

public:
    StudentRecord() {
        count = 0;
    }

    void addStudent() {
        if (count >= 100) {
            cout << "Record is full!\n";
            return;
        }
        cout << "Enter Roll Number: ";
        cin >> students[count].rollNo;
        cout << "Enter Name: ";
        cin.ignore();
        getline(cin, students[count].name);
        cout << "Enter Marks: ";
        cin >> students[count].marks;
        count++;
        cout << "Student added successfully!\n";
    }

    void displayStudents() {
        if (count == 0) {
            cout << "No student records available.\n";
            return;
        }
        cout << "\n--- Student Records ---\n";
        for (int i = 0; i < count; i++) {
            cout << "Roll No: " << students[i].rollNo
                 << " | Name: " << students[i].name
                 << " | Marks: " << students[i].marks << endl;
        }
    }

    void searchStudent() {
        int roll;
        cout << "Enter Roll Number to search: ";
        cin >> roll;
        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {
                cout << "Record Found:\n";
                cout << "Roll No: " << students[i].rollNo
                     << " | Name: " << students[i].name
                     << " | Marks: " << students[i].marks << endl;
                return;
            }
        }
        cout << "Student not found!\n";
    }

    void deleteStudent() {
        int roll;
        cout << "Enter Roll Number to delete: ";
        cin >> roll;
        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {
                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }
                count--;
                cout << "Record deleted successfully!\n";
                return;
            }
        }
        cout << "Student not found!\n";
    }

    void sortByMarks() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (students[i].marks < students[j].marks) {
                    swap(students[i], students[j]);
                }
            }
        }
        cout << "Students sorted by marks (High to Low).\n";
    }

    void updateStudent() {
        int roll;
        cout << "Enter Roll Number to update: ";
        cin >> roll;
        for (int i = 0; i < count; i++) {
            if (students[i].rollNo == roll) {
                cout << "Enter new Name: ";
                cin.ignore();
                getline(cin, students[i].name);
                cout << "Enter new Marks: ";
                cin >> students[i].marks;
                cout << "Record updated successfully!\n";
                return;
            }
        }
        cout << "Student not found!\n";
    }
};

int main() {
    StudentRecord sr;
    int choice;

    do {
        cout << "\n===== Student Record Management System =====\n";
        cout << "1. Add Student\n";
        cout << "2. Display All Students\n";
        cout << "3. Search Student by Roll No\n";
        cout << "4. Delete Student\n";
        cout << "5. Update Student Details\n";
        cout << "6. Sort Students by Marks\n";
        cout << "7. Exit\n";
        cout << "Enter your choice: ";
        cin >> choice;

        switch (choice) {
            case 1: sr.addStudent(); break;
            case 2: sr.displayStudents(); break;
            case 3: sr.searchStudent(); break;
            case 4: sr.deleteStudent(); break;
            case 5: sr.updateStudent(); break;
            case 6: sr.sortByMarks(); break;
            case 7: cout << "Exiting... Thank you!\n"; break;
            default: cout << "Invalid choice! Try again.\n";
        }
    } while (choice != 7);

    return 0;
}
