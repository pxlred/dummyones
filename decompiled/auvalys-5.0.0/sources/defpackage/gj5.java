package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gj5 {
    public static final gj5 X;
    public static final gj5 Y;
    public static final gj5 Z;
    public static final gj5 h0;
    public static final gj5 i0;
    public static final gj5 j0;
    public static final gj5 k0;
    public static final gj5 l0;
    public static final /* synthetic */ gj5[] m0;
    public static final /* synthetic */ dg2 n0;

    static {
        gj5 gj5Var = new gj5("PLAYLISTS", 0);
        X = gj5Var;
        gj5 gj5Var2 = new gj5("LIKED", 1);
        Y = gj5Var2;
        gj5 gj5Var3 = new gj5("LIBRARY", 2);
        Z = gj5Var3;
        gj5 gj5Var4 = new gj5("HISTORY", 3);
        h0 = gj5Var4;
        gj5 gj5Var5 = new gj5("SAVED", 4);
        i0 = gj5Var5;
        gj5 gj5Var6 = new gj5("LYRICS", 5);
        j0 = gj5Var6;
        gj5 gj5Var7 = new gj5("SEARCHES", 6);
        k0 = gj5Var7;
        gj5 gj5Var8 = new gj5("RECOGNIZED", 7);
        l0 = gj5Var8;
        gj5[] gj5VarArr = {gj5Var, gj5Var2, gj5Var3, gj5Var4, gj5Var5, gj5Var6, gj5Var7, gj5Var8};
        m0 = gj5VarArr;
        n0 = new dg2(gj5VarArr);
    }

    public static gj5 valueOf(String str) {
        return (gj5) Enum.valueOf(gj5.class, str);
    }

    public static gj5[] values() {
        return (gj5[]) m0.clone();
    }
}
