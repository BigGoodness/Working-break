import java.util.ArrayList;



public class Stack {

    private ArrayList<Integer> lists;
    public Stack() {
        lists = new ArrayList<>();
    }

    public void push(int list) {
        lists.add(list);
    }

    public int pop(){
        if(isEmpty()){
            return -1;
        }

        int topList = lists.get(lists.size() -1);
        lists.remove(lists.size() -1);

        return topList;
    }

    public int peek(){
        if(isEmpty()){
            return -1;
        }

        return lists.get(lists.size() -1);
    }

    public boolean isEmpty(){
        return lists.isEmpty();
    }

    public int size(){
        return lists.size();
    }
}
