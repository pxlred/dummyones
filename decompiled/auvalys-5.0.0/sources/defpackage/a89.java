package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a89 {
    public static final z79 Companion;
    public static final g84 X;
    public static final a89 Y;
    public static final a89 Z;
    public static final a89 h0;
    public static final a89 i0;
    public static final a89 j0;
    public static final /* synthetic */ a89[] k0;

    static {
        a89 a89Var = new a89("CLEAN", 0);
        Y = a89Var;
        a89 a89Var2 = new a89("BOLD", 1);
        Z = a89Var2;
        a89 a89Var3 = new a89("SERIF", 2);
        h0 = a89Var3;
        a89 a89Var4 = new a89("HIGHLIGHT", 3);
        i0 = a89Var4;
        a89 a89Var5 = new a89("OUTLINE", 4);
        j0 = a89Var5;
        k0 = new a89[]{a89Var, a89Var2, a89Var3, a89Var4, a89Var5};
        Companion = new z79();
        X = q42.I(fc4.X, new f79((byte) 2));
    }

    public static a89 valueOf(String str) {
        return (a89) Enum.valueOf(a89.class, str);
    }

    public static a89[] values() {
        return (a89[]) k0.clone();
    }
}
