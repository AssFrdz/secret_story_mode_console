import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("*********BIENVENUE DANS LA MAISON DES SECRETS***********");
        System.out.println("************* Saisissez le nombre de joueurs ************");
        Scanner scanner = new Scanner(System.in);
        int number = Integer.parseInt(scanner.nextLine());
        List<Character> lstPerso = new ArrayList<>(number);
        String pseudo = "";

        List<Secret> secretsPredefinis = new ArrayList<>();
        secretsPredefinis.add(creerSecret("Je suis la fille de Marine Le Pen.",
            "Mon nom de famille est souvent associé à un parti politique français.",
            "Mon père a été candidat à l'élection présidentielle.",
            "Je suis souvent invitée dans des débats télévisés sur l'immigration.",
            "J'ai un lien familial avec une figure controversée de la politique française."
        ));
        secretsPredefinis.add(creerSecret("J'ai un ancêtre qui a participé à la guerre de 14-18.",
            "Mon grand-père ou arrière-grand-père a combattu dans les tranchées.",
            "Je possède des lettres ou des médailles de la Première Guerre mondiale.",
            "Je connais des histoires de la bataille de Verdun ou de la Somme.",
            "Ma famille a gardé un fusil ou un casque de poilu."
        ));
        secretsPredefinis.add(creerSecret("Je faisais partie des gens qui ont cambriolé le Louvre.",
            "J'ai une connaissance approfondie des systèmes de sécurité des musées.",
            "Je sais où se trouvent les caméras et les issues de secours.",
            "J'ai un casier judiciaire pour vol d'œuvre d'art.",
            "Je porte toujours des gants, même en été."
        ));

        for (int i = 1; i <= number; i++) {
            System.out.println("Saisis ton pseudo Joueur " + i + " , puis tape sur Entrée");
            pseudo = scanner.nextLine();
            Secret secretAleatoire = secretsPredefinis.get(i % secretsPredefinis.size());
            lstPerso.add(new Character(pseudo, secretAleatoire));
            System.out.println("******************* METS TOI A L'ABRI ********************");
            System.out.println("******************* Ton secret est : *********************");
            System.out.println(secretAleatoire.getSecretMsg());
            for (int j = 0; j < 15; j++) {
                System.out.println();
            }
            System.out.println("******************* Au joueur suivant !*********************");
        }

        System.out.println("******************* TOUT LE MONDE CONNAIT SON SECRET *********************");
        System.out.println("*********************** LES JEUX SONT LANCES !  **************************");

        while (auMoinsUnNonDemasque(lstPerso)) {
            menuJeu(lstPerso);
        }

        System.out.println("******************* TOUS LES SECRETS ONT ÉTÉ DÉMASQUÉS ! *********************");
    }

    public static boolean auMoinsUnNonDemasque(List<Character> lstPerso) {
        for (Character perso : lstPerso) {
            if (!perso.getDemasque()) {
                return true;
            }
        }
        return false;
    }

    private static Secret creerSecret(String msg, String... indices) {
        Secret secret = new Secret(msg);
        for (String indice : indices) {
            secret.ajouterIndice(indice);
        }
        return secret;
    }

    public static void afficherTexteCentre(String texte) {
        int largeur = 80;
        int padding = (largeur - texte.length()) / 2;
        String bordure = "*".repeat(largeur);
        System.out.println(bordure);
        System.out.printf("%" + padding + "s%s%" + padding + "s\n", "", texte, "");
        System.out.println(bordure);
        System.out.println();
    }

    public static void afficherIndiceAleatoire(List<Character> lstPerso) {
        Random random = new Random();
        Character c = lstPerso.get(random.nextInt(lstPerso.size()));
        while (c.getDemasque()) {
            c = lstPerso.get(random.nextInt(lstPerso.size()));
        }
        System.out.println("*******VOUS AVEZ CHOISI : INDICE ALÉATOIRE*******");
        System.out.println("|                                               |");
        afficherTexteCentre(c.getSecret().getIndices().get(random.nextInt(c.getSecret().getIndices().size())));
        System.out.println("|                                               |");
        System.out.println("************ Terminer avec Entrée **************");
        Scanner scanner = new Scanner(System.in);
        String choix = scanner.nextLine();
    }


    public static void buzzerQuelquun(List<Character> lstPerso) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        System.out.println("***************** BUZZ ******************");
        System.out.println("************ Qui buzz ? **************");
        String buzzer = scanner.nextLine();
        Character charBuzzer = getByPseudo(lstPerso, buzzer);

        if (charBuzzer == null) {
            System.out.println("************ Joueur introuvable. **************");
            return;
        }

        if (charBuzzer.getBuzzerIntents() <= 0) {
            System.out.println("************ Tu n'as plus de tentatives de buzz. **************");
            return;
        }

        System.out.println("************ Quel personnage voulez-vous buzzer ? **************");
        String demande = scanner.nextLine();
        Character charDemande = getByPseudo(lstPerso, demande);

        if (charDemande == null) {
            System.out.println("************ Joueur introuvable. **************");
            return;
        }

        System.out.println("************ QUEL EST LE SECRET ?!!! **************");
        System.out.println("************ " + demande + ", valides-tu la décision de " + buzzer + " ? (oui/non) **************");
        String reponse = scanner.nextLine();

        if (reponse.equalsIgnoreCase("oui")) {
            System.out.println("************ BRAVO " + buzzer + " ! **************");
            System.out.println("************ Tu as gagné 500 points ! **************");
            charBuzzer.setPoints(charBuzzer.getPoints() + 500);
            charBuzzer.setBuzzerIntents(charBuzzer.getBuzzerIntents() - 1);
            charBuzzer.trouvePerso(charDemande);
            afficherStatut(charBuzzer);
        } else {
            System.out.println("************ " + buzzer + " Tu perds 1 tentative de buzz ! **************");
            charBuzzer.setBuzzerIntents(charBuzzer.getBuzzerIntents() - 1);
            afficherStatut(charBuzzer);
        }
        System.out.println("************ TERMINE **************");
    }

    public static Character getByPseudo(List<Character> lstPerso, String pseudo) {
        for (Character character : lstPerso) {
            if (character.getPseudo().equalsIgnoreCase(pseudo)) {
                return character;
            }
        }
        return null;
    }

    public static void afficherStatut(Character c) {
        System.out.println("Pseudo : " + c.getPseudo());
        System.out.println("Points : " + c.getPoints());
        System.out.println("Tentatives de buzz restantes : " + c.getBuzzerIntents());
        System.out.println("Joueurs démasqués : ");
        for (Character ca : c.getPersoDevines()) {
            System.out.println(ca.getPseudo());
        }
    }

    public static void arreter() {
        System.out.println("************* FIN DE LA PARTIE *************");
        System.exit(0);
    }

    public static void menuJeu(List<Character> lstPerso) {
        int choix = 1;
        Scanner scanner = new Scanner(System.in);
        while (choix != 0) {
            System.out.println("*******************CHOISISSEZ ******************");
            System.out.println("| 1. Afficher un indice aléatoire               |");
            System.out.println("| 2. Demander un indice sur un joueur          |");
            System.out.println("| 3. Buzzer sur quelqu'un                      |");
            System.out.println("| 0. Quitter le jeu                           |");
            System.out.println("*************** STOPPER AVEC 0  ****************");

            choix = scanner.nextInt();
            scanner.nextLine(); 

            switch (choix) {
                case 1:
                    afficherIndiceAleatoire(lstPerso);
                    break;
                case 2:
                    demanderIndiceJoueur(lstPerso);
                    break;
                case 3:
                    buzzerQuelquun(lstPerso);
                    break;
                case 0:
                    arreter();
                    break;
                default:
                    System.out.println("Choix invalide. Réessayez.");
            }
        }
    }

     
public static void demanderIndiceJoueur(List<Character> lstPerso) {
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);
    System.out.println("************ Qui demande l'indice ? **************");
    String demandeur = scanner.nextLine();
    Character charDemandeur = getByPseudo(lstPerso, demandeur);

    if (charDemandeur == null) {
        System.out.println("************ Joueur introuvable. **************");
        return;
    }

    if (charDemandeur.getDemasque()) {
        System.out.println("************ " + demandeur + ", tu es déjà démasqué(e) et ne peux plus jouer. **************");
        return;
    }

    if (charDemandeur.getPoints() <= 0) {
        System.out.println("************ Tu n'as plus de points. Tu ne peux pas demander d'indices. **************");
        return;
    }

    System.out.println("************ Quel personnage voulez-vous connaître ? **************");
    String demande = scanner.nextLine();
    Character charDemande = getByPseudo(lstPerso, demande);

    if (charDemande == null) {
        System.out.println("************ Joueur introuvable. **************");
        return;
    }

    System.out.println("************ PIERRE, PAPIER, CISEAUX ! **************");
    System.out.println("************ Le gagnant remporte l'indice ! **************");
    System.out.println("************ Qui a gagné ? **************");
    String gagnant = scanner.nextLine();

    if (gagnant.equalsIgnoreCase(demandeur)) {
        System.out.println("************ BRAVO " + demandeur + " ! **************");
        System.out.println("************ Tu peux partager l'indice ou le garder pour toi **************");
        afficherTexteCentre(charDemande.getSecret().getIndices().get(random.nextInt(charDemande.getSecret().getIndices().size())));
    } else {
        System.out.println("************ " + demandeur + " Tu perds 100 points ! **************");
        charDemandeur.setPoints(charDemandeur.getPoints() - 100);
        System.out.println("************ " + demande + ", tu peux partager l'indice ou le garder pour toi **************");
        afficherTexteCentre(charDemande.getSecret().getIndices().get(random.nextInt(charDemande.getSecret().getIndices().size())));
    }
    System.out.println("************ TERMINE **************");
}

public static void buzzerQuelqun(List<Character> lstPerso) {
    Random random = new Random();
    Scanner scanner = new Scanner(System.in);
    System.out.println("***************** BUZZ ******************");
    System.out.println("************ Qui buzz ? **************");
    String buzzer = scanner.nextLine();
    Character charBuzzer = getByPseudo(lstPerso, buzzer);

    if (charBuzzer == null) {
        System.out.println("************ Joueur introuvable. **************");
        return;
    }

    if (charBuzzer.getDemasque()) {
        System.out.println("************ " + buzzer + ", tu es déjà démasqué(e) et ne peux plus jouer. **************");
        return;
    }

    if (charBuzzer.getBuzzerIntents() <= 0) {
        System.out.println("************ Tu n'as plus de tentatives de buzz. **************");
        return;
    }

    System.out.println("************ Quel personnage voulez-vous buzzer ? **************");
    String demande = scanner.nextLine();
    Character charDemande = getByPseudo(lstPerso, demande);

    if (charDemande == null) {
        System.out.println("************ Joueur introuvable. **************");
        return;
    }

    System.out.println("************ QUEL EST LE SECRET ?!!! **************");
    System.out.println("************ " + demande + ", valides-tu la décision de " + buzzer + " ? (oui/non) **************");
    String reponse = scanner.nextLine();

    if (reponse.equalsIgnoreCase("oui")) {
        System.out.println("************ BRAVO " + buzzer + " ! **************");
        System.out.println("************ Tu as gagné 500 points ! **************");
        charBuzzer.setPoints(charBuzzer.getPoints() + 500);
        charBuzzer.setBuzzerIntents(charBuzzer.getBuzzerIntents() - 1);
        charBuzzer.trouvePerso(charDemande);
        afficherStatut(charBuzzer);
    } else {
        System.out.println("************ " + buzzer + " Tu perds 1 tentative de buzz ! **************");
        charBuzzer.setBuzzerIntents(charBuzzer.getBuzzerIntents() - 1);
        afficherStatut(charBuzzer);
    }
    System.out.println("************ TERMINE **************");
}

}
