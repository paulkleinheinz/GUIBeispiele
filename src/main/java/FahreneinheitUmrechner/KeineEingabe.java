package FahreneinheitUmrechner;

public class KeineEingabe extends RuntimeException{
    public KeineEingabe(){
        super("Bitte Fülle das Eingabe Feld aus!");
    }
}
