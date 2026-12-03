package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ca8 {
    public static final ca8 X;
    public static final ca8 Y;
    public static final ca8 Z;
    public static final ca8 h0;
    public static final /* synthetic */ ca8[] i0;

    static {
        ca8 ca8Var = new ca8("AVAILABLE", 0);
        X = ca8Var;
        ca8 ca8Var2 = new ca8("TAKEN", 1);
        Y = ca8Var2;
        ca8 ca8Var3 = new ca8("RESERVED", 2);
        Z = ca8Var3;
        ca8 ca8Var4 = new ca8("INVALID", 3);
        h0 = ca8Var4;
        i0 = new ca8[]{ca8Var, ca8Var2, ca8Var3, ca8Var4};
    }

    public static ca8 valueOf(String str) {
        return (ca8) Enum.valueOf(ca8.class, str);
    }

    public static ca8[] values() {
        return (ca8[]) i0.clone();
    }
}
