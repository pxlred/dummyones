package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dh {
    public static final dh X;
    public static final dh Y;
    public static final /* synthetic */ dh[] Z;

    static {
        dh dhVar = new dh("SHOW_ORIGINAL", 0);
        X = dhVar;
        dh dhVar2 = new dh("SHOW_TRANSLATED", 1);
        Y = dhVar2;
        Z = new dh[]{dhVar, dhVar2};
    }

    public static dh valueOf(String str) {
        return (dh) Enum.valueOf(dh.class, str);
    }

    public static dh[] values() {
        return (dh[]) Z.clone();
    }
}
