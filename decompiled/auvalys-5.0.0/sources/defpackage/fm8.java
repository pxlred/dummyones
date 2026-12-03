package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fm8 {
    public static final em8 Companion;
    public static final g84 X;
    public static final fm8 Y;
    public static final fm8 Z;
    public static final fm8 h0;
    public static final /* synthetic */ fm8[] i0;

    static {
        fm8 fm8Var = new fm8("BIRD", 0);
        Y = fm8Var;
        fm8 fm8Var2 = new fm8("SPARKLE", 1);
        Z = fm8Var2;
        fm8 fm8Var3 = new fm8("USER", 2);
        h0 = fm8Var3;
        i0 = new fm8[]{fm8Var, fm8Var2, fm8Var3};
        Companion = new em8();
        X = q42.I(fc4.X, new zg8((byte) 10));
    }

    public static fm8 valueOf(String str) {
        return (fm8) Enum.valueOf(fm8.class, str);
    }

    public static fm8[] values() {
        return (fm8[]) i0.clone();
    }
}
