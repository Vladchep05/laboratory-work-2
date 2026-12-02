package moves;

import ru.ifmo.se.pokemon.*;

public class HealPulse extends StatusMove {
    public HealPulse() {
        super(Type.PSYCHIC, 0, 1.0);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        p.setMod(Stat.HP, (int) -Math.round(p.getStat(Stat.HP) * 0.5));
    }

    @Override
    protected String describe() {
        return "пускает в ход Heal Pulse";
    }
}