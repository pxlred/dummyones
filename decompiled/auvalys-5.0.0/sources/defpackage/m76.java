package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m76 {
    public static final m76 X;
    public static final m76 Y;
    public static final /* synthetic */ m76[] Z;

    static {
        m76 m76Var = new m76("TonalSpot", 0);
        X = m76Var;
        m76 m76Var2 = new m76("Neutral", 1);
        m76 m76Var3 = new m76("Vibrant", 2);
        m76 m76Var4 = new m76("Expressive", 3);
        Y = m76Var4;
        Z = new m76[]{m76Var, m76Var2, m76Var3, m76Var4, new m76("Rainbow", 4), new m76("FruitSalad", 5), new m76("Monochrome", 6), new m76("Fidelity", 7), new m76("Content", 8)};
    }

    public static m76 valueOf(String str) {
        return (m76) Enum.valueOf(m76.class, str);
    }

    public static m76[] values() {
        return (m76[]) Z.clone();
    }
}
