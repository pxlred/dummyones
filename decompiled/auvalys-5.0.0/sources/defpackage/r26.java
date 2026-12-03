package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r26 {
    public static final r26 X;
    public static final r26 Y;
    public static final r26 Z;
    public static final r26 h0;
    public static final r26 i0;
    public static final /* synthetic */ r26[] j0;

    static {
        r26 r26Var = new r26("ID", 0);
        X = r26Var;
        r26 r26Var2 = new r26("KR", 1);
        Y = r26Var2;
        r26 r26Var3 = new r26("JP", 2);
        Z = r26Var3;
        r26 r26Var4 = new r26("OTHER", 3);
        h0 = r26Var4;
        r26 r26Var5 = new r26("UNKNOWN", 4);
        i0 = r26Var5;
        j0 = new r26[]{r26Var, r26Var2, r26Var3, r26Var4, r26Var5};
    }

    public static r26 valueOf(String str) {
        return (r26) Enum.valueOf(r26.class, str);
    }

    public static r26[] values() {
        return (r26[]) j0.clone();
    }
}
