import java.util.ArrayList;
import java.util.List;

public class Character {
    
    private int id;
    private static int counter=0;
    private String pseudo;
    private Secret secret;
    private int points;
    private int buzzerIntents;
    private boolean demasque;
    private List<Character> persoDevines;


    public List<Character> getPersoDevines(){
        return this.persoDevines;
    }
    public boolean getDemasque(){
        return this.demasque;
    }


    public void setDemasque(boolean value){
        this.demasque = value;
    }
    

    public int getId(){
        return this.id;
    }

    public void setId(int value){
        this.id = value;
    }

    public String getPseudo(){
        return this.pseudo;
    }

    public void setPseudo(String value){
        this.pseudo = value;
    }

    public Secret getSecret(){
        return this.secret;
    }

    public void setSecret(Secret value){
        this.secret = value;
    }

    public int getPoints(){
        return this.points;
    }

    public void setPoints(int value){
        this.points = value;
    }

    public int getBuzzerIntents(){
        return this.buzzerIntents;
    }

    public void setBuzzerIntents(int value){
        this.buzzerIntents = value;
    }

    public Character(){
        this.id = counter;

    }

    public void trouvePerso(Character c){
        c.setDemasque(true);
        this.persoDevines.add(c);
    }

    public Character(String pseudo, Secret secret){
        this.id = counter;
        this.pseudo = pseudo;
        this.secret = secret;
        this.buzzerIntents =3;
        this.points = 1000;
        this.demasque = false;
        this.persoDevines = new ArrayList<Character>();
        counter++;
    }

    public String toString(){
        return "";
    }
}
