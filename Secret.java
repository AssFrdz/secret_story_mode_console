import java.util.ArrayList;
import java.util.List;

public class Secret {
    private int id;
    private static int counter = 0;
    private String secretMsg;
    private List<String> indices;

    public Secret(String msg) {
        this.id = counter++;
        this.secretMsg = msg;
        this.indices = new ArrayList<>();
    }

    public int getId() {
        return this.id;
    }

    public String getSecretMsg() {
        return this.secretMsg;
    }

    public List<String> getIndices() {
        return this.indices;
    }

    public void ajouterIndice(String indice) {
        this.indices.add(indice);
    }
}
