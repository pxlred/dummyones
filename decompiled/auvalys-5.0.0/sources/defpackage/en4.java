package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class en4 {
    public static final en4 X;
    public static final en4 Y;
    public static final en4 Z;
    public static final en4 h0;
    public static final /* synthetic */ en4[] i0;

    static {
        en4 en4Var = new en4("OFF", 0);
        X = en4Var;
        en4 en4Var2 = new en4("CONNECTING", 1);
        Y = en4Var2;
        en4 en4Var3 = new en4("ONLINE", 2);
        Z = en4Var3;
        en4 en4Var4 = new en4("RETRYING", 3);
        h0 = en4Var4;
        i0 = new en4[]{en4Var, en4Var2, en4Var3, en4Var4};
    }

    public static en4 valueOf(String str) {
        return (en4) Enum.valueOf(en4.class, str);
    }

    public static en4[] values() {
        return (en4[]) i0.clone();
    }
}
