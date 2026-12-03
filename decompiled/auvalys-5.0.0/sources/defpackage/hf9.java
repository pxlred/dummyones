package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hf9 {
    public static final hf9 X;
    public static final hf9 Y;
    public static final hf9 Z;
    public static final /* synthetic */ hf9[] h0;

    static {
        hf9 hf9Var = new hf9("RUNNING", 0);
        X = hf9Var;
        hf9 hf9Var2 = new hf9("DONE", 1);
        Y = hf9Var2;
        hf9 hf9Var3 = new hf9("FAILED", 2);
        Z = hf9Var3;
        h0 = new hf9[]{hf9Var, hf9Var2, hf9Var3};
    }

    public static hf9 valueOf(String str) {
        return (hf9) Enum.valueOf(hf9.class, str);
    }

    public static hf9[] values() {
        return (hf9[]) h0.clone();
    }
}
