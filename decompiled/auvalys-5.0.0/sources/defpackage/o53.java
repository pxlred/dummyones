package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o53 {
    public static final n53 Companion;
    public static final g84 X;
    public static final o53 Y;
    public static final o53 Z;
    public static final o53 h0;
    public static final o53 i0;
    public static final o53 j0;
    public static final /* synthetic */ o53[] k0;

    static {
        o53 o53Var = new o53("ORIGINAL", 0);
        Y = o53Var;
        o53 o53Var2 = new o53("WARM", 1);
        Z = o53Var2;
        o53 o53Var3 = new o53("COOL", 2);
        h0 = o53Var3;
        o53 o53Var4 = new o53("NEON", 3);
        i0 = o53Var4;
        o53 o53Var5 = new o53("FILM", 4);
        j0 = o53Var5;
        k0 = new o53[]{o53Var, o53Var2, o53Var3, o53Var4, o53Var5};
        Companion = new n53();
        X = q42.I(fc4.X, new dh2((byte) 20));
    }

    public static o53 valueOf(String str) {
        return (o53) Enum.valueOf(o53.class, str);
    }

    public static o53[] values() {
        return (o53[]) k0.clone();
    }
}
