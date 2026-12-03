package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u86 {
    public static final u86 X;
    public static final /* synthetic */ u86[] Y;

    static {
        u86 u86Var = new u86("CounterClockwise", 0);
        X = u86Var;
        Y = new u86[]{u86Var, new u86("Clockwise", 1)};
    }

    public static u86 valueOf(String str) {
        return (u86) Enum.valueOf(u86.class, str);
    }

    public static u86[] values() {
        return (u86[]) Y.clone();
    }
}
