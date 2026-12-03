package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class s62 {
    public static final s62 X;
    public static final s62 Y;
    public static final s62 Z;
    public static final s62 h0;
    public static final s62 i0;
    public static final s62 j0;
    public static final /* synthetic */ s62[] k0;

    static {
        s62 s62Var = new s62("NETWORK", 0);
        X = s62Var;
        s62 s62Var2 = new s62("BUSY", 1);
        Y = s62Var2;
        s62 s62Var3 = new s62("RATE_LIMITED", 2);
        Z = s62Var3;
        s62 s62Var4 = new s62("SPACE", 3);
        h0 = s62Var4;
        s62 s62Var5 = new s62("GONE", 4);
        i0 = s62Var5;
        s62 s62Var6 = new s62("SERVER", 5);
        j0 = s62Var6;
        k0 = new s62[]{s62Var, s62Var2, s62Var3, s62Var4, s62Var5, s62Var6};
    }

    public static s62 valueOf(String str) {
        return (s62) Enum.valueOf(s62.class, str);
    }

    public static s62[] values() {
        return (s62[]) k0.clone();
    }
}
