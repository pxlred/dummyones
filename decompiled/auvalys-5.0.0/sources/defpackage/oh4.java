package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oh4 {
    public static final oh4 X;
    public static final oh4 Y;
    public static final oh4 Z;
    public static final oh4 h0;
    public static final oh4 i0;
    public static final /* synthetic */ oh4[] j0;

    static {
        oh4 oh4Var = new oh4("DESTROYED", 0);
        X = oh4Var;
        oh4 oh4Var2 = new oh4("INITIALIZED", 1);
        Y = oh4Var2;
        oh4 oh4Var3 = new oh4("CREATED", 2);
        Z = oh4Var3;
        oh4 oh4Var4 = new oh4("STARTED", 3);
        h0 = oh4Var4;
        oh4 oh4Var5 = new oh4("RESUMED", 4);
        i0 = oh4Var5;
        j0 = new oh4[]{oh4Var, oh4Var2, oh4Var3, oh4Var4, oh4Var5};
    }

    public static oh4 valueOf(String str) {
        return (oh4) Enum.valueOf(oh4.class, str);
    }

    public static oh4[] values() {
        return (oh4[]) j0.clone();
    }
}
