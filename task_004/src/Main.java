import java.util.Scanner;

//Завдання 4
//
//Використовуючи IntelliJ IDEA, створіть проект. Потрібно: Створити клас DocumentWorker. У тілі класу створіть три
//методи openDocument(), editDocument(), saveDocument(). У тілі кожного з методів додайте виведення на екран
//відповідних рядків: "Документ відкритий", "Правка документа доступна у версії Про", "Збереження документа доступне у
//версії Про". Створіть похідний клас ProDocumentWorker. Перевизначте відповідні методи, при перевизначенні методів
//виводьте наступні рядки: "Документ відредаговано", "Документ збережено у старому форматі, збереження в інших форматах
//доступне у версії Експерт". Створіть похідний клас ExpertDocumentWorker від базового класу ProDocumentWorker.
//Перевизначте відповідний метод. При викликі даного методу необхідно виводити на екран документ збережений в новому
//форматі. У тілі методу main() реалізуйте можливість прийому від користувача номер ключа доступу pro і exp. Якщо
//користувач не вводить ключ, він може користуватися тільки безкоштовною версією (створюється екземпляр базового класу),
//якщо користувач ввів номери ключа доступу pro і exp, то повинен створити екземпляр відповідної версії класу,
//наведений до базового – DocumentWorker.
public class Main {
    public static void main(String[] args) {
        final String PRO_KEY = "pro";
        final String EXPERT_KEY = "exp";
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть ключ доступу (pro / exp) або натисніть Enter: ");
        String key = scanner.nextLine();

        DocumentWorker documentWorker;

        if (key.equals(PRO_KEY)) {
            documentWorker = new ProDocumentWorker();
        } else if (key.equals(EXPERT_KEY)) {
            documentWorker = new ExpertDocumentWorker();
        } else {
            documentWorker = new DocumentWorker();
        }

        documentWorker.openDocument();
        documentWorker.editDocument();
        documentWorker.saveDocument();
    }
}
