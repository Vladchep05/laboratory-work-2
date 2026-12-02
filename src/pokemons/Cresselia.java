package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public final class Cresselia extends Pokemon {
    public Cresselia(String name, int level) {
        super(name, level);
        setType(Type.PSYCHIC);
        setStats(120, 70, 120, 75, 130, 85);
        setMove(new AuroraBeam(), new Confide(), new ChargeBeam(), new ThunderWave());
    }
}
