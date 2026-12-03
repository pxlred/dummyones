package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yb2 {
    public static final ww1 X;
    public static final yb2 Y;
    public static final yb2 Z;
    public static final yb2 h0;
    public static final /* synthetic */ yb2[] i0;

    static {
        yb2 yb2Var = new yb2("PHONE", 0);
        Z = yb2Var;
        yb2 yb2Var2 = new yb2("WATCH", 1);
        h0 = yb2Var2;
        i0 = new yb2[]{yb2Var, yb2Var2};
        X = new ww1();
        Y = yb2Var;
    }

    public static yb2 valueOf(String str) {
        return (yb2) Enum.valueOf(yb2.class, str);
    }

    public static yb2[] values() {
        return (yb2[]) i0.clone();
    }
}
