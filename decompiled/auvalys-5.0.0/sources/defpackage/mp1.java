package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mp1 {
    public static final mp1 X;
    public static final mp1 Y;
    public static final mp1 Z;
    public static final mp1 h0;
    public static final /* synthetic */ mp1[] i0;

    static {
        mp1 mp1Var = new mp1("NONE", 0);
        X = mp1Var;
        mp1 mp1Var2 = new mp1("SENDING", 1);
        Y = mp1Var2;
        mp1 mp1Var3 = new mp1("SENT", 2);
        Z = mp1Var3;
        mp1 mp1Var4 = new mp1("FAILED", 3);
        h0 = mp1Var4;
        i0 = new mp1[]{mp1Var, mp1Var2, mp1Var3, mp1Var4};
    }

    public static mp1 valueOf(String str) {
        return (mp1) Enum.valueOf(mp1.class, str);
    }

    public static mp1[] values() {
        return (mp1[]) i0.clone();
    }
}
