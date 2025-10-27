package generalization;

public class MainAppBox {
    public static void main(String[] args) {
        Box<Apple> appleBox = new Box<>();
        Box<Orange> orangeBox = new Box<>();

        appleBox.addFruit(new Apple());
        appleBox.addFruit(new Apple());
        appleBox.addFruit(new Apple());
        orangeBox.addFruit(new Orange());
        orangeBox.addFruit(new Orange());

        System.out.println("Вес коробки с яблоками: " + appleBox.getWeight());
        System.out.println("Вес коробки с апельсинами: " + orangeBox.getWeight());

        System.out.println("Коробки равны по весу? " + appleBox.compare(orangeBox));

        Box<Apple> appleBox2 = new Box<>();
        appleBox.addFruit(new Apple());
        System.out.println("Cоздаем новую коробку с яблоками, Вес коробки: " + appleBox2.getWeight());
        System.out.println("До пересыпания: первая = " + appleBox.getCount() + ", вторая = " + appleBox2.getCount());

        appleBox.transferTo(appleBox2);
        System.out.println("После пересыпания: первая = " + appleBox.getCount() + ", вторая = " + appleBox2.getCount());

    }
}
