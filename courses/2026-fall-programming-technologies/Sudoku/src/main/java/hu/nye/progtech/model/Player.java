package hu.nye.progtech.model;

public class Player implements ModelInterface {
    private Long id = null;
    private String nickname = null;

    public Player(Long id, String nickname)
    {
        this.id = id;
        this.nickname = nickname;
    }

    public Player(String nickname)
    {
        this(null, nickname);
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public String getNickname()
    {
        return nickname;
    }

    public void setNickname(String name)
    {
        this.nickname = nickname;
    }
}
