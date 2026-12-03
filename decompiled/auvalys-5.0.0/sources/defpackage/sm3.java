package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sm3 {
    public static final sm3 X;
    public static final sm3 Y;
    public static final /* synthetic */ sm3[] Z;

    static {
        sm3 sm3Var = new sm3("EXTERNAL", 0);
        X = sm3Var;
        sm3 sm3Var2 = new sm3("EMBEDDED", 1);
        Y = sm3Var2;
        Z = new sm3[]{sm3Var, sm3Var2};
    }

    public static sm3 valueOf(String str) {
        return (sm3) Enum.valueOf(sm3.class, str);
    }

    public static sm3[] values() {
        return (sm3[]) Z.clone();
    }
}
