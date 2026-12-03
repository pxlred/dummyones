package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jd3 {
    public static final jd3 X;
    public static final jd3 Y;
    public static final jd3 Z;
    public static final /* synthetic */ jd3[] h0;

    static {
        jd3 jd3Var = new jd3("FIRST", 0);
        X = jd3Var;
        jd3 jd3Var2 = new jd3("PULL", 1);
        Y = jd3Var2;
        jd3 jd3Var3 = new jd3("SILENT", 2);
        Z = jd3Var3;
        h0 = new jd3[]{jd3Var, jd3Var2, jd3Var3};
    }

    public static jd3 valueOf(String str) {
        return (jd3) Enum.valueOf(jd3.class, str);
    }

    public static jd3[] values() {
        return (jd3[]) h0.clone();
    }
}
