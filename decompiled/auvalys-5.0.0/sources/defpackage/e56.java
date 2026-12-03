package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e56 {
    public static final e56 X;
    public static final e56 Y;
    public static final e56 Z;
    public static final /* synthetic */ e56[] h0;

    static {
        e56 e56Var = new e56("AUTO", 0);
        X = e56Var;
        e56 e56Var2 = new e56("TOP", 1);
        Y = e56Var2;
        e56 e56Var3 = new e56("CACHED", 2);
        Z = e56Var3;
        h0 = new e56[]{e56Var, e56Var2, e56Var3};
    }

    public static e56 valueOf(String str) {
        return (e56) Enum.valueOf(e56.class, str);
    }

    public static e56[] values() {
        return (e56[]) h0.clone();
    }
}
