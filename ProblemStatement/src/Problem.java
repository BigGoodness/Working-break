public class Problem {

    private String name;
    private ProblemType type;
    private boolean solved = false;

    public Problem(String name, ProblemType type){
        this.name = name;
        this.type = type;
    }

    public void Solved() {

        solved = true;
    }

    public boolean isSolved() {
        return solved;
    }

    public String getName(){

        return name;
    }

    public ProblemType getType(){

        return type;
    }
}
