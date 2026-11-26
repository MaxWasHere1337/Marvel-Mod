package dev.marvel.iron;

import org.junit.jupiter.api.Test;

import java.util.EnumSet;

import static dev.marvel.iron.IronPower.*;
import static dev.marvel.iron.SuitPiece.*;
import static org.junit.jupiter.api.Assertions.*;

class IronPowerTest {
    @Test
    void noPiecesNoPowers() {
        assertTrue(IronPower.availableWith(SuitPieces.NONE).isEmpty());
    }

    @Test
    void fullSuitHasEverythingExceptTheOneBootJump() {
        assertEquals(EnumSet.complementOf(EnumSet.of(JET_JUMP)), IronPower.availableWith(SuitPieces.ALL));
    }

    @Test
    void oneArmGivesHandWeaponsButNotTheTwoHandedBlast() {
        SuitPieces arm = SuitPieces.of(LEFT_ARM);
        assertEquals(EnumSet.of(REPULSOR, LASER, CHARGED_BLAST, EJECT), IronPower.availableWith(arm));
        assertTrue(DUAL_REPULSOR.available(arm.with(RIGHT_ARM)));
    }

    @Test
    void noHelmetNoNightVision() {
        SuitPieces noHelmet = SuitPieces.ALL.without(HELMET);
        for (IronPower power : EnumSet.of(NIGHT_VISION, HUD, SCAN, JARVIS, AUTOPILOT)) {
            assertFalse(power.available(noHelmet), power.name());
        }
        assertTrue(FLIGHT.available(noHelmet));
    }

    @Test
    void oneBootJumpsBothBootsFly() {
        SuitPieces one = SuitPieces.of(RIGHT_LEG);
        assertTrue(JET_JUMP.available(one));
        assertFalse(FLIGHT.available(one));
        SuitPieces both = one.with(LEFT_LEG);
        assertFalse(JET_JUMP.available(both));
        assertTrue(FLIGHT.available(both));
        assertFalse(AUTOPILOT.available(both));
        assertTrue(AUTOPILOT.available(both.with(HELMET)));
    }

    @Test
    void triBeamNeedsChestAndBothArms() {
        assertFalse(TRI_BEAM.available(SuitPieces.of(CHEST, LEFT_ARM)));
        assertFalse(TRI_BEAM.available(SuitPieces.of(LEFT_ARM, RIGHT_ARM)));
        assertTrue(TRI_BEAM.available(SuitPieces.of(CHEST, LEFT_ARM, RIGHT_ARM)));
    }

    @Test
    void missilesAndFlaresLiveOnTheBack() {
        assertFalse(MISSILES.available(SuitPieces.ALL.without(BACK)));
        assertEquals(EnumSet.of(MISSILES, FLARES, EJECT), IronPower.availableWith(SuitPieces.of(BACK)));
    }
}
