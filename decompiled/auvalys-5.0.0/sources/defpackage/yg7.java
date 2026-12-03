package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yg7 {
    public static final yg7 X;
    public static final yg7 Y;
    public static final yg7 Z;
    public static final yg7 h0;
    public static final yg7 i0;
    public static final yg7 j0;
    public static final yg7 k0;
    public static final yg7 l0;
    public static final /* synthetic */ yg7[] m0;
    public static final /* synthetic */ dg2 n0;

    static {
        yg7 yg7Var = new yg7("SONGS", 0);
        X = yg7Var;
        yg7 yg7Var2 = new yg7("VIDEOS", 1);
        Y = yg7Var2;
        yg7 yg7Var3 = new yg7("ALBUMS", 2);
        Z = yg7Var3;
        yg7 yg7Var4 = new yg7("ARTISTS", 3);
        h0 = yg7Var4;
        yg7 yg7Var5 = new yg7("PLAYLISTS", 4);
        i0 = yg7Var5;
        yg7 yg7Var6 = new yg7("PODCASTS", 5);
        j0 = yg7Var6;
        yg7 yg7Var7 = new yg7("EPISODES", 6);
        k0 = yg7Var7;
        yg7 yg7Var8 = new yg7("PROFILES", 7);
        l0 = yg7Var8;
        yg7[] yg7VarArr = {yg7Var, yg7Var2, yg7Var3, yg7Var4, yg7Var5, yg7Var6, yg7Var7, yg7Var8};
        m0 = yg7VarArr;
        n0 = new dg2(yg7VarArr);
    }

    public static yg7 valueOf(String str) {
        return (yg7) Enum.valueOf(yg7.class, str);
    }

    public static yg7[] values() {
        return (yg7[]) m0.clone();
    }
}
