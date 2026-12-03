package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class t40 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ bq Y;

    public /* synthetic */ t40(bq bqVar, byte b) {
        this.X = b;
        this.Y = bqVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        boolean z;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.Y;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                x51 x51Var = x51.a;
                x51.a(bqVar, zBooleanValue);
                return dj9Var;
            case 1:
                ((Context) obj).getClass();
                aj0 aj0Var = bqVar.e;
                if (((Boolean) aj0Var.T0(dg6.e)).booleanValue()) {
                    if (((Boolean) aj0Var.T0(dg6.f)).booleanValue()) {
                        fv5 fv5Var = fv5.a;
                        if (fv5.b()) {
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                im1 im1Var = (im1) obj;
                im1Var.getClass();
                return new f5a(im1Var, new f10(bqVar, null));
            case 3:
                im1 im1Var2 = (im1) obj;
                im1Var2.getClass();
                return new fh4(bqVar, im1Var2);
            case 4:
                ((k42) obj).getClass();
                ln4 ln4Var = ln4.a;
                ln4.b(bqVar, "reports");
                return new ik((byte) 10);
            case 5:
                im1 im1Var3 = (im1) obj;
                im1Var3.getClass();
                return new vz5(bqVar, im1Var3);
            case 6:
                tw4 tw4Var = (tw4) obj;
                tw4Var.getClass();
                bqVar.e.c1(gw4.b, tw4Var);
                return dj9Var;
            case 7:
                im1 im1Var4 = (im1) obj;
                im1Var4.getClass();
                return new tr7(bqVar, im1Var4);
            default:
                ((k42) obj).getClass();
                u6 u6Var = u6.a;
                u6.c.setValue(Boolean.TRUE);
                return new ca(bqVar, (byte) 20);
        }
    }
}
