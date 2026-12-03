package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rj5 {
    public static final rj5 X;
    public static final rj5 Y;
    public static final rj5 Z;
    public static final rj5 h0;
    public static final rj5 i0;
    public static final rj5 j0;
    public static final rj5 k0;
    public static final rj5 l0;
    public static final /* synthetic */ rj5[] m0;

    static {
        rj5 rj5Var = new rj5("PREPARING", 0);
        X = rj5Var;
        rj5 rj5Var2 = new rj5("SONGS", 1);
        Y = rj5Var2;
        rj5 rj5Var3 = new rj5("PLAYLISTS", 2);
        Z = rj5Var3;
        rj5 rj5Var4 = new rj5("SAVED", 3);
        h0 = rj5Var4;
        rj5 rj5Var5 = new rj5("HISTORY", 4);
        i0 = rj5Var5;
        rj5 rj5Var6 = new rj5("LYRICS", 5);
        j0 = rj5Var6;
        rj5 rj5Var7 = new rj5("SEARCHES", 6);
        k0 = rj5Var7;
        rj5 rj5Var8 = new rj5("RECOGNIZED", 7);
        l0 = rj5Var8;
        m0 = new rj5[]{rj5Var, rj5Var2, rj5Var3, rj5Var4, rj5Var5, rj5Var6, rj5Var7, rj5Var8};
    }

    public static rj5 valueOf(String str) {
        return (rj5) Enum.valueOf(rj5.class, str);
    }

    public static rj5[] values() {
        return (rj5[]) m0.clone();
    }
}
