public class Main {

    // Студент с самым высоким GPA
    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    // Сколько студентов с GPA >= 3.5
    static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    // Сумма кредитов всех студентов
    static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total = total + arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        // 1. Создаём студентов (замените NAME_1 ... NAME_5 на имена)
        Student s1 = new Student("Adil", "S001", "Computer Science");
        Student s2 = new Student("Aslan", "S002", "Software Engineering");
        Student s3 = new Student("Bekhan", "S003", "Data Science");
        Student s4 = new Student("Alfarabi", "S004", "Computer Science");
        Student s5 = new Student("Kirill", "S005", "Cybersecurity");

        // 2. Меняем GPA и кредиты
        s1.updateGPA(3.8);
        s1.addCredits(30);
        s2.updateGPA(3.2);
        s2.addCredits(24);
        s3.updateGPA(3.6);
        s3.addCredits(27);
        s4.updateGPA(3.9);
        s4.addCredits(33);
        s5.updateGPA(2.9);
        s5.addCredits(21);

        // 3. Печатаем студентов
        System.out.println("=== Students ===");
        Student[] all = {s1, s2, s3, s4, s5};
        for (int i = 0; i < all.length; i++) {
            System.out.println(all[i]);
        }

        // 4. Создаём курс и добавляем студентов
        Course course = new Course("Object-Oriented Programming", "Dr. Ivanov", 5);
        for (int i = 0; i < all.length; i++) {
            course.addStudent(all[i], i);
        }

        // 5. Информация о курсе
        System.out.println();
        System.out.println("=== Course ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());

        // 6. Обработка массива
        System.out.println();
        System.out.println("=== Array Processing ===");
        System.out.println("Top student (highest GPA): " + getTopStudent(all));
        System.out.println("Number of honors students: " + countHonors(all));
        System.out.println("Total credits: " + totalCredits(all));

        // 7. Проверка ошибок
        System.out.println();
        System.out.println("=== Error Handling ===");
        course.addStudent(s1, 10);
        s1.updateGPA(5.0);
        s1.addCredits(-5);
    }
}