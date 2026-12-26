public class SamAverageMark {
    public static void main(String[] args) {
        String name = "Sam";
        int mathsMark = 94;
        int physicsMark = 95;
        int chemistryMark = 96;
        int numberOfSubjects = 3;
        int totalMarks = mathsMark + physicsMark + chemistryMark;
        double averageMark = (double) totalMarks / numberOfSubjects;

        System.out.println(name + "'s average mark in PCM is " + averageMark);
    }
}
