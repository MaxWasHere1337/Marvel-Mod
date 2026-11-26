"""Paints the Mark III suit texture in the standard 64x64 player-skin layout.

Run from the repo root:  python3 tools/mark3_texture.py
Writes mark3.png (the suit), mark3_glow.png (only the lit parts) and docs/mark3_preview.png.
"""
from PIL import Image

RED, RED_D, RED_L = (168, 22, 26, 255), (112, 12, 18, 255), (206, 52, 44, 255)
GOLD, GOLD_D, GOLD_L = (220, 168, 48, 255), (160, 112, 28, 255), (246, 212, 104, 255)
GLOW, GLOW_E = (232, 250, 255, 255), (130, 215, 255, 255)
LINE = (58, 8, 12, 255)

# (x, y, w, h) of each face. "outer" faces away from the body.
HEAD = dict(top=(8, 0, 8, 8), bottom=(16, 0, 8, 8), right=(0, 8, 8, 8),
            front=(8, 8, 8, 8), left=(16, 8, 8, 8), back=(24, 8, 8, 8))
BODY = dict(top=(20, 16, 8, 4), bottom=(28, 16, 8, 4), right=(16, 20, 4, 12),
            front=(20, 20, 8, 12), left=(28, 20, 4, 12), back=(32, 20, 8, 12))


def limb(x, y, left):
    f = dict(top=(x + 4, y, 4, 4), bottom=(x + 8, y, 4, 4), front=(x + 4, y + 4, 4, 12),
             back=(x + 12, y + 4, 4, 12))
    a, b = (x, y + 4, 4, 12), (x + 8, y + 4, 4, 12)
    f["outer"], f["inner"] = (b, a) if left else (a, b)
    return f


RIGHT_ARM, LEFT_ARM = limb(40, 16, False), limb(32, 48, True)
RIGHT_LEG, LEFT_LEG = limb(0, 16, False), limb(16, 48, True)

img = Image.new("RGBA", (64, 64), (0, 0, 0, 0))
glow = Image.new("RGBA", (64, 64), (0, 0, 0, 0))


def px(face, x, y, c, lit=False):
    fx, fy, w, h = face
    if 0 <= x < w and 0 <= y < h:
        img.putpixel((fx + x, fy + y), c)
        if lit:
            glow.putpixel((fx + x, fy + y), c)


def rect(face, x0, y0, x1, y1, c, lit=False):
    for y in range(y0, y1 + 1):
        for x in range(x0, x1 + 1):
            px(face, x, y, c, lit)


def plate(face, base, light, dark):
    """A panel: lit top edge, shaded bottom edge."""
    _, _, w, h = face
    rect(face, 0, 0, w - 1, h - 1, base)
    rect(face, 0, 0, w - 1, 0, light)
    rect(face, 0, h - 1, w - 1, h - 1, dark)


def head():
    for name in HEAD:
        plate(HEAD[name], RED, RED_L, RED_D)
    f = HEAD["front"]
    rect(f, 1, 2, 6, 7, GOLD)          # faceplate
    rect(f, 2, 1, 5, 1, GOLD_L)        # brow
    rect(f, 1, 7, 1, 7, RED_D); rect(f, 6, 7, 6, 7, RED_D)   # jaw taper
    rect(f, 1, 4, 2, 4, GLOW, True); rect(f, 5, 4, 6, 4, GLOW, True)  # eyes
    rect(f, 1, 3, 2, 3, GOLD_D); rect(f, 5, 3, 6, 3, GOLD_D)          # brow shadow
    rect(f, 2, 6, 5, 6, GOLD_D)        # mouth slit
    for side in ("left", "right"):
        rect(HEAD[side], 3, 3, 4, 4, GOLD)       # ear disc
        rect(HEAD[side], 0, 6, 7, 6, LINE)       # jaw seam
    rect(HEAD["back"], 0, 5, 7, 5, LINE)
    rect(HEAD["back"], 3, 6, 4, 7, RED_D)
    rect(HEAD["top"], 2, 5, 5, 7, GOLD)          # faceplate hinge wraps over the top


def body():
    for name in BODY:
        plate(BODY[name], RED, RED_L, RED_D)
    f = BODY["front"]
    rect(f, 2, 1, 5, 4, GOLD_D)                  # reactor ring
    rect(f, 3, 2, 4, 3, GLOW, True)              # arc reactor
    px(f, 2, 1, RED); px(f, 5, 1, RED); px(f, 2, 4, RED); px(f, 5, 4, RED)
    rect(f, 0, 5, 7, 5, LINE)                    # chest plate edge
    rect(f, 0, 7, 1, 10, GOLD); rect(f, 6, 7, 7, 10, GOLD)   # gold flanks
    rect(f, 3, 6, 4, 10, RED_L)                  # ab plates
    rect(f, 0, 11, 7, 11, RED_D)
    for side in ("left", "right"):
        rect(BODY[side], 0, 5, 3, 5, LINE)
        rect(BODY[side], 0, 7, 3, 10, GOLD)
    b = BODY["back"]                             # the Back piece: flaps and pods
    rect(b, 0, 7, 0, 10, GOLD); rect(b, 7, 7, 7, 10, GOLD)
    rect(b, 1, 1, 2, 5, RED_D); rect(b, 5, 1, 6, 5, RED_D)   # flight flaps
    rect(b, 1, 1, 2, 1, RED_L); rect(b, 5, 1, 6, 1, RED_L)
    rect(b, 3, 2, 4, 9, LINE)                    # spine
    rect(b, 3, 3, 4, 3, GOLD_D); rect(b, 3, 6, 4, 6, GOLD_D)


def arm(f):
    for name in ("front", "back", "outer", "inner"):
        s = f[name]
        rect(s, 0, 0, 3, 3, RED); rect(s, 0, 0, 3, 0, RED_L)     # shoulder
        rect(s, 0, 4, 3, 6, GOLD); rect(s, 0, 4, 3, 4, GOLD_L)   # bicep
        rect(s, 0, 6, 3, 6, GOLD_D)
        rect(s, 0, 7, 3, 11, RED); rect(s, 0, 7, 3, 7, LINE)     # gauntlet
        rect(s, 0, 8, 3, 8, RED_L); rect(s, 0, 11, 3, 11, RED_D)
    rect(f["outer"], 1, 9, 2, 10, RED_D)                         # forearm pod
    plate(f["top"], RED_L, RED_L, RED)
    plate(f["bottom"], RED_D, RED_D, RED_D)
    rect(f["bottom"], 1, 1, 2, 2, GLOW, True)                    # palm repulsor


def leg(f):
    for name in ("front", "back", "outer", "inner"):
        s = f[name]
        rect(s, 0, 0, 3, 0, RED)                                 # hip
        rect(s, 0, 1, 3, 4, GOLD); rect(s, 0, 1, 3, 1, GOLD_L)   # thigh
        rect(s, 0, 4, 3, 4, GOLD_D)
        rect(s, 0, 5, 3, 11, RED); rect(s, 0, 5, 3, 5, LINE)     # knee and shin
        rect(s, 0, 6, 3, 6, RED_L); rect(s, 0, 11, 3, 11, RED_D)
    rect(f["front"], 1, 6, 2, 7, RED_L)                          # knee cap
    rect(f["back"], 1, 8, 2, 10, RED_D)                          # calf flap
    plate(f["top"], RED, RED, RED)
    plate(f["bottom"], RED_D, RED_D, RED_D)
    rect(f["bottom"], 1, 1, 2, 2, GLOW_E, True)                  # boot jet


head(); body()
arm(RIGHT_ARM); arm(LEFT_ARM); leg(RIGHT_LEG); leg(LEFT_LEG)

out = "src/main/resources/assets/marvel/textures/entity/iron_man/"
img.save(out + "mark3.png")
glow.save(out + "mark3_glow.png")


def view(parts, flip_arms):
    v = Image.new("RGBA", (16, 32), (0, 0, 0, 0))
    for face, pos in parts:
        x, y, w, h = face
        v.paste(img.crop((x, y, x + w, y + h)), pos)
    return v


front = view([(HEAD["front"], (4, 0)), (BODY["front"], (4, 8)), (RIGHT_ARM["front"], (0, 8)),
              (LEFT_ARM["front"], (12, 8)), (RIGHT_LEG["front"], (4, 20)), (LEFT_LEG["front"], (8, 20))], False)
back = view([(HEAD["back"], (4, 0)), (BODY["back"], (4, 8)), (LEFT_ARM["back"], (0, 8)),
             (RIGHT_ARM["back"], (12, 8)), (LEFT_LEG["back"], (4, 20)), (RIGHT_LEG["back"], (8, 20))], True)
S = 20
sheet = Image.new("RGBA", (44 * S, 36 * S), (28, 30, 38, 255))
for v, x in ((front, 4), (back, 24)):
    big = v.resize((16 * S, 32 * S), Image.NEAREST)
    sheet.paste(big, (x * S, 2 * S), big)
sheet.save("docs/mark3_preview.png")
