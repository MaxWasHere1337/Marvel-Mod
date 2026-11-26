package dev.marvel.iron;

/** The seven pieces of an Iron Man suit. Each can be on or off by itself. */
public enum SuitPiece {
    HELMET(3),
    CHEST(7),
    BACK(2),
    RIGHT_ARM(2),
    LEFT_ARM(2),
    RIGHT_LEG(2),
    LEFT_LEG(2);

    /** Armour points this piece adds. The full suit totals 20, the same as full diamond. */
    public final int armour;

    SuitPiece(int armour) {
        this.armour = armour;
    }

    int bit() {
        return 1 << ordinal();
    }
}
