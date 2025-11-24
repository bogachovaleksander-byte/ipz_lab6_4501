package task1;

/**
 * Конкретний елемент гри без піделементів
 */
public class GameObject implements GameElement {
    private String name;
    private String type;
    private int value;

    public GameObject(String name, String type, int value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    @Override
    public GameElement clone(boolean deep) {
        // Для простих об'єктів глибоке та поверхневе клонування однакові
        return new GameObject(this.name, this.type, this.value);
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "GameObject: " + name + " (type: " + type + ", value: " + value + ")");
    }

    @Override
    public String getName() {
        return name;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}