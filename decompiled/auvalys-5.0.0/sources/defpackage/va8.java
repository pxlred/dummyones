package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class va8 extends Exception {
    public final gb8 X;
    public final int Y;
    public final Long Z;
    public final String h0;

    public va8(gb8 gb8Var, int i, Long l, String str) {
        super("server call failed: " + gb8Var + " (" + i + ")");
        this.X = gb8Var;
        this.Y = i;
        this.Z = l;
        this.h0 = str;
    }

    public /* synthetic */ va8(gb8 gb8Var, int i, int i2) {
        this(gb8Var, (i2 & 2) != 0 ? 0 : i, null, null);
    }
}
