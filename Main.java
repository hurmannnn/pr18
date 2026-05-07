public class Main {

    public static void main(String[] args) {

        ArrayList list = new ArrayList();

        list.add("Вероніка");
        list.add("Ніка");
        list.add("Марія");

        list.add(1, "Віка");

        System.out.println("Список: " + list);

        System.out.println("Кількість елементів: " + list.getSize());

        System.out.println("Розмір буфера: " + list.getCapacity());

        System.out.println("Елемент [2]: " + list.get(2));

        list.remove(3);

        System.out.println("Після видалення: " + list);

    }
}