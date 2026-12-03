package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class il8 {
    public static final il8 X;
    public static final il8 Y;
    public static final il8 Z;
    public static final /* synthetic */ il8[] h0;

    /* JADX INFO: Fake field, exist only in values array */
    il8 EF0;

    static {
        il8 il8Var = new il8("Unknown", 0);
        il8 il8Var2 = new il8("Fixed", 1);
        X = il8Var2;
        il8 il8Var3 = new il8("NotApplicable", 2);
        Y = il8Var3;
        il8 il8Var4 = new il8("NotFixed", 3);
        Z = il8Var4;
        h0 = new il8[]{il8Var, il8Var2, il8Var3, il8Var4};
    }

    public static il8 valueOf(String str) {
        return (il8) Enum.valueOf(il8.class, str);
    }

    public static il8[] values() {
        return (il8[]) h0.clone();
    }
}
