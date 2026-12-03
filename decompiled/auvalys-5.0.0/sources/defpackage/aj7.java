package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class aj7 {
    public static final aj7 Y;
    public static final aj7 Z;
    public static final aj7 h0;
    public static final aj7 i0;
    public static final aj7 j0;
    public static final aj7 k0;
    public static final aj7 l0;
    public static final aj7 m0;
    public static final aj7 n0;
    public static final aj7 o0;
    public static final aj7 p0;
    public static final aj7 q0;
    public static final /* synthetic */ aj7[] r0;
    public static final /* synthetic */ dg2 s0;
    public final String X;

    static {
        aj7 aj7Var = new aj7("JAPANESE", 0, "ja");
        Y = aj7Var;
        aj7 aj7Var2 = new aj7("KOREAN", 1, "ko");
        Z = aj7Var2;
        aj7 aj7Var3 = new aj7("CHINESE", 2, "zh");
        h0 = aj7Var3;
        aj7 aj7Var4 = new aj7("HINDI", 3, "hi");
        i0 = aj7Var4;
        aj7 aj7Var5 = new aj7("PUNJABI", 4, "pa");
        j0 = aj7Var5;
        aj7 aj7Var6 = new aj7("UKRAINIAN", 5, "uk");
        k0 = aj7Var6;
        aj7 aj7Var7 = new aj7("RUSSIAN", 6, "ru");
        l0 = aj7Var7;
        aj7 aj7Var8 = new aj7("SERBIAN", 7, "sr");
        m0 = aj7Var8;
        aj7 aj7Var9 = new aj7("BULGARIAN", 8, "bg");
        n0 = aj7Var9;
        aj7 aj7Var10 = new aj7("BELARUSIAN", 9, "be");
        o0 = aj7Var10;
        aj7 aj7Var11 = new aj7("KYRGYZ", 10, "ky");
        p0 = aj7Var11;
        aj7 aj7Var12 = new aj7("MACEDONIAN", 11, "mk");
        q0 = aj7Var12;
        aj7[] aj7VarArr = {aj7Var, aj7Var2, aj7Var3, aj7Var4, aj7Var5, aj7Var6, aj7Var7, aj7Var8, aj7Var9, aj7Var10, aj7Var11, aj7Var12};
        r0 = aj7VarArr;
        s0 = new dg2(aj7VarArr);
    }

    public aj7(String str, int i, String str2) {
        this.X = str2;
    }

    public static aj7 valueOf(String str) {
        return (aj7) Enum.valueOf(aj7.class, str);
    }

    public static aj7[] values() {
        return (aj7[]) r0.clone();
    }
}
