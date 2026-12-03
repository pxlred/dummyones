package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class b74 {
    public static final b74 X;
    public static final b74 Y;
    public static final /* synthetic */ b74[] Z;

    static {
        b74 b74Var = new b74("Selector", 0);
        X = b74Var;
        b74 b74Var2 = new b74("InnerCircle", 1);
        Y = b74Var2;
        Z = new b74[]{b74Var, b74Var2};
    }

    public static b74 valueOf(String str) {
        return (b74) Enum.valueOf(b74.class, str);
    }

    public static b74[] values() {
        return (b74[]) Z.clone();
    }
}
