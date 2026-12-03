package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class iq8 {
    public static final iq8 X;
    public static final iq8 Y;
    public static final iq8 Z;
    public static final /* synthetic */ iq8[] h0;

    static {
        iq8 iq8Var = new iq8("EDIT", 0);
        X = iq8Var;
        iq8 iq8Var2 = new iq8("EXPORTING", 1);
        Y = iq8Var2;
        iq8 iq8Var3 = new iq8("DONE", 2);
        Z = iq8Var3;
        h0 = new iq8[]{iq8Var, iq8Var2, iq8Var3};
    }

    public static iq8 valueOf(String str) {
        return (iq8) Enum.valueOf(iq8.class, str);
    }

    public static iq8[] values() {
        return (iq8[]) h0.clone();
    }
}
