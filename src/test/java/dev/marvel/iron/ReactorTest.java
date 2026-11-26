package dev.marvel.iron;

import org.junit.jupiter.api.Test;

import static dev.marvel.iron.SuitPiece.*;
import static org.junit.jupiter.api.Assertions.*;

class ReactorTest {
    @Test
    void rechargesToTheCapAndNoFurther() {
        Reactor reactor = new Reactor(0);
        for (int i = 0; i < 1000; i++) reactor.tick(SuitPieces.ALL, 0);
        assertEquals(Reactor.FULL_CAP, reactor.charge());
    }

    @Test
    void noChestMeansASmallCap() {
        SuitPieces noChest = SuitPieces.ALL.without(CHEST);
        Reactor reactor = new Reactor(100);
        reactor.tick(noChest, 0);
        assertEquals(Reactor.NO_CHEST_CAP, reactor.charge());
        assertEquals(0, Reactor.cap(SuitPieces.NONE));
    }

    @Test
    void flightDrainsAndStopsAtZero() {
        Reactor reactor = new Reactor(1);
        reactor.tick(SuitPieces.ALL, Reactor.AFTERBURNER_DRAIN);
        assertEquals(0.6, reactor.charge(), 1e-9);
        for (int i = 0; i < 5; i++) reactor.tick(SuitPieces.ALL, Reactor.AFTERBURNER_DRAIN);
        assertEquals(0, reactor.charge());
        assertTrue(reactor.depleted());
    }

    @Test
    void aShotYouCannotAffordTakesNothing() {
        Reactor reactor = new Reactor(30);
        assertFalse(reactor.spend(Reactor.UNIBEAM_COST));
        assertEquals(30, reactor.charge());
        assertTrue(reactor.spend(Reactor.REPULSOR_COST));
        assertEquals(26, reactor.charge());
    }

    @Test
    void chestAndBothArmsHalveTheUnibeamCooldown() {
        assertEquals(400, Reactor.unibeamCooldown(SuitPieces.of(CHEST, LEFT_ARM)));
        assertEquals(200, Reactor.unibeamCooldown(SuitPieces.of(CHEST, LEFT_ARM, RIGHT_ARM)));
    }
}
