package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nf9 {
    public static final nf9 X;
    public static final nf9 Y;
    public static final nf9 Z;
    public static final /* synthetic */ nf9[] h0;

    static {
        nf9 nf9Var = new nf9("ContinueTraversal", 0);
        X = nf9Var;
        nf9 nf9Var2 = new nf9("SkipSubtreeAndContinueTraversal", 1);
        Y = nf9Var2;
        nf9 nf9Var3 = new nf9("CancelTraversal", 2);
        Z = nf9Var3;
        h0 = new nf9[]{nf9Var, nf9Var2, nf9Var3};
    }

    public static nf9 valueOf(String str) {
        return (nf9) Enum.valueOf(nf9.class, str);
    }

    public static nf9[] values() {
        return (nf9[]) h0.clone();
    }
}
