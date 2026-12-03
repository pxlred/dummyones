package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class r69 {
    public static final r69 X;
    public static final r69 Y;
    public static final r69 Z;
    public static final r69 h0;
    public static final /* synthetic */ r69[] i0;

    static {
        r69 r69Var = new r69("StartInput", 0);
        X = r69Var;
        r69 r69Var2 = new r69("StopInput", 1);
        Y = r69Var2;
        r69 r69Var3 = new r69("ShowKeyboard", 2);
        Z = r69Var3;
        r69 r69Var4 = new r69("HideKeyboard", 3);
        h0 = r69Var4;
        i0 = new r69[]{r69Var, r69Var2, r69Var3, r69Var4};
    }

    public static r69 valueOf(String str) {
        return (r69) Enum.valueOf(r69.class, str);
    }

    public static r69[] values() {
        return (r69[]) i0.clone();
    }
}
