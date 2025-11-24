package task1;

import java.util.ArrayList;
import java.util.List;

/**
 * Контейнер для елементів гри (композит)
 */
public class GameContainer implements GameElement {
    private String name;
    private List<GameElement> children;

    public GameContainer(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    public void addElement(GameElement element) {
        children.add(element);
    }

    public void removeElement(GameElement element) {
        children.remove(element);
    }

    public List<GameElement> getChildren() {
        return children;
    }

    @Override
    public GameElement clone(boolean deep) {
        GameContainer clone = new GameContainer(this.name);

        if (deep) {
            // Глибоке клонування - клонуємо всі піделементи
            for (GameElement child : children) {
                clone.addElement(child.clone(true));
            }
        } else {
            // Поверхневе клонування - копіюємо тільки посилання
            for (GameElement child : children) {
                clone.addElement(child);
            }
        }

        return clone;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "GameContainer: " + name);
        for (GameElement child : children) {
            child.display(indent + "  ");
        }
    }

    @Override
    public String getName() {
        return name;
    }
}