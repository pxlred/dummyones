package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xe9 {
    public static final xe9 X;
    public static final xe9 Y;
    public static final xe9 Z;
    public static final xe9 h0;
    public static final /* synthetic */ xe9[] i0;

    static {
        xe9 xe9Var = new xe9("GOOGLE", 0);
        X = xe9Var;
        xe9 xe9Var2 = new xe9("OPENAI", 1);
        Y = xe9Var2;
        xe9 xe9Var3 = new xe9("ANTHROPIC", 2);
        Z = xe9Var3;
        xe9 xe9Var4 = new xe9("DEEPL", 3);
        h0 = xe9Var4;
        i0 = new xe9[]{xe9Var, xe9Var2, xe9Var3, xe9Var4};
    }

    public static xe9 valueOf(String str) {
        return (xe9) Enum.valueOf(xe9.class, str);
    }

    public static xe9[] values() {
        return (xe9[]) i0.clone();
    }
}
