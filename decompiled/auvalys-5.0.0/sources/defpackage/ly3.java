package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly3 {
    public static final ly3 X;
    public static final ly3 Y;
    public static final ly3 Z;
    public static final ly3 h0;
    public static final ly3 i0;
    public static final ly3 j0;
    public static final /* synthetic */ ly3[] k0;
    public static final /* synthetic */ dg2 l0;

    static {
        ly3 ly3Var = new ly3("CLASSIC", 0);
        X = ly3Var;
        ly3 ly3Var2 = new ly3("GLASS", 1);
        Y = ly3Var2;
        ly3 ly3Var3 = new ly3("COVER", 2);
        Z = ly3Var3;
        ly3 ly3Var4 = new ly3("LIGHT", 3);
        h0 = ly3Var4;
        ly3 ly3Var5 = new ly3("LIQUID", 4);
        i0 = ly3Var5;
        ly3 ly3Var6 = new ly3("CUSTOM", 5);
        j0 = ly3Var6;
        ly3[] ly3VarArr = {ly3Var, ly3Var2, ly3Var3, ly3Var4, ly3Var5, ly3Var6};
        k0 = ly3VarArr;
        l0 = new dg2(ly3VarArr);
    }

    public static ly3 valueOf(String str) {
        return (ly3) Enum.valueOf(ly3.class, str);
    }

    public static ly3[] values() {
        return (ly3[]) k0.clone();
    }
}
