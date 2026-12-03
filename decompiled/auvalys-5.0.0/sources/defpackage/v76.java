package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v76 extends Exception {
    public final w76 X;
    public final int Y;
    public final String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v76(w76 w76Var, int i, String str) {
        super(w76Var + " " + i + " " + str);
        str.getClass();
        this.X = w76Var;
        this.Y = i;
        this.Z = str;
    }

    public /* synthetic */ v76(w76 w76Var, int i, int i2) {
        this(w76Var, (i2 & 2) != 0 ? 0 : i, "");
    }
}
