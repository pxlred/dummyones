package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dd4 {
    public static final dd4 X;
    public static final dd4 Y;
    public static final dd4 Z;
    public static final dd4 h0;
    public static final dd4 i0;
    public static final dd4 j0;
    public static final /* synthetic */ dd4[] k0;
    public static final /* synthetic */ dg2 l0;

    static {
        dd4 dd4Var = new dd4("ALL", 0);
        X = dd4Var;
        dd4 dd4Var2 = new dd4("PLAYLISTS", 1);
        Y = dd4Var2;
        dd4 dd4Var3 = new dd4("SONGS", 2);
        Z = dd4Var3;
        dd4 dd4Var4 = new dd4("ALBUMS", 3);
        h0 = dd4Var4;
        dd4 dd4Var5 = new dd4("ARTISTS", 4);
        i0 = dd4Var5;
        dd4 dd4Var6 = new dd4("PODCASTS", 5);
        j0 = dd4Var6;
        dd4[] dd4VarArr = {dd4Var, dd4Var2, dd4Var3, dd4Var4, dd4Var5, dd4Var6};
        k0 = dd4VarArr;
        l0 = new dg2(dd4VarArr);
    }

    public static dd4 valueOf(String str) {
        return (dd4) Enum.valueOf(dd4.class, str);
    }

    public static dd4[] values() {
        return (dd4[]) k0.clone();
    }
}
