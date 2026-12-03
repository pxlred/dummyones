package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pz7 {
    public static final pz7 X;
    public static final pz7 Y;
    public static final pz7 Z;
    public static final pz7 h0;
    public static final pz7 i0;
    public static final pz7 j0;
    public static final pz7 k0;
    public static final pz7 l0;
    public static final /* synthetic */ pz7[] m0;

    static {
        pz7 pz7Var = new pz7("ACCOUNT", 0);
        X = pz7Var;
        pz7 pz7Var2 = new pz7("GENERAL", 1);
        Y = pz7Var2;
        pz7 pz7Var3 = new pz7("PLAYBACK", 2);
        Z = pz7Var3;
        pz7 pz7Var4 = new pz7("LOOK", 3);
        h0 = pz7Var4;
        pz7 pz7Var5 = new pz7("LYRICS", 4);
        i0 = pz7Var5;
        pz7 pz7Var6 = new pz7("ISLAND", 5);
        j0 = pz7Var6;
        pz7 pz7Var7 = new pz7("DATA", 6);
        k0 = pz7Var7;
        pz7 pz7Var8 = new pz7("ABOUT", 7);
        l0 = pz7Var8;
        m0 = new pz7[]{pz7Var, pz7Var2, pz7Var3, pz7Var4, pz7Var5, pz7Var6, pz7Var7, pz7Var8};
    }

    public static pz7 valueOf(String str) {
        return (pz7) Enum.valueOf(pz7.class, str);
    }

    public static pz7[] values() {
        return (pz7[]) m0.clone();
    }
}
