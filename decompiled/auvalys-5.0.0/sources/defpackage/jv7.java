package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jv7 {
    public static final jv7 X;
    public static final jv7 Y;
    public static final jv7 Z;
    public static final jv7 h0;
    public static final jv7 i0;
    public static final /* synthetic */ jv7[] j0;

    static {
        jv7 jv7Var = new jv7("STORED", 0);
        X = jv7Var;
        jv7 jv7Var2 = new jv7("CACHE", 1);
        Y = jv7Var2;
        jv7 jv7Var3 = new jv7("UPLOADS", 2);
        Z = jv7Var3;
        jv7 jv7Var4 = new jv7("HISTORY", 3);
        h0 = jv7Var4;
        jv7 jv7Var5 = new jv7("QUEUE", 4);
        i0 = jv7Var5;
        j0 = new jv7[]{jv7Var, jv7Var2, jv7Var3, jv7Var4, jv7Var5};
    }

    public static jv7 valueOf(String str) {
        return (jv7) Enum.valueOf(jv7.class, str);
    }

    public static jv7[] values() {
        return (jv7[]) j0.clone();
    }
}
