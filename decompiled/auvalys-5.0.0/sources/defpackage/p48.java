package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p48 {
    public static final ww6 Z;
    public static final p48 h0;
    public static final /* synthetic */ p48[] i0;
    public static final /* synthetic */ dg2 j0;
    public final double X;
    public final double Y;

    static {
        p48 p48Var = new p48("LOW", 0, 250.0d, 520.0d);
        p48 p48Var2 = new p48("LOWER_MID", 1, 520.0d, 1450.0d);
        p48 p48Var3 = new p48("UPPER_MID", 2, 1450.0d, 3500.0d);
        p48 p48Var4 = new p48("HIGH", 3, 3500.0d, 5500.0d);
        h0 = p48Var4;
        p48[] p48VarArr = {p48Var, p48Var2, p48Var3, p48Var4};
        i0 = p48VarArr;
        j0 = new dg2(p48VarArr);
        Z = new ww6((byte) 20);
    }

    public p48(String str, int i, double d, double d2) {
        this.X = d;
        this.Y = d2;
    }

    public static p48 valueOf(String str) {
        return (p48) Enum.valueOf(p48.class, str);
    }

    public static p48[] values() {
        return (p48[]) i0.clone();
    }
}
