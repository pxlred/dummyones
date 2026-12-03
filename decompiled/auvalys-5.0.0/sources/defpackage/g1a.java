package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class g1a {
    public static final g1a X;
    public static final g1a Y;
    public static final g1a Z;
    public static final g1a h0;
    public static final g1a i0;
    public static final g1a j0;
    public static final g1a k0;
    public static final g1a l0;
    public static final g1a m0;
    public static final /* synthetic */ g1a[] n0;

    static {
        g1a g1aVar = new g1a("INT", 0);
        X = g1aVar;
        g1a g1aVar2 = new g1a("LONG", 1);
        Y = g1aVar2;
        g1a g1aVar3 = new g1a("FLOAT", 2);
        Z = g1aVar3;
        g1a g1aVar4 = new g1a("DOUBLE", 3);
        h0 = g1aVar4;
        g1a g1aVar5 = new g1a("BOOLEAN", 4);
        i0 = g1aVar5;
        g1a g1aVar6 = new g1a("STRING", 5);
        j0 = g1aVar6;
        bi0 bi0Var = bi0.Z;
        g1a g1aVar7 = new g1a("BYTE_STRING", 6);
        k0 = g1aVar7;
        g1a g1aVar8 = new g1a("ENUM", 7);
        l0 = g1aVar8;
        g1a g1aVar9 = new g1a("MESSAGE", 8);
        m0 = g1aVar9;
        n0 = new g1a[]{g1aVar, g1aVar2, g1aVar3, g1aVar4, g1aVar5, g1aVar6, g1aVar7, g1aVar8, g1aVar9};
    }

    public static g1a valueOf(String str) {
        return (g1a) Enum.valueOf(g1a.class, str);
    }

    public static g1a[] values() {
        return (g1a[]) n0.clone();
    }
}
