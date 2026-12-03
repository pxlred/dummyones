package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dc9 {
    public static final dc9 X;
    public static final dc9 Y;
    public static final dc9 Z;
    public static final /* synthetic */ dc9[] h0;

    static {
        dc9 dc9Var = new dc9("Uninitialized", 0);
        X = dc9Var;
        dc9 dc9Var2 = new dc9("Detached", 1);
        Y = dc9Var2;
        dc9 dc9Var3 = new dc9("Attached", 2);
        Z = dc9Var3;
        h0 = new dc9[]{dc9Var, dc9Var2, dc9Var3};
    }

    public static dc9 valueOf(String str) {
        return (dc9) Enum.valueOf(dc9.class, str);
    }

    public static dc9[] values() {
        return (dc9[]) h0.clone();
    }
}
