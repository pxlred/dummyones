package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class c32 {
    public static final c32 X;
    public static final c32 Y;
    public static final c32 Z;
    public static final /* synthetic */ c32[] h0;

    static {
        c32 c32Var = new c32("BEFORE", 0);
        X = c32Var;
        c32 c32Var2 = new c32("ON", 1);
        Y = c32Var2;
        c32 c32Var3 = new c32("AFTER", 2);
        Z = c32Var3;
        h0 = new c32[]{c32Var, c32Var2, c32Var3};
    }

    public static c32 valueOf(String str) {
        return (c32) Enum.valueOf(c32.class, str);
    }

    public static c32[] values() {
        return (c32[]) h0.clone();
    }
}
