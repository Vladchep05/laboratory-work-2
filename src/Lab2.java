import pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Lab2 {
    public static void main(String[] args) {
        Battle b = new Battle();
        Pokemon ally1 = new Cresselia("Луна", 50);
        Pokemon ally2 = new Swalot("Глот", 45);
        Pokemon ally3 = new Ralts("Ральтс", 20);
        Pokemon foe1 = new Gallade("Галлейд", 50);
        Pokemon foe2 = new Gulpin("Галпин", 25);
        Pokemon foe3 = new Kirlia("Кирлия", 35);

        b.addAlly(ally1);
        b.addAlly(ally2);
        b.addAlly(ally3);
        b.addFoe(foe1);
        b.addFoe(foe2);
        b.addFoe(foe3);

        b.go();
    }
}