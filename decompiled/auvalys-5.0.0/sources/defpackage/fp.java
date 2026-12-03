package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fp {
    public static final fp X;
    public static final fp Y;
    public static final fp Z;
    public static final fp h0;
    public static final fp i0;
    public static final fp j0;
    public static final fp k0;
    public static final /* synthetic */ fp[] l0;

    static {
        fp fpVar = new fp("Paragraph", 0);
        X = fpVar;
        fp fpVar2 = new fp("Span", 1);
        Y = fpVar2;
        fp fpVar3 = new fp("VerbatimTts", 2);
        Z = fpVar3;
        fp fpVar4 = new fp("Url", 3);
        h0 = fpVar4;
        fp fpVar5 = new fp("Link", 4);
        i0 = fpVar5;
        fp fpVar6 = new fp("Clickable", 5);
        j0 = fpVar6;
        fp fpVar7 = new fp("String", 6);
        k0 = fpVar7;
        l0 = new fp[]{fpVar, fpVar2, fpVar3, fpVar4, fpVar5, fpVar6, fpVar7};
    }

    public static fp valueOf(String str) {
        return (fp) Enum.valueOf(fp.class, str);
    }

    public static fp[] values() {
        return (fp[]) l0.clone();
    }
}
