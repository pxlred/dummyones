package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d00 {
    public static final d00 X;
    public static final /* synthetic */ d00[] Y;

    static {
        d00 d00Var = new d00("AUTO", 0);
        X = d00Var;
        Y = new d00[]{d00Var, new d00("HIGH", 1), new d00("LOW", 2)};
    }

    public static d00 valueOf(String str) {
        return (d00) Enum.valueOf(d00.class, str);
    }

    public static d00[] values() {
        return (d00[]) Y.clone();
    }
}
