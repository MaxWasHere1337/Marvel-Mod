package dev.marvel.iron;

import org.junit.jupiter.api.Test;

import static dev.marvel.iron.SuitPiece.*;
import static org.junit.jupiter.api.Assertions.*;

class SuitPiecesTest {
    @Test
    void toggleCallsAPieceAndSendsItBack() {
        SuitPieces on = SuitPieces.NONE.toggle(HELMET);
        assertTrue(on.has(HELMET));
        assertEquals(1, on.count());
        assertEquals(SuitPieces.NONE, on.toggle(HELMET));
    }

    @Test
    void fullSuitIsTwentyArmourAndChestCarriesTheMost() {
        assertEquals(20, SuitPieces.ALL.armour());
        assertTrue(SuitPieces.ALL.full());
        assertEquals(0, SuitPieces.NONE.armour());
        for (SuitPiece piece : SuitPiece.values()) {
            if (piece != CHEST) assertTrue(CHEST.armour > piece.armour);
        }
        assertEquals(13, SuitPieces.ALL.without(CHEST).armour());
    }

    @Test
    void maskSurvivesASaveAndIgnoresJunkBits() {
        SuitPieces set = SuitPieces.of(CHEST, LEFT_ARM, RIGHT_LEG);
        assertEquals(set, new SuitPieces(set.mask()));
        assertEquals(SuitPieces.ALL, new SuitPieces(-1));
    }

    @Test
    void weaponsFireFromTheArmThatIsOn() {
        assertNull(SuitPieces.NONE.firingArm());
        assertEquals(LEFT_ARM, SuitPieces.of(LEFT_ARM).firingArm());
        assertEquals(RIGHT_ARM, SuitPieces.of(LEFT_ARM, RIGHT_ARM).firingArm());
    }

    @Test
    void oneBootJumpsFromThatLeg() {
        assertEquals(LEFT_LEG, SuitPieces.of(LEFT_LEG).jumpLeg());
        assertNull(SuitPieces.of(LEFT_LEG, RIGHT_LEG).jumpLeg());
        assertNull(SuitPieces.NONE.jumpLeg());
    }
}
