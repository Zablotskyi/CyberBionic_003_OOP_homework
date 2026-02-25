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
