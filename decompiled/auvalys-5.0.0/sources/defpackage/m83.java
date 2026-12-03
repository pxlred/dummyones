package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m83 {
    public static final m83 X;
    public static final m83 Y;
    public static final m83 Z;
    public static final /* synthetic */ m83[] h0;

    static {
        m83 m83Var = new m83("Cursor", 0);
        X = m83Var;
        m83 m83Var2 = new m83("SelectionStart", 1);
        Y = m83Var2;
        m83 m83Var3 = new m83("SelectionEnd", 2);
        Z = m83Var3;
        h0 = new m83[]{m83Var, m83Var2, m83Var3};
    }

    public static m83 valueOf(String str) {
        return (m83) Enum.valueOf(m83.class, str);
    }

    public static m83[] values() {
        return (m83[]) h0.clone();
    }
}
