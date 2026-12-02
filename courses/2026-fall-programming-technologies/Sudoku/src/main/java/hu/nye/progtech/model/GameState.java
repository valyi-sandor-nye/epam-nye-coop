package hu.nye.progtech.model;

public class GameState implements ModelInterface {
    private Long id = null;
    private int numberOfRows;
    private int numberOfColumns;
    private String map;

    public GameState(Long id, int numberOfRows, int numberOfColumns, String map)
    {
        this.id = id;
        this.numberOfRows = numberOfRows;
        this.numberOfColumns = numberOfColumns;

        this.map = map;
    }

    public GameState(int numberOfRows, int numberOfColumns, String map)
    {
        this(null, numberOfRows, numberOfColumns, map);
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public int getNumberOfRows()
    {
        return numberOfRows;
    }

    public int getNumberOfColumns()
    {
        return numberOfColumns;
    }

    public String getMap()
    {
        return map;
    }
}