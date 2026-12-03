package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m91 {
    public static final zh0 X;
    public static final m91 Y;
    public static final m91 Z;
    public static final m91 h0;
    public static final /* synthetic */ m91[] i0;

    static {
        m91 m91Var = new m91("SPEC_2021", 0);
        Z = m91Var;
        m91 m91Var2 = new m91("SPEC_2025", 1);
        h0 = m91Var2;
        i0 = new m91[]{m91Var, m91Var2};
        X = new zh0((byte) 10);
        Y = m91Var;
    }

    public static m91 valueOf(String str) {
        return (m91) Enum.valueOf(m91.class, str);
    }

    public static m91[] values() {
        return (m91[]) i0.clone();
    }
}
