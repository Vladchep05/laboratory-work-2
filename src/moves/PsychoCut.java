package moves;

import ru.ifmo.se.pokemon.*;

public class PsychoCut extends PhysicalMove {
    public PsychoCut() {
        super(Type.PSYCHIC, 70, 1.0);
    }

    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def) {
        if (att.getStat(Stat.SPEED) / 256.0 > Math.random()) {
            return 2.0;
        }
        return 1.0;
    }

    @Override
    protected String describe() {
        return "применяет Psycho Cut";
    }
}