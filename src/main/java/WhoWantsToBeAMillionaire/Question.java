package WhoWantsToBeAMillionaire;

public class Question {
    public Question(
            String text, 
            String answer1, String answer2, 
            String answer3, String answer4,
            String rightAnswer, int level) {
        this.text = text;
        this.answers[0] = answer1;
        this.answers[1] = answer2;
        this.answers[2] = answer3;
        this.answers[3] = answer4;
        this.rightAnswer = rightAnswer;
        this.level = level;
    }

    private String text;
    public String getText() {
        return text;
    };

    private String[] answers = new String[4];
    public String getAnswer(int i)
    {
        if(i >=1 && i <= 4)
            return answers[i-1];
        else throw new IllegalArgumentException("Номер ответа должен быть от 1 до 4");
    }

    private String rightAnswer;
    public String getRightAnswer()
    {
        return rightAnswer;
    }

    private int level;
    public int getLevel()
    {
        return level;
    }
}

