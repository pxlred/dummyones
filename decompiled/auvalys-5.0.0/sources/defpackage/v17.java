package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class v17 {
    public static final v17 X;
    public static final v17 Y;
    public static final v17 Z;
    public static final /* synthetic */ v17[] h0;

    static {
        v17 v17Var = new v17("RED", 0);
        X = v17Var;
        v17 v17Var2 = new v17("GREEN", 1);
        Y = v17Var2;
        v17 v17Var3 = new v17("BLUE", 2);
        Z = v17Var3;
        h0 = new v17[]{v17Var, v17Var2, v17Var3};
    }

    public static v17 valueOf(String str) {
        return (v17) Enum.valueOf(v17.class, str);
    }

    public static v17[] values() {
        return (v17[]) h0.clone();
    }
}
