/*

   Name: Cameron Ross

   Email: cross771@students.camdencc.edu

   References:

   Collaborated with: N/A

*/
public class Player {

    private String name;
    private int score;
    private int highScore;

    public Player()
    {
        this.name = "player1";
        this.score = 0;
        this.highScore = 0;
    }

    // Mutators
    public void setPlayerName(String newName)
    {
        this.name = newName;
    }
    public void setPlayerScore(int newScore)
    {
        this.score = newScore;
    }
    public void setHighScore(int newHighScore)
    {
        this.highScore = newHighScore;
    }

    // Accessors
    public String getPlayerName()
    {
        return this.name;
    }
    public int getPlayerScore()
    {
        return this.score;
    }
    public int getPlayerHighScore()
    {
        return this.highScore;
    }

    public void printPlayerInfo()
    {
        System.out.printf("Name:  %s", this.name);
        System.out.printf("High Score:  %d", this.highScore);
    }




}
