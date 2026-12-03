package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bz0 {
    public static final bz0 X;
    public static final bz0 Y;
    public static final /* synthetic */ bz0[] Z;

    static {
        bz0 bz0Var = new bz0("NOT_CACHED", 0);
        X = bz0Var;
        bz0 bz0Var2 = new bz0("NO_CACHE", 1);
        Y = bz0Var2;
        Z = new bz0[]{bz0Var, bz0Var2};
    }

    public static bz0 valueOf(String str) {
        return (bz0) Enum.valueOf(bz0.class, str);
    }

    public static bz0[] values() {
        return (bz0[]) Z.clone();
    }
}
