package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vr9 {
    public static final vr9 X;
    public static final vr9 Y;
    public static final vr9 Z;
    public static final /* synthetic */ vr9[] h0;

    static {
        vr9 vr9Var = new vr9("SEARCHING", 0);
        X = vr9Var;
        vr9 vr9Var2 = new vr9("FOUND", 1);
        Y = vr9Var2;
        vr9 vr9Var3 = new vr9("NONE", 2);
        Z = vr9Var3;
        h0 = new vr9[]{vr9Var, vr9Var2, vr9Var3};
    }

    public static vr9 valueOf(String str) {
        return (vr9) Enum.valueOf(vr9.class, str);
    }

    public static vr9[] values() {
        return (vr9[]) h0.clone();
    }
}
