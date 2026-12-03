package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gz6 {
    public static final gz6 X;
    public static final gz6 Y;
    public static final gz6 Z;
    public static final /* synthetic */ gz6[] h0;

    static {
        gz6 gz6Var = new gz6("PASS_THROUGH", 0);
        X = gz6Var;
        gz6 gz6Var2 = new gz6("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
        Y = gz6Var2;
        gz6 gz6Var3 = new gz6("DISCARDING", 2);
        Z = gz6Var3;
        h0 = new gz6[]{gz6Var, gz6Var2, gz6Var3};
    }

    public static gz6 valueOf(String str) {
        return (gz6) Enum.valueOf(gz6.class, str);
    }

    public static gz6[] values() {
        return (gz6[]) h0.clone();
    }
}
