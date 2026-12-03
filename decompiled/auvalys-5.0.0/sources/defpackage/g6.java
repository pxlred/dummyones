package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g6 extends Exception {
    public final m7 X;
    public final int Y;
    public final Long Z;

    public g6(m7 m7Var, int i, Long l) {
        super("account call failed: " + m7Var + " (" + i + ")");
        this.X = m7Var;
        this.Y = i;
        this.Z = l;
    }

    public /* synthetic */ g6(m7 m7Var, int i, int i2) {
        this(m7Var, (i2 & 2) != 0 ? 0 : i, (Long) null);
    }
}
