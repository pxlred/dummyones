package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bn0 {
    public static final bn0 X;
    public static final bn0 Y;
    public static final bn0 Z;
    public static final bn0 h0;
    public static final bn0 i0;
    public static final bn0 j0;
    public static final /* synthetic */ bn0[] k0;

    static {
        bn0 bn0Var = new bn0("UNKNOWN", 0);
        X = bn0Var;
        bn0 bn0Var2 = new bn0("INACTIVE", 1);
        Y = bn0Var2;
        bn0 bn0Var3 = new bn0("SEARCHING", 2);
        Z = bn0Var3;
        bn0 bn0Var4 = new bn0("FLASH_REQUIRED", 3);
        h0 = bn0Var4;
        bn0 bn0Var5 = new bn0("CONVERGED", 4);
        i0 = bn0Var5;
        bn0 bn0Var6 = new bn0("LOCKED", 5);
        j0 = bn0Var6;
        k0 = new bn0[]{bn0Var, bn0Var2, bn0Var3, bn0Var4, bn0Var5, bn0Var6};
    }

    public static bn0 valueOf(String str) {
        return (bn0) Enum.valueOf(bn0.class, str);
    }

    public static bn0[] values() {
        return (bn0[]) k0.clone();
    }
}
