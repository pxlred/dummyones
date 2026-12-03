package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ld6 {
    public static final ld6 X;
    public static final ld6 Y;
    public static final ld6 Z;
    public static final ld6 h0;
    public static final ld6 i0;
    public static final ld6 j0;
    public static final /* synthetic */ ld6[] k0;
    public static final /* synthetic */ dg2 l0;

    static {
        ld6 ld6Var = new ld6("COVER_EQ", 0);
        X = ld6Var;
        ld6 ld6Var2 = new ld6("COVER", 1);
        Y = ld6Var2;
        ld6 ld6Var3 = new ld6("EQ", 2);
        Z = ld6Var3;
        ld6 ld6Var4 = new ld6("COVER_TITLE", 3);
        h0 = ld6Var4;
        ld6 ld6Var5 = new ld6("COVER_LYRIC", 4);
        i0 = ld6Var5;
        ld6 ld6Var6 = new ld6("LYRIC", 5);
        j0 = ld6Var6;
        ld6[] ld6VarArr = {ld6Var, ld6Var2, ld6Var3, ld6Var4, ld6Var5, ld6Var6};
        k0 = ld6VarArr;
        l0 = new dg2(ld6VarArr);
    }

    public static ld6 valueOf(String str) {
        return (ld6) Enum.valueOf(ld6.class, str);
    }

    public static ld6[] values() {
        return (ld6[]) k0.clone();
    }
}
