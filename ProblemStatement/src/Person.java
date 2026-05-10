import java.util.ArrayList;

public class Person {

    private ArrayList<Problem> problems = new ArrayList<>();

    public void addProblem(Problem problem){

        problems.add(problem);
    }

    public void solveProblem(String problemName){
        for (Problem problem : problems){

            if(problem.getName().equalsIgnoreCase(problemName)){
                problem.Solved();
            }
        }
    }

    public void tellProblems(){
        for(Problem problem : problems){

            if (!problem.isSolved()) {
                System.out.println(problem.getName());
            }
        }
    }
}