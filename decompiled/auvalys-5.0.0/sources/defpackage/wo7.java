package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class wo7 implements v13 {
    public static final wo7 Y = new wo7(0);
    public static final wo7 Z = new wo7(1);
    public final /* synthetic */ byte X;

    public /* synthetic */ wo7(byte b) {
        this.X = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        String str;
        w13 w13Var;
        switch (this.X) {
            case 0:
                long j = ((p81) obj2).a;
                return j == 16 ? Boolean.FALSE : Integer.valueOf(k75.v0(j));
            default:
                u3 u3Var = (u3) obj;
                u3 u3Var2 = (u3) obj2;
                if (u3Var == null || (str = u3Var.a) == null) {
                    str = u3Var2.a;
                }
                if (u3Var == null || (w13Var = u3Var.b) == null) {
                    w13Var = u3Var2.b;
                }
                return new u3(str, w13Var);
        }
    }
}
