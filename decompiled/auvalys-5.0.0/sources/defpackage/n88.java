package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n88 {
    public static final n88 X;
    public static final /* synthetic */ n88[] Y;

    static {
        n88 n88Var = new n88("Dismissed", 0);
        X = n88Var;
        Y = new n88[]{n88Var, new n88("ActionPerformed", 1)};
    }

    public static n88 valueOf(String str) {
        return (n88) Enum.valueOf(n88.class, str);
    }

    public static n88[] values() {
        return (n88[]) Y.clone();
    }
}
