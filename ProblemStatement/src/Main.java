public class Main{

    public static void main(String[] args) {

        Person person = new Person();

        Problem problem1 =
                new Problem("School fees", ProblemType.FINANCIAL);

        Problem problem2 =
                new Problem("Demonic attacks", ProblemType.SPIRITUAL);

        person.addProblem(problem1);
        person.addProblem(problem2);

        System.out.println("Unsolved Problems: ");
        person.tellProblems();

        person.solveProblem("Demonic attacks");

        System.out.println();

        System.out.println("Remaining Unsolved Problems: ");
        person.tellProblems();

    }
}