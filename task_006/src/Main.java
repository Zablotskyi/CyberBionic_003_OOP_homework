//Завдання 6
//Використовуючи IntelliJ IDEA, створіть проект. Потрібно: Створити клас Printer. У тілі класу створіть метод void
//print(String value), який виводить на екран значення аргументу. Реалізуйте можливість того, щоб у разі успадкування
//від даного класу інших класів, та виклику відповідного методу їх екземпляра, рядки, передані як аргументи методів,
//виводилися різними кольорами. Обязательно используйте приведення типів.
public class Main {
    public static void main(String[] args) {
        Printer printerSimple = new Printer();
        Printer printerRed = new RedPrinter();
        Printer printerGreen = new GreenPrinter();
        Printer printerBlue = new BluePrinter();

        ((Printer)printerSimple).print("Звичайний текст");
        ((RedPrinter)printerRed).print("Червоний текст");
        ((GreenPrinter)printerGreen).print("Зелений текст");
        ((BluePrinter)printerBlue).print("Блакитний текст");
    }
}
