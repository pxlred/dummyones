package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ll7 {
    public static final ll7 X;
    public static final ll7 Y;
    public static final ll7 Z;
    public static final /* synthetic */ ll7[] h0;

    static {
        ll7 ll7Var = new ll7("NORMAL", 0);
        X = ll7Var;
        ll7 ll7Var2 = new ll7("ACTIVE", 1);
        Y = ll7Var2;
        ll7 ll7Var3 = new ll7("SELECTED", 2);
        Z = ll7Var3;
        h0 = new ll7[]{ll7Var, ll7Var2, ll7Var3};
    }

    public static ll7 valueOf(String str) {
        return (ll7) Enum.valueOf(ll7.class, str);
    }

    public static ll7[] values() {
        return (ll7[]) h0.clone();
    }
}
