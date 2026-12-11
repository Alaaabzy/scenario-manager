package ru.alziud;

import java.util.List;

public class Scene {

    private final String id;
    private final String text;
    private final List<Choice> choices;
    /**
     * Создаёт сцену с текстом и списком доступных действий.
     *
     * @param id идентификатор сцены
     * @param text описание сцены, которое видит игрок
     * @param choices список доступных действий
     */
    public Scene(String id, String text, List<Choice> choices) {
        this.id = id;
        this.text = text;
        this.choices = List.copyOf(choices);
    }
    /**
     * Возвращает идентификатор сцены.
     *
     * @return идентификатор сцены
     */
    public String getId() {
        return id;
    }
    /**
     * Возвращает описание сцены.
     *
     * @return текст, который видит игрок
     */
    public String getText() {
        return text;
    }
    /**
     * Возвращает доступные действия в сцене.
     *
     * @return список действий в порядке показа
     */
    public List<Choice> getChoices() {
        return choices;
    }
    /**
     * Определяет, завершает ли сцена историю.
     *
     * @return {@code true}, если в сцене нет доступных действий
     */
    public boolean isEnding() {
        return choices.isEmpty();
    }
}