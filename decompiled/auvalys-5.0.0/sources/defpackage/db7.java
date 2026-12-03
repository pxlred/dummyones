package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class db7 {
    public static final db7 X;
    public static final db7 Y;
    public static final db7 Z;
    public static final db7 h0;
    public static final db7 i0;
    public static final db7 j0;
    public static final /* synthetic */ db7[] k0;

    static {
        db7 db7Var = new db7("PERMISSION", 0);
        X = db7Var;
        db7 db7Var2 = new db7("MICROPHONE", 1);
        Y = db7Var2;
        db7 db7Var3 = new db7("NETWORK", 2);
        Z = db7Var3;
        db7 db7Var4 = new db7("BUSY", 3);
        h0 = db7Var4;
        db7 db7Var5 = new db7("UNAVAILABLE", 4);
        i0 = db7Var5;
        db7 db7Var6 = new db7("OTHER", 5);
        j0 = db7Var6;
        k0 = new db7[]{db7Var, db7Var2, db7Var3, db7Var4, db7Var5, db7Var6};
    }

    public static db7 valueOf(String str) {
        return (db7) Enum.valueOf(db7.class, str);
    }

    public static db7[] values() {
        return (db7[]) k0.clone();
    }
}
