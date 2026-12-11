package ru.alziud;

public class Choice {

    private final String text;
    private final String nextSceneId;
    /**
     * Создаёт вариант действия и указывает, к какой сцене он ведёт.
     *
     * @param text текст варианта, который видит игрок
     * @param nextSceneId идентификатор следующей сцены
     */
    public Choice(String text, String nextSceneId) {
        this.text = text;
        this.nextSceneId = nextSceneId;
    }
    /**
     * Возвращает текст действия.
     *
     * @return текст варианта, который видит игрок
     */
    public String getText() {
        return text;
    }
    /**
     * Возвращает идентификатор следующей сцены.
     *
     * @return идентификатор сцены, к которой ведёт действие
     */
    public String getNextSceneId() {
        return nextSceneId;
    }
}