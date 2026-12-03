package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hf2 {
    public static final gf2 Companion;
    public static final g84 X;
    public static final hf2 Y;
    public static final hf2 Z;
    public static final /* synthetic */ hf2[] h0;
    public static final /* synthetic */ dg2 i0;

    static {
        hf2 hf2Var = new hf2("OFF", 0);
        Y = hf2Var;
        hf2 hf2Var2 = new hf2("SHARP", 1);
        hf2 hf2Var3 = new hf2("HD", 2);
        Z = hf2Var3;
        hf2[] hf2VarArr = {hf2Var, hf2Var2, hf2Var3};
        h0 = hf2VarArr;
        i0 = new dg2(hf2VarArr);
        Companion = new gf2();
        X = q42.I(fc4.X, new un1((byte) 21));
    }

    public static hf2 valueOf(String str) {
        return (hf2) Enum.valueOf(hf2.class, str);
    }

    public static hf2[] values() {
        return (hf2[]) h0.clone();
    }
}
