package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n74 {
    public static final n74 X;
    public static final n74 Y;
    public static final n74 Z;
    public static final /* synthetic */ n74[] h0;

    static {
        n74 n74Var = new n74("InMeasureBlock", 0);
        X = n74Var;
        n74 n74Var2 = new n74("InLayoutBlock", 1);
        Y = n74Var2;
        n74 n74Var3 = new n74("NotUsed", 2);
        Z = n74Var3;
        h0 = new n74[]{n74Var, n74Var2, n74Var3};
    }

    public static n74 valueOf(String str) {
        return (n74) Enum.valueOf(n74.class, str);
    }

    public static n74[] values() {
        return (n74[]) h0.clone();
    }
}
