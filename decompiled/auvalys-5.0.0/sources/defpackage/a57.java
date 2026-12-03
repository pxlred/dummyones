package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a57 {
    public static final a57 X;
    public static final a57 Y;
    public static final /* synthetic */ a57[] Z;
    public static final /* synthetic */ dg2 h0;

    static {
        a57 a57Var = new a57("QUICK_PICKS", 0);
        X = a57Var;
        a57 a57Var2 = new a57("LAST_SONG", 1);
        Y = a57Var2;
        a57[] a57VarArr = {a57Var, a57Var2};
        Z = a57VarArr;
        h0 = new dg2(a57VarArr);
    }

    public static a57 valueOf(String str) {
        return (a57) Enum.valueOf(a57.class, str);
    }

    public static a57[] values() {
        return (a57[]) Z.clone();
    }
}
