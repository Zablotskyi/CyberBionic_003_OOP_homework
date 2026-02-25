public class ClassRoom {
    private final Pupil[] pupils = new Pupil[4];

    public ClassRoom(Pupil... inputPupils) {
        // чесно кажу, рішення з плаваючою кількікістю людей нагуглив
        int count = Math.min(inputPupils.length, 4);
        for (int i = 0; i < count; i++) {
            pupils[i] = inputPupils[i];
        }

        for (int i = count; i < 4; i++) {
            pupils[i] = new Pupil();
        }
    }

    public void showPupils() {
        for (Pupil pupil : pupils) {
            System.out.println(pupil.getClass().getSimpleName());
            pupil.write();
            pupil.study();
            pupil.read();
            pupil.relax();
            System.out.println(" * * * ");
        }
    }
}
