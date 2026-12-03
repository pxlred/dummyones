package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sq1 {
    public static final sq1 X;
    public static final sq1 Y;
    public static final sq1 Z;
    public static final /* synthetic */ sq1[] h0;

    static {
        sq1 sq1Var = new sq1("None", 0);
        X = sq1Var;
        sq1 sq1Var2 = new sq1("Cancelled", 1);
        Y = sq1Var2;
        sq1 sq1Var3 = new sq1("Redirected", 2);
        Z = sq1Var3;
        h0 = new sq1[]{sq1Var, sq1Var2, sq1Var3, new sq1("RedirectCancelled", 3)};
    }

    public static sq1 valueOf(String str) {
        return (sq1) Enum.valueOf(sq1.class, str);
    }

    public static sq1[] values() {
        return (sq1[]) h0.clone();
    }
}
