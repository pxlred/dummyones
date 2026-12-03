package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p12 {
    public static final p12 X;
    public static final p12 Y;
    public static final p12 Z;
    public static final p12 h0;
    public static final p12 i0;
    public static final /* synthetic */ p12[] j0;
    public static final /* synthetic */ dg2 k0;

    static {
        p12 p12Var = new p12("ALL", 0);
        X = p12Var;
        p12 p12Var2 = new p12("SONGS", 1);
        Y = p12Var2;
        p12 p12Var3 = new p12("ALBUMS", 2);
        Z = p12Var3;
        p12 p12Var4 = new p12("ARTISTS", 3);
        h0 = p12Var4;
        p12 p12Var5 = new p12("PLAYLISTS", 4);
        i0 = p12Var5;
        p12[] p12VarArr = {p12Var, p12Var2, p12Var3, p12Var4, p12Var5};
        j0 = p12VarArr;
        k0 = new dg2(p12VarArr);
    }

    public static p12 valueOf(String str) {
        return (p12) Enum.valueOf(p12.class, str);
    }

    public static p12[] values() {
        return (p12[]) j0.clone();
    }
}
