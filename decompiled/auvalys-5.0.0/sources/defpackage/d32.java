package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d32 {
    public static final d32 X;
    public static final d32 Y;
    public static final d32 Z;
    public static final /* synthetic */ d32[] h0;

    static {
        d32 d32Var = new d32("Vertical", 0);
        X = d32Var;
        d32 d32Var2 = new d32("Horizontal", 1);
        Y = d32Var2;
        d32 d32Var3 = new d32("Both", 2);
        Z = d32Var3;
        h0 = new d32[]{d32Var, d32Var2, d32Var3};
    }

    public static d32 valueOf(String str) {
        return (d32) Enum.valueOf(d32.class, str);
    }

    public static d32[] values() {
        return (d32[]) h0.clone();
    }
}
