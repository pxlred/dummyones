package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class en8 {
    public static final en8 X;
    public static final en8 Y;
    public static final en8 Z;
    public static final en8 h0;
    public static final /* synthetic */ en8[] i0;

    static {
        en8 en8Var = new en8("ACTIVE", 0);
        X = en8Var;
        en8 en8Var2 = new en8("WAITING", 1);
        Y = en8Var2;
        en8 en8Var3 = new en8("RECOVERABLE", 2);
        Z = en8Var3;
        en8 en8Var4 = new en8("NONE", 3);
        h0 = en8Var4;
        i0 = new en8[]{en8Var, en8Var2, en8Var3, en8Var4};
    }

    public static en8 valueOf(String str) {
        return (en8) Enum.valueOf(en8.class, str);
    }

    public static en8[] values() {
        return (en8[]) i0.clone();
    }
}
