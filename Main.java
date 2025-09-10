import java.util.Arrays;

class Student {
    int age;
    int semester;
    int socioEconomicStratum;
    int coursesCompleted;
    int coursesPending;
    String program;
    int programId;

    public Student(int age, int semester, int socioEconomicStratum, int coursesCompleted,
                   int coursesPending, String program, int programId) {
        this.age = age;
        this.semester = semester;
        this.socioEconomicStratum = socioEconomicStratum;
        this.coursesCompleted = coursesCompleted;
        this.coursesPending = coursesPending;
        this.program = program;
        this.programId = programId;
    }

    public void printInfo() {
        System.out.println("ID: " + programId + " | Program: " + program + " | Age: " + age +
                " | Semester: " + semester + " | Stratum: " + socioEconomicStratum +
                " | Completed: " + coursesCompleted + " | Pending: " + coursesPending);
    }
}

class SortAlgorithms {
    // Bubble Sort by age ascending
    public static void bubbleSortByAge(Student[] arr) {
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

    // Selection Sort by semester descending
    public static void selectionSortBySemester(Student[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].semester > arr[maxIndex].semester) {
                    maxIndex = j;
                }
            }
            Student temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }
}

class SearchAlgorithms {
    // Linear Search by programId
    public static Student linearSearchByProgramId(Student[] arr, int programId) {
        for (Student s : arr) {
            if (s.programId == programId) return s;
        }
        return null;
    }

    // Binary Search by age (array must be sorted by age)
    public static Student binarySearchByAge(Student[] arr, int age) {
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
            new Student(20, 3, 2, 12, 8, "Systems Engineering", 101),
            new Student(22, 5, 3, 20, 4, "Industrial Engineering", 102),
            new Student(19, 2, 1, 8, 12, "Law", 103),
            new Student(25, 8, 4, 30, 2, "Medicine", 104),
            new Student(21, 4, 2, 15, 7, "Architecture", 105),
            new Student(23, 6, 5, 25, 3, "Economics", 106),
            new Student(18, 1, 1, 5, 15, "Philosophy", 107),
            new Student(27, 9, 6, 40, 1, "Civil Engineering", 108),
            new Student(24, 7, 4, 28, 2, "Psychology", 109),
            new Student(30, 10, 5, 50, 0, "Business Administration", 110)
        };

        System.out.println("Original list:");
        for (Student s : students) s.printInfo();

        // Bubble Sort by age
        Student[] studentsByAge = Arrays.copyOf(students, students.length);
        SortAlgorithms.bubbleSortByAge(studentsByAge);
        System.out.println("\nAfter Bubble Sort (by age ascending):");
        for (Student s : studentsByAge) s.printInfo();

        // Selection Sort by semester
        Student[] studentsBySemester = Arrays.copyOf(students, students.length);
        SortAlgorithms.selectionSortBySemester(studentsBySemester);
        System.out.println("\nAfter Selection Sort (by semester descending):");
        for (Student s : studentsBySemester) s.printInfo();

        // Linear Search by programId
        int searchId = 105;
        System.out.println("\nLinear Search for programId " + searchId + ":");
        Student foundById = SearchAlgorithms.linearSearchByProgramId(students, searchId);
        if (foundById != null) foundById.printInfo();
        else System.out.println("Not found");

        // Binary Search by age
        int searchAge = 21;
        System.out.println("\nBinary Search for age " + searchAge + ":");
        Student foundByAge = SearchAlgorithms.binarySearchByAge(studentsByAge, searchAge);
        if (foundByAge != null) foundByAge.printInfo();
        else System.out.println("Not found");
    }
}
