package moves;

import ru.ifmo.se.pokemon.*;

public class AuroraBeam extends SpecialMove {
    public AuroraBeam() {
        super(Type.ICE, 65, 1.0);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.1) {
            p.setMod(Stat.ATTACK, -1);
        }
    }

    @Override
    protected String describe() {
        return "пускает в ход Aurora Beam";
    }
}
