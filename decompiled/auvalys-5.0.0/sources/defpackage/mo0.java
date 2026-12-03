package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mo0 {
    public static final mo0 X;
    public static final /* synthetic */ mo0[] Y;

    static {
        mo0 mo0Var = new mo0("AT_LEAST", 0);
        X = mo0Var;
        Y = new mo0[]{mo0Var, new mo0("EXACT", 1)};
    }

    public static mo0 valueOf(String str) {
        return (mo0) Enum.valueOf(mo0.class, str);
    }

    public static mo0[] values() {
        return (mo0[]) Y.clone();
    }
}
