package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m43 {
    public static final m43 X;
    public static final m43 Y;
    public static final m43 Z;
    public static final m43 h0;
    public static final /* synthetic */ m43[] i0;

    static {
        m43 m43Var = new m43("BAR", 0);
        X = m43Var;
        m43 m43Var2 = new m43("MINI", 1);
        Y = m43Var2;
        m43 m43Var3 = new m43("CONTROL", 2);
        Z = m43Var3;
        m43 m43Var4 = new m43("PUCK", 3);
        h0 = m43Var4;
        i0 = new m43[]{m43Var, m43Var2, m43Var3, m43Var4};
    }

    public static m43 valueOf(String str) {
        return (m43) Enum.valueOf(m43.class, str);
    }

    public static m43[] values() {
        return (m43[]) i0.clone();
    }
}
