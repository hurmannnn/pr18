public class ArrayList {

    private String[] elementData; // масив для зберігання елементів
    private int size = 0; // кількість елементів

    public ArrayList() {
        elementData = new String[10];//масив на 10 елементів
    }

    public void add(String element) {//додавання

        if (element == null) {//обробка помилки якщо немає елементу
            throw new IllegalArgumentException("Тут має бути елемент");
        }
        ensureCapacity();//перевірка чи вистачає місця у масиві, якщо ні - збільшення

        elementData[size] = element;//додавання елементу на вільне місце
        size++;//збільшення елементів
    }

    public void add(int index, String element) {//додавання за індексом

        if (element == null) {
            throw new IllegalArgumentException("Тут має бути елемент");//обробка помилки якщо немає елементу
        }

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Індекс невірний");//якщо індекс меньший за 0 і більший за розмір - помилка
        }

        ensureCapacity();

        for (int i = size; i > index; i--) {//зсунення елементів вправо
            elementData[i] = elementData[i - 1];
        }

        elementData[index] = element;
        size++;//вставка нового елементу
    }

    public void remove(int index) {//видалення за індексом

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс невірний");//обробка помилки якщо немає елементу
        }

        for (int i = index; i < size - 1; i++) {
            elementData[i] = elementData[i + 1];//зсунення елементу вліво
        }

        elementData[size - 1] = null;
        size--;//видалення остннього елементу
    }

    public String get(int index) {//отримання елементу

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс невірний");
        }

        return elementData[index];//отримання
    }

    public int getSize() {//отримання кількості
        return size;
    }

    public int getCapacity() {//отримання буферу
        return elementData.length;
    }

    private void ensureCapacity() {//більшення буферу

        if (size == elementData.length) {//перевірка на заповненість

            int newCapacity = elementData.length * 2;//новий розмір стає у 2 рази більшим

            String[] newArray = new String[newCapacity];//створення нового більшого масиву

            for (int i = 0; i < elementData.length; i++) {
                newArray[i] = elementData[i];//цикл який проходить через усі еоементи щоб перенести їх у новий масив
            }

            elementData = newArray;//новий масив заміна
        }
    }

    public String toString() {

        if (size == 0) {
            return "[]";
        }

        String result = "[";

        for (int i = 0; i < size; i++) {

            result += elementData[i];

            if (i != size - 1) {
                result += ", ";
            }
        }

        result += "]";

        return result;
    }
}