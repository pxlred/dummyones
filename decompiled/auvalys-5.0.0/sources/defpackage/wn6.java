package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wn6 {
    public static final wn6 X;
    public static final wn6 Y;
    public static final wn6 Z;
    public static final /* synthetic */ wn6[] h0;

    static {
        wn6 wn6Var = new wn6("Unknown", 0);
        X = wn6Var;
        wn6 wn6Var2 = new wn6("Dispatching", 1);
        Y = wn6Var2;
        wn6 wn6Var3 = new wn6("NotDispatching", 2);
        Z = wn6Var3;
        h0 = new wn6[]{wn6Var, wn6Var2, wn6Var3};
    }

    public static wn6 valueOf(String str) {
        return (wn6) Enum.valueOf(wn6.class, str);
    }

    public static wn6[] values() {
        return (wn6[]) h0.clone();
    }
}
