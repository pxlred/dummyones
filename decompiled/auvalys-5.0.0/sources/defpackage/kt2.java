package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kt2 implements js2 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ kt2(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.js2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ks2 ks2Var, ek1 ek1Var) {
        z25 z25Var;
        vu6 vu6Var;
        byte b = this.X;
        byte b2 = 1;
        ek1 ek1Var2 = null;
        dj9 dj9Var = dj9.a;
        Object obj = this.Z;
        Object obj2 = this.Y;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                Object objA = ((p41) obj2).a(new dk0(ks2Var, (ys5) obj, (byte) 6), ek1Var);
                if (objA == jm1Var) {
                    break;
                }
                break;
            case 1:
                Object objS = y76.s(ek1Var, ks2Var, i40.i0, new ct2(ek1Var2, (y13) obj, b2), (js2[]) obj2);
                if (objS == jm1Var) {
                    break;
                }
                break;
            case 2:
                Object objS2 = y76.s(ek1Var, ks2Var, i40.i0, new ct2(ek1Var2, (w13) obj, (byte) 2), (js2[]) obj2);
                if (objS2 == jm1Var) {
                    break;
                }
                break;
            case 3:
                Object objS3 = y76.s(ek1Var, ks2Var, i40.i0, new ct2(ek1Var2, (w13) obj, (byte) 3), (js2[]) obj2);
                if (objS3 == jm1Var) {
                    break;
                }
                break;
            case 4:
                if (ek1Var instanceof z25) {
                    z25Var = (z25) ek1Var;
                    int i = z25Var.i0;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        z25Var.i0 = i - Integer.MIN_VALUE;
                    } else {
                        z25Var = new z25(this, ek1Var);
                    }
                }
                Object obj3 = z25Var.h0;
                int i2 = z25Var.i0;
                if (i2 == 0) {
                    x32.R(obj3);
                    dk0 dk0Var = new dk0(ks2Var, (k35) obj, (byte) 12);
                    z25Var.i0 = 1;
                    if (((lt2) obj2).a(dk0Var, z25Var) == jm1Var) {
                        break;
                    }
                } else if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj3);
                }
                break;
            default:
                if (ek1Var instanceof vu6) {
                    vu6Var = (vu6) ek1Var;
                    int i3 = vu6Var.i0;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        vu6Var.i0 = i3 - Integer.MIN_VALUE;
                    } else {
                        vu6Var = new vu6(this, ek1Var);
                    }
                }
                Object obj4 = vu6Var.h0;
                int i4 = vu6Var.i0;
                if (i4 == 0) {
                    x32.R(obj4);
                    dk0 dk0Var2 = new dk0(ks2Var, (du6) obj, (byte) 15);
                    vu6Var.i0 = 1;
                    if (((js2) obj2).a(dk0Var2, vu6Var) == jm1Var) {
                        break;
                    }
                } else if (i4 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj4);
                }
                break;
        }
        return dj9Var;
    }
}
