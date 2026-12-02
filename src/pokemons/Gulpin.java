package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public class Gulpin extends Pokemon {
    public Gulpin(String name, int level) {
        super(name, level);
        setType(Type.POISON);
        setStats(70, 43, 53, 43, 53, 40);
        setMove(new Swagger(), new ShadowBall(), new IceBeam());
    }
}
