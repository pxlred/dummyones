package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eu7 {
    public static final eu7 X;
    public static final eu7 Y;
    public static final /* synthetic */ eu7[] Z;

    static {
        eu7 eu7Var = new eu7("EditableText", 0);
        X = eu7Var;
        eu7 eu7Var2 = new eu7("StaticText", 1);
        Y = eu7Var2;
        Z = new eu7[]{eu7Var, eu7Var2};
    }

    public static eu7 valueOf(String str) {
        return (eu7) Enum.valueOf(eu7.class, str);
    }

    public static eu7[] values() {
        return (eu7[]) Z.clone();
    }
}
