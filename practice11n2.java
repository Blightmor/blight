public class practice11n2 {
    public static void main(String[] args) {
        System.out.println("================ ЕМУЛЯТОР ВНУТРІШНЬОЇ БУДОВИ ARRAYLIST (ПІД КАПОТОМ) ================");

        var emulator = new CustomArrayCapacityEmulator<String>();
        // var raw = new ArrayList<>();   // НЕБЕЗПЕЧНО: тип втрачається і стає ArrayList<Object>

        System.out.printf("[ІНІЦІАЛІЗАЦІЯ]: Створено CustomArrayCapacityEmulator<String> | size = %d | capacity = %d%n",
                emulator.size(), emulator.getCapacity());

        System.out.println();
        System.out.println("--- Додавання 35 елементів у список ---");
        for (int i = 1; i <= 35; i++) {
            int oldCapacity = emulator.getCapacity();
            int copiedBefore = emulator.getTotalElementsCopied();
            emulator.add("Block-" + i);
            int newCapacity = emulator.getCapacity();
            if (newCapacity != oldCapacity) {
                System.out.printf("  ⚡ [GROW #%d] Переповнення при додаванні %d-го елемента! Ємність: %d -> %d (System.arraycopy скопіював %d ел.)%n",
                        emulator.getResizeCount(), i, oldCapacity, newCapacity,
                        emulator.getTotalElementsCopied() - copiedBefore);
            }
        }
        System.out.printf("Стан після додавання 35 елементів: size = %d | capacity = %d (Вільний резерв: %d комірок null)%n",
                emulator.size(), emulator.getCapacity(), emulator.getCapacity() - emulator.size());

        System.out.println();
        System.out.println("--- Тестування вставки add(0, 'HEADER') та видалення remove(5) ---");
        int sizeBeforeInsert = emulator.size();
        emulator.add(0, "HEADER");
        System.out.printf("  -> Вставлено 'HEADER' на індекс 0 (зсунуто праворуч %d елементів через System.arraycopy)%n",
                sizeBeforeInsert - 0);

        int sizeBeforeRemove = emulator.size();
        String removed = emulator.remove(5);
        System.out.printf("  -> Видалено елемент '%s' з індексу 5 (зсунуто ліворуч %d елементів, хвіст занулено для GC)%n",
                removed, sizeBeforeRemove - 5 - 1);
        System.out.printf("  Поточний стан: size = %d | capacity = %d | Перший: '%s' | Останній: '%s'%n",
                emulator.size(), emulator.getCapacity(),
                emulator.get(0), emulator.get(emulator.size() - 1));

        System.out.println();
        System.out.println("--- Оптимізація пам'яті trimToSize() ---");
        int capacityBeforeTrim = emulator.getCapacity();
        emulator.trimToSize();
        System.out.printf("  -> Викликано trimToSize(): буфер Object[%d] стиснуто рівно до Object[%d]!%n",
                capacityBeforeTrim, emulator.getCapacity());
        System.out.printf("  Фінальна телеметрія: size = %d | capacity = %d | Кількість розширень: %d%n",
                emulator.size(), emulator.getCapacity(), emulator.getResizeCount());

        System.out.println("=====================================================================================");
    }
}

class CustomArrayCapacityEmulator<E> {
    private static final int DEFAULT_CAPACITY = 10;
    private Object[] elementData;
    private int size = 0;
    private int resizeCount = 0;
    private int totalElementsCopied = 0;

    public CustomArrayCapacityEmulator() {
        elementData = new Object[DEFAULT_CAPACITY];
    }

    private void ensureCapacityInternal() {
        if (size == elementData.length) {
            int oldCapacity = elementData.length;
            int newCapacity = oldCapacity + (oldCapacity >> 1);
            Object[] newBuffer = new Object[newCapacity];
            System.arraycopy(elementData, 0, newBuffer, 0, size);
            elementData = newBuffer;
            resizeCount++;
            totalElementsCopied += size;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Некоректний індекс: " + index + ", size = " + size);
        }
    }

    public void add(E element) {
        ensureCapacityInternal();
        elementData[size++] = element;
    }

    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Некоректний індекс: " + index + ", size = " + size);
        }
        ensureCapacityInternal();
        System.arraycopy(elementData, index, elementData, index + 1, size - index);
        elementData[index] = element;
        size++;
    }

    @SuppressWarnings("unchecked")
    public E remove(int index) {
        checkIndex(index);
        E oldElement = (E) elementData[index];
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elementData, index + 1, elementData, index, numMoved);
        }
        elementData[--size] = null;
        return oldElement;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) elementData[index];
    }

    @SuppressWarnings("unchecked")
    public E set(int index, E element) {
        checkIndex(index);
        E oldElement = (E) elementData[index];
        elementData[index] = element;
        return oldElement;
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return elementData.length;
    }

    public int getResizeCount() {
        return resizeCount;
    }

    public int getTotalElementsCopied() {
        return totalElementsCopied;
    }

    public void trimToSize() {
        if (size < elementData.length) {
            Object[] trimmed = new Object[size];
            System.arraycopy(elementData, 0, trimmed, 0, size);
            elementData = trimmed;
        }
    }
}
