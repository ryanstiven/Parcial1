import java.util.Arrays;

class Student {
    int age;
    int semester;
    int socioEconomicStratum;
    int coursesCompleted;
    int coursesPending;
    String program;
    int programId;

    Student(int age, int semester, int socioEconomicStratum, int coursesCompleted,
            int coursesPending, String program, int programId) {
        this.age = age;
        this.semester = semester;
        this.socioEconomicStratum = socioEconomicStratum;
        this.coursesCompleted = coursesCompleted;
        this.coursesPending = coursesPending;
        this.program = program;
        this.programId = programId;
    }

    void printStudent() {
        System.out.println("ID: " + programId + " | " + program + " | Age: " + age +
                " | Semester: " + semester + " | Stratum: " + socioEconomicStratum +
                " | Completed: " + coursesCompleted + " | Pending: " + coursesPending);
    }
}

class Sorts {
    // Bubble Sort by age
    static void bubbleSort(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].age > arr[j + 1].age) {
                    Student temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Selection Sort by semester
    static void selectionSort(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int max = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].semester > arr[max].semester) {
                    max = j;
                }
            }
            Student temp = arr[i];
            arr[i] = arr[max];
            arr[max] = temp;
        }
    }
}

class Searches {
    // Linear Search by programId
    static Student linearSearch(Student[] arr, int id) {
        for (Student s : arr) {
            if (s.programId == id) return s;
        }
        return null;
    }

    // Binary Search by age
    static Student binarySearch(Student[] arr, int age) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid].age == age) return arr[mid];
            if (arr[mid].age < age) left = mid + 1;
            else right = mid - 1;
        }
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student(20, 3, 2, 12, 8, "Systems Eng", 101),
            new Student(22, 5, 3, 20, 4, "Industrial Eng", 102),
            new Student(19, 2, 1, 8, 12, "Law", 103),
            new Student(25, 8, 4, 30, 2, "Medicine", 104),
            new Student(21, 4, 2, 15, 7, "Architecture", 105),
            new Student(23, 6, 5, 25, 3, "Economics", 106),
            new Student(18, 1, 1, 5, 15, "Philosophy", 107),
            new Student(27, 9, 6, 40, 1, "Civil Eng", 108),
            new Student(24, 7, 4, 28, 2, "Psychology", 109),
            new Student(30, 10, 5, 50, 0, "Business", 110)
        };

        System.out.println("Original list:");
        for (Student s : students) s.printStudent();

        // Bubble Sort by age
        Student[] byAge = Arrays.copyOf(students, students.length);
        Sorts.bubbleSort(byAge);
        System.out.println("\nSorted by age (Bubble):");
        for (Student s : byAge) s.printStudent();

        // Selection Sort by semester
        Student[] bySemester = Arrays.copyOf(students, students.length);
        Sorts.selectionSort(bySemester);
        System.out.println("\nSorted by semester (Selection):");
        for (Student s : bySemester) s.printStudent();

        // Linear Search
        int idSearch = 105;
        System.out.println("\nSearching programId " + idSearch + " (Linear):");
        Student foundId = Searches.linearSearch(students, idSearch);
        if (foundId != null) foundId.printStudent();
        else System.out.println("Not found");

        // Binary Search (needs array sorted by age)
        int ageSearch = 21;
        System.out.println("\nSearching age " + ageSearch + " (Binary):");
        Student foundAge = Searches.binarySearch(byAge, ageSearch);
        if (foundAge != null) foundAge.printStudent();
        else System.out.println("Not found");
    }
}
