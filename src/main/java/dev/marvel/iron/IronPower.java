package dev.marvel.iron;

import java.util.EnumSet;
import java.util.Set;
import java.util.function.Predicate;

import static dev.marvel.iron.SuitPiece.BACK;
import static dev.marvel.iron.SuitPiece.CHEST;
import static dev.marvel.iron.SuitPiece.HELMET;

/** Everything the suit can do, and the pieces each power needs. */
public enum IronPower {
    // Arms
    REPULSOR(SuitPieces::anyArm),
    DUAL_REPULSOR(SuitPieces::bothArms),
    LASER(SuitPieces::anyArm),
    CHARGED_BLAST(SuitPieces::anyArm),

    // Chest
    UNIBEAM(p -> p.has(CHEST)),
    SHIELD(p -> p.has(CHEST)),
    TRI_BEAM(p -> p.has(CHEST) && p.bothArms()),

    // Helmet
    HUD(p -> p.has(HELMET)),
    NIGHT_VISION(p -> p.has(HELMET)),
    SCAN(p -> p.has(HELMET)),
    JARVIS(p -> p.has(HELMET)),

    // Boots
    JET_JUMP(p -> p.anyLeg() && !p.bothLegs()),
    FLIGHT(SuitPieces::bothLegs),
    AFTERBURNER(SuitPieces::bothLegs),
    POWER_DIVE(SuitPieces::bothLegs),
    AUTOPILOT(p -> p.has(HELMET) && p.bothLegs()),

    // Back
    MISSILES(p -> p.has(BACK)),
    FLARES(p -> p.has(BACK)),
    STEADY_HOVER(p -> p.has(BACK) && p.bothLegs()),

    // Any piece
    EJECT(SuitPieces::any);

    private final Predicate<SuitPieces> needs;

    IronPower(Predicate<SuitPieces> needs) {
        this.needs = needs;
    }

    public boolean available(SuitPieces pieces) {
        return needs.test(pieces);
    }

    public static Set<IronPower> availableWith(SuitPieces pieces) {
        Set<IronPower> powers = EnumSet.noneOf(IronPower.class);
        for (IronPower power : values()) {
            if (power.available(pieces)) powers.add(power);
        }
        return powers;
    }
}
