package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d88 {
    public static final d88 X;
    public static final /* synthetic */ d88[] Y;

    static {
        d88 d88Var = new d88("Short", 0);
        X = d88Var;
        Y = new d88[]{d88Var, new d88("Long", 1), new d88("Indefinite", 2)};
    }

    public static d88 valueOf(String str) {
        return (d88) Enum.valueOf(d88.class, str);
    }

    public static d88[] values() {
        return (d88[]) Y.clone();
    }
}
