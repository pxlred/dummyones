package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m87 {
    public static final m87 Z;
    public static final m87 h0;
    public static final m87 i0;
    public static final m87 j0;
    public static final m87 k0;
    public static final m87 l0;
    public static final /* synthetic */ m87[] m0;
    public static final /* synthetic */ dg2 n0;
    public final float X;
    public final float Y;

    static {
        m87 m87Var = new m87("GRAPHITE", 0, 214.0f, 214.0f, 0.0f, 0.0f, 0.0f);
        Z = m87Var;
        m87 m87Var2 = new m87("OXBLOOD", 1, 346.0f, 368.0f, 8.0f, 16.0f, 14.0f);
        h0 = m87Var2;
        m87 m87Var3 = new m87("AMBER", 2, 22.0f, 38.0f, -6.0f, 6.0f, 6.0f);
        i0 = m87Var3;
        m87 m87Var4 = new m87("FOREST", 3, 104.0f, 158.0f, 12.0f, 0.0f, 0.0f);
        j0 = m87Var4;
        m87 m87Var5 = new m87("PETROL", 4, 172.0f, 192.0f, 8.0f, 0.0f, 0.0f);
        k0 = m87Var5;
        m87 m87Var6 = new m87("NAVY", 5, 204.0f, 220.0f, -10.0f, -8.0f, 0.0f);
        l0 = m87Var6;
        m87[] m87VarArr = {m87Var, m87Var2, m87Var3, m87Var4, m87Var5, m87Var6};
        m0 = m87VarArr;
        n0 = new dg2(m87VarArr);
    }

    public m87(String str, int i, float f, float f2, float f3, float f4, float f5) {
        this.X = f;
        this.Y = f2;
    }

    public static m87 valueOf(String str) {
        return (m87) Enum.valueOf(m87.class, str);
    }

    public static m87[] values() {
        return (m87[]) m0.clone();
    }
}
