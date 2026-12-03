package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n17 {
    public static final n17 X;
    public static final n17 Y;
    public static final n17 Z;
    public static final n17 h0;
    public static final /* synthetic */ n17[] i0;

    static {
        n17 n17Var = new n17("YOUTUBE", 0);
        X = n17Var;
        n17 n17Var2 = new n17("DOWNLOAD", 1);
        Y = n17Var2;
        n17 n17Var3 = new n17("PHONE", 2);
        Z = n17Var3;
        n17 n17Var4 = new n17("AUVALYS", 3);
        h0 = n17Var4;
        i0 = new n17[]{n17Var, n17Var2, n17Var3, n17Var4};
    }

    public static n17 valueOf(String str) {
        return (n17) Enum.valueOf(n17.class, str);
    }

    public static n17[] values() {
        return (n17[]) i0.clone();
    }
}
