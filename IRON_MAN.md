# Iron Man suit: design

A fresh start on the Iron Man suit, modelled on the earlier mod's `suit-pieces` work.
The first armour is the **Mark III** (classic red and gold).

Built so far, none of it running in the game yet:

- The Mark III look: `src/main/resources/assets/marvel/textures/entity/iron_man/mark3.png`, in the
  standard player-skin layout, with `mark3_glow.png` for the lit eyes, reactor, palms and boot jets.
  Preview: `docs/mark3_preview.png`. Redraw with `python3 tools/mark3_texture.py`.
- The suit rules in `dev.marvel.iron` (pieces, powers per piece, reactor power), with tests: `./gradlew test`.

## What carries over from the old mod

Read from the old Iron Man session's conversation (latest part only), not from its code:

- Fabric mod, Java package `dev.marvel`, split `src/main` (server and shared) and `src/client`.
- The suit is seven pieces, each a toggle: Helmet, Chest, Back, Right Arm, Left Arm, Right Leg, Left Leg.
- A Suit wheel on **H** calls or sends back each piece, plus All On and All Off.
- Powers come from the pieces you have on, not from the suit as a whole.
- The suit runs on reactor power; the chest sets the cap.

## Pieces and powers

| Pieces on | Powers |
|---|---|
| One arm | Repulsor from that hand, laser, charged blast |
| Both arms | Two-handed repulsor: harder and wider |
| Chest | Unibeam, shield, most of the armour, full power cap |
| Chest + both arms | Tri-beam; unibeam recharges in half the time |
| Helmet | HUD, night vision, scan, breathing underwater, JARVIS |
| One boot | Jet-burst double jump from that leg |
| Both boots | Flight: hover, afterburner, power dive |
| Helmet + both boots | Autopilot |
| Back | Missiles, flares, steadier and faster hover |
| Any piece | Eject (drop everything at once) |

Rules:

- Armour value scales with the pieces on; the chest carries the most.
- No helmet: no night vision, no HUD, no JARVIS.
- No chest: power is capped at a low "no reactor plate" level.
- The body shows suit only where a piece is on; the player's skin shows elsewhere.
- In first person, a gauntlet shows only on an arm that has one.

## Reactor power

- One bar, 0 to 100. Flight and weapons drain it; it recharges when idle.
- Hovering drains slowly, afterburner fast. Unibeam costs a large chunk and has its own cooldown.
- At 0 the weapons stop and flight drops to a slow fall, never a free fall.

## Controls (proposed)

Only **H** is confirmed from the old mod. The rest are suggestions.

| Key | Action |
|---|---|
| H | Suit wheel |
| Space (double tap) | Start or stop flight |
| Sprint while flying | Afterburner |
| R | Repulsor (hold for charged blast) |
| G | Unibeam |
| V | Cycle vision mode |

## Build order

1. **Pieces:** per-player piece set, saved and synced; Suit wheel; armour scaling; `/suit` command for testing.
2. **Look:** suit model drawn per piece over the player, with the glowing reactor and eyes.
3. **Flight:** boots, hover, afterburner, power drain.
4. **Weapons:** repulsor, charged blast, unibeam.
5. **Helmet:** HUD with power bar, night vision, scan.
6. **Calling the suit:** pieces fly to you on an arc and lock on.

## Open decisions

- **Minecraft version:** should match the old mod so this can merge into it later. Not known from here.
- **Building:** this cloud session can't compile a Fabric mod, because the Fabric and Mojang download servers are blocked. Code written here is untested until built on the PC.
