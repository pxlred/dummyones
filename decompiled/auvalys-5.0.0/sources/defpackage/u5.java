package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u5 {
    public static final u5 X;
    public static final u5 Y;
    public static final /* synthetic */ u5[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        u5 u5Var = new u5("PLAYLISTS", 0);
        X = u5Var;
        u5 u5Var2 = new u5("ALBUMS", 1);
        u5 u5Var3 = new u5("ARTISTS", 2);
        u5 u5Var4 = new u5("PODCASTS", 3);
        Y = u5Var4;
        u5[] u5VarArr = {u5Var, u5Var2, u5Var3, u5Var4};
        Z = u5VarArr;
        h0 = new dg2(u5VarArr);
    }

    public static u5 valueOf(String str) {
        return (u5) Enum.valueOf(u5.class, str);
    }

    public static u5[] values() {
        return (u5[]) Z.clone();
    }
}
