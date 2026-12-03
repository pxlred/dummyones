package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll8 {
    public static final ll8 X;
    public static final ll8 Y;
    public static final ll8 Z;
    public static final /* synthetic */ ll8[] h0;

    static {
        ll8 ll8Var = new ll8("KEEP", 0);
        X = ll8Var;
        ll8 ll8Var2 = new ll8("COLOUR", 1);
        Y = ll8Var2;
        ll8 ll8Var3 = new ll8("PERSON", 2);
        Z = ll8Var3;
        h0 = new ll8[]{ll8Var, ll8Var2, ll8Var3};
    }

    public static ll8 valueOf(String str) {
        return (ll8) Enum.valueOf(ll8.class, str);
    }

    public static ll8[] values() {
        return (ll8[]) h0.clone();
    }
}
