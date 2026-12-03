package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sf4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ aj0 Y;

    public /* synthetic */ sf4(aj0 aj0Var, byte b) {
        this.X = b;
        this.Y = aj0Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        aj0 aj0Var = this.Y;
        switch (b) {
            case 0:
                zb8 zb8Var = (zb8) obj;
                zb8Var.getClass();
                aj0Var.c1(ce4.j, zb8Var);
                break;
            case 1:
                ag2 ag2Var = (ag2) obj;
                ag2Var.getClass();
                aj0Var.c1(ce4.u, ag2Var);
                break;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                aj0Var.c1(p25.h, bool);
                break;
            case 3:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                aj0Var.c1(p25.i, bool2);
                break;
            case 4:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                aj0Var.c1(i2a.c, bool3);
                break;
            case 5:
                aj0Var.c1(cz4.n, Integer.valueOf(v62.B(k75.m0(((Float) obj).floatValue()), -3, 3)));
                break;
            case 6:
                String str = (String) obj;
                str.getClass();
                aj0Var.c1(ff9.f, str);
                break;
            case 7:
                String str2 = (String) obj;
                str2.getClass();
                aj0Var.c1(ff9.b, rp8.D0(str2).toString());
                break;
            case 8:
                bu1 bu1Var = (bu1) obj;
                bu1Var.getClass();
                aj0Var.c1(ff9.g, bu1Var);
                break;
            default:
                se9 se9Var = (se9) obj;
                se9Var.getClass();
                aj0Var.c1(ff9.d, se9Var);
                break;
        }
        return dj9Var;
    }
}
