package hu.nye.progtech.model;

public class Score implements ModelInterface {
    private Long id = null;
    private Long playerId;
    private int score;

    public Score(Long id, Long playerId, int score)
    {
        this.playerId = playerId;
    }

    public Score(Long playerId, int score)
    {
        this(null, playerId, score);
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getPlayerId()
    {
        return playerId;
    }

    public void setPlayerId(Long playerId)
    {
        this.playerId = playerId;
    }

    public int getScore()
    {
        return score;
    }

    public void setScore(int score)
    {
        this.score = score;
    }
}
