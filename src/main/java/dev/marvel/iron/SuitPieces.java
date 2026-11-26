package dev.marvel.iron;

/** Which pieces a player has on. Immutable; {@link #mask()} is the form to save and sync. */
public record SuitPieces(int mask) {
    private static final int ALL_MASK = (1 << SuitPiece.values().length) - 1;

    public static final SuitPieces NONE = new SuitPieces(0);
    public static final SuitPieces ALL = new SuitPieces(ALL_MASK);

    public SuitPieces {
        mask &= ALL_MASK;
    }

    public static SuitPieces of(SuitPiece... pieces) {
        SuitPieces set = NONE;
        for (SuitPiece piece : pieces) set = set.with(piece);
        return set;
    }

    public boolean has(SuitPiece piece) {
        return (mask & piece.bit()) != 0;
    }

    public SuitPieces with(SuitPiece piece) {
        return new SuitPieces(mask | piece.bit());
    }

    public SuitPieces without(SuitPiece piece) {
        return new SuitPieces(mask & ~piece.bit());
    }

    /** What the Suit wheel does when a piece is picked. */
    public SuitPieces toggle(SuitPiece piece) {
        return new SuitPieces(mask ^ piece.bit());
    }

    public boolean any() {
        return mask != 0;
    }

    public boolean full() {
        return mask == ALL_MASK;
    }

    public int count() {
        return Integer.bitCount(mask);
    }

    public boolean bothArms() {
        return has(SuitPiece.RIGHT_ARM) && has(SuitPiece.LEFT_ARM);
    }

    public boolean anyArm() {
        return has(SuitPiece.RIGHT_ARM) || has(SuitPiece.LEFT_ARM);
    }

    public boolean bothLegs() {
        return has(SuitPiece.RIGHT_LEG) && has(SuitPiece.LEFT_LEG);
    }

    public boolean anyLeg() {
        return has(SuitPiece.RIGHT_LEG) || has(SuitPiece.LEFT_LEG);
    }

    /** Total armour points from the pieces that are on. */
    public int armour() {
        int total = 0;
        for (SuitPiece piece : SuitPiece.values()) {
            if (has(piece)) total += piece.armour;
        }
        return total;
    }

    /** The arm that single-hand weapons fire from: the right if it is on, else the left, else null. */
    public SuitPiece firingArm() {
        if (has(SuitPiece.RIGHT_ARM)) return SuitPiece.RIGHT_ARM;
        if (has(SuitPiece.LEFT_ARM)) return SuitPiece.LEFT_ARM;
        return null;
    }

    /** The leg a one-boot jet jump fires from, or null with no boots or both (both boots fly instead). */
    public SuitPiece jumpLeg() {
        if (bothLegs()) return null;
        if (has(SuitPiece.RIGHT_LEG)) return SuitPiece.RIGHT_LEG;
        if (has(SuitPiece.LEFT_LEG)) return SuitPiece.LEFT_LEG;
        return null;
    }
}
