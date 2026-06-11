package org.sindhu;

public class Problem {
    private String title;
    private String difficulty;
    private String topic;

    public Problem() {

    }

    public Problem(String title, String difficulty, String topic) {
        this.title = title;
        this.difficulty = difficulty;
        this.topic = topic;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

}
