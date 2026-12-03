package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class cc7 {
    public static final cc7 X;
    public static final cc7 Y;
    public static final cc7 Z;
    public static final cc7 h0;
    public static final cc7 i0;
    public static final cc7 j0;
    public static final /* synthetic */ cc7[] k0;

    static {
        cc7 cc7Var = new cc7("ShutDown", 0);
        X = cc7Var;
        cc7 cc7Var2 = new cc7("ShuttingDown", 1);
        Y = cc7Var2;
        cc7 cc7Var3 = new cc7("Inactive", 2);
        Z = cc7Var3;
        cc7 cc7Var4 = new cc7("InactivePendingWork", 3);
        h0 = cc7Var4;
        cc7 cc7Var5 = new cc7("Idle", 4);
        i0 = cc7Var5;
        cc7 cc7Var6 = new cc7("PendingWork", 5);
        j0 = cc7Var6;
        k0 = new cc7[]{cc7Var, cc7Var2, cc7Var3, cc7Var4, cc7Var5, cc7Var6};
    }

    public static cc7 valueOf(String str) {
        return (cc7) Enum.valueOf(cc7.class, str);
    }

    public static cc7[] values() {
        return (cc7[]) k0.clone();
    }
}
