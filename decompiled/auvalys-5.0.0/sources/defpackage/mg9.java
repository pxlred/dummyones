package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mg9 {
    public static final mg9 X;
    public static final mg9 Y;
    public static final mg9 Z;
    public static final mg9 h0;
    public static final /* synthetic */ mg9[] i0;

    static {
        mg9 mg9Var = new mg9("SUCCESSFUL", 0);
        X = mg9Var;
        mg9 mg9Var2 = new mg9("REREGISTER", 1);
        Y = mg9Var2;
        mg9 mg9Var3 = new mg9("CANCELLED", 2);
        Z = mg9Var3;
        mg9 mg9Var4 = new mg9("ALREADY_SELECTED", 3);
        h0 = mg9Var4;
        i0 = new mg9[]{mg9Var, mg9Var2, mg9Var3, mg9Var4};
    }

    public static mg9 valueOf(String str) {
        return (mg9) Enum.valueOf(mg9.class, str);
    }

    public static mg9[] values() {
        return (mg9[]) i0.clone();
    }
}
