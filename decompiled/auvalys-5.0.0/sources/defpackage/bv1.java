package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bv1 implements yr1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;
    public final Object c;

    public bv1(Context context, gw1 gw1Var) {
        this.c = gw1Var;
        this.b = new sw8(new w78(context, gw1Var, (byte) 2));
    }

    @Override // defpackage.yr1
    public final as1 a() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return new cv1((Context) obj2, ((gw1) obj).a());
            case 1:
                return new cg7(((bv1) obj2).a(), (nv5) obj);
            default:
                qb8 qb8Var = qb8.a;
                return qb8.e() ? ((ji0) ((sw8) obj2).getValue()).a() : ((gw1) obj).a();
        }
    }

    public bv1(Context context) {
        gw1 gw1Var = new gw1();
        this.b = context.getApplicationContext();
        this.c = gw1Var;
    }

    public bv1(bv1 bv1Var, nv5 nv5Var) {
        this.b = bv1Var;
        this.c = nv5Var;
    }
}
