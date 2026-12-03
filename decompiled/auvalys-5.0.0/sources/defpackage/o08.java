package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o08 {
    public static final n08 Companion;
    public static final g84 X;
    public static final o08 Y;
    public static final o08 Z;
    public static final o08 h0;
    public static final /* synthetic */ o08[] i0;
    public static final /* synthetic */ dg2 j0;

    static {
        o08 o08Var = new o08("NEUTRAL", 0);
        Y = o08Var;
        o08 o08Var2 = new o08("WARM", 1);
        Z = o08Var2;
        o08 o08Var3 = new o08("COVER", 2);
        h0 = o08Var3;
        o08[] o08VarArr = {o08Var, o08Var2, o08Var3};
        i0 = o08VarArr;
        j0 = new dg2(o08VarArr);
        Companion = new n08();
        X = q42.I(fc4.X, new su7((byte) 6));
    }

    public static o08 valueOf(String str) {
        return (o08) Enum.valueOf(o08.class, str);
    }

    public static o08[] values() {
        return (o08[]) i0.clone();
    }
}
