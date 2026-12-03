package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vk7 {
    public static final vk7 X;
    public static final vk7 Y;
    public static final vk7 Z;
    public static final vk7 h0;
    public static final vk7 i0;
    public static final /* synthetic */ vk7[] j0;

    static {
        vk7 vk7Var = new vk7("SPEAKER", 0);
        X = vk7Var;
        vk7 vk7Var2 = new vk7("WIRED", 1);
        Y = vk7Var2;
        vk7 vk7Var3 = new vk7("USB", 2);
        Z = vk7Var3;
        vk7 vk7Var4 = new vk7("BLUETOOTH", 3);
        h0 = vk7Var4;
        vk7 vk7Var5 = new vk7("OTHER", 4);
        i0 = vk7Var5;
        j0 = new vk7[]{vk7Var, vk7Var2, vk7Var3, vk7Var4, vk7Var5};
    }

    public static vk7 valueOf(String str) {
        return (vk7) Enum.valueOf(vk7.class, str);
    }

    public static vk7[] values() {
        return (vk7[]) j0.clone();
    }
}
