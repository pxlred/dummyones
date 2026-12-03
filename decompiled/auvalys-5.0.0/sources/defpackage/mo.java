package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mo {
    public static final mo X;
    public static final mo Y;
    public static final /* synthetic */ mo[] Z;

    static {
        mo moVar = new mo("BoundReached", 0);
        X = moVar;
        mo moVar2 = new mo("Finished", 1);
        Y = moVar2;
        Z = new mo[]{moVar, moVar2};
    }

    public static mo valueOf(String str) {
        return (mo) Enum.valueOf(mo.class, str);
    }

    public static mo[] values() {
        return (mo[]) Z.clone();
    }
}
