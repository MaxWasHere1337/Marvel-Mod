package dev.marvel.iron;

/** The suit's power. Flight and weapons drain it; it refills when nothing is drawing on it. */
public final class Reactor {
    /** Power cap with the chest's reactor plate on. */
    public static final double FULL_CAP = 100;
    /** Power cap with no chest: the loose pieces run on their own small cells. */
    public static final double NO_CHEST_CAP = 25;
    /** Power regained per idle tick: empty to full in 20 seconds. */
    public static final double RECHARGE_PER_TICK = 0.25;

    public static final double HOVER_DRAIN = 0.05;
    public static final double AFTERBURNER_DRAIN = 0.4;
    public static final double REPULSOR_COST = 4;
    public static final double UNIBEAM_COST = 40;
    public static final int UNIBEAM_COOLDOWN_TICKS = 400;

    private double charge;

    public Reactor(double charge) {
        this.charge = Math.max(0, charge);
    }

    public static double cap(SuitPieces pieces) {
        if (!pieces.any()) return 0;
        return pieces.has(SuitPiece.CHEST) ? FULL_CAP : NO_CHEST_CAP;
    }

    /** With the chest and both arms on, the unibeam recharges in half the time. */
    public static int unibeamCooldown(SuitPieces pieces) {
        return pieces.has(SuitPiece.CHEST) && pieces.bothArms()
                ? UNIBEAM_COOLDOWN_TICKS / 2
                : UNIBEAM_COOLDOWN_TICKS;
    }

    public double charge() {
        return charge;
    }

    public boolean depleted() {
        return charge <= 0;
    }

    /**
     * One game tick. {@code drain} is what is drawing power right now (0 when idle).
     * Taking the chest off mid-flight clamps the charge down to the smaller cap.
     */
    public void tick(SuitPieces pieces, double drain) {
        double cap = cap(pieces);
        if (drain > 0) {
            charge = Math.max(0, charge - drain);
        } else {
            charge += RECHARGE_PER_TICK;
        }
        charge = Math.min(charge, cap);
    }

    /** Pays for a one-off shot. Returns false and takes nothing if there is not enough power. */
    public boolean spend(double cost) {
        if (cost > charge) return false;
        charge -= cost;
        return true;
    }
}
