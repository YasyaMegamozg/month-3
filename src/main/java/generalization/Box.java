package generalization;

import java.util.ArrayList;


public class Box <T extends Fruit>{
    private ArrayList<T> contents = new ArrayList<>();

    public  void addFruit (T fruit){
        contents.add(fruit);
    }

    public float getWeight(){
        if(contents.isEmpty()){
            return 0.0f;
        }
        return contents.get(0).getWeight()*contents.size();
    }

    public boolean compare(Box<?> otherBox) {
        return Math.abs(this.getWeight() - otherBox.getWeight()) < 0.0001f;
    }

    public void transferTo(Box<T> anotherBox) {
        if (anotherBox == this) return;
        anotherBox.contents.addAll(this.contents);
        this.contents.clear();
    }

    public int getCount() {
        return contents.size();
    }
}
