//Завдання 2
//Використовуючи IntelliJ IDEA, створіть проект. Потрібно:
//Створити клас, який представляє навчальний клас ClassRoom. Створіть клас учень Pupil. У тілі класу створіть методи
//void study(), void read(), void write(), void relax(). Створіть 3 похідні класу ExcelentPupil, GoodPupil, BadPupil
//від класу базового класу Pupil і перевизначте кожен із методів, залежно від успішності учня. Конструктор класу
//ClassRoom приймає аргументи типу Pupil, клас має складатися із 4 учнів. Передбачте можливість, що користувач може
//передати 2 або 3 аргументи. Виведіть інформацію про те, як усі учні екземпляра класу ClassRoom вміють навчатися,
//читати, писати, відпочивати.
public class Main {
    public static void main(String[] args) {
        ClassRoom classRoom4 = new ClassRoom(
                new ExcellentPupil(),
                new GoodPupil(),
                new BadPupil(),
                new ExcellentPupil()
        );

        ClassRoom classRoom3 = new ClassRoom(
                new ExcellentPupil(),
                new GoodPupil(),
                new BadPupil()
        );

        ClassRoom classRoom2 = new ClassRoom(
                new GoodPupil(),
                new BadPupil()
        );

        ClassRoom classRoom1 = new ClassRoom(
                new GoodPupil()
        );

//        classRoom4.showPupils();
//        classRoom3.showPupils();
//        classRoom2.showPupils();
        classRoom1.showPupils();
    }
}
