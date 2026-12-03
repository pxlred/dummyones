package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cl9 {
    public static final cl9 X;
    public static final cl9 Y;
    public static final cl9 Z;
    public static final /* synthetic */ cl9[] h0;

    static {
        cl9 cl9Var = new cl9("JOINED", 0);
        X = cl9Var;
        cl9 cl9Var2 = new cl9("START", 1);
        Y = cl9Var2;
        cl9 cl9Var3 = new cl9("PAGE", 2);
        Z = cl9Var3;
        h0 = new cl9[]{cl9Var, cl9Var2, cl9Var3};
    }

    public static cl9 valueOf(String str) {
        return (cl9) Enum.valueOf(cl9.class, str);
    }

    public static cl9[] values() {
        return (cl9[]) h0.clone();
    }
}
