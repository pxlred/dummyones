package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class f50 {
    public static final f50 X;
    public static final f50 Y;
    public static final f50 Z;
    public static final /* synthetic */ f50[] h0;

    static {
        f50 f50Var = new f50("WELCOME", 0);
        X = f50Var;
        f50 f50Var2 = new f50("GATE", 1);
        Y = f50Var2;
        f50 f50Var3 = new f50("OTHER", 2);
        Z = f50Var3;
        h0 = new f50[]{f50Var, f50Var2, f50Var3};
    }

    public static f50 valueOf(String str) {
        return (f50) Enum.valueOf(f50.class, str);
    }

    public static f50[] values() {
        return (f50[]) h0.clone();
    }
}
