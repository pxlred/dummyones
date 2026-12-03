package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class o8 implements v13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ bq Y;
    public final /* synthetic */ f13 Z;

    public /* synthetic */ o8(bq bqVar, f13 f13Var) {
        this.Y = bqVar;
        this.Z = f13Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        f13 f13Var = this.Z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iT0 = o42.t0(57);
                dt1.s(this.Y, f13Var, (lf1) obj, iT0);
                break;
            default:
                d70 d70Var = (d70) obj;
                rp1 rp1Var = (rp1) obj2;
                d70Var.getClass();
                rp1Var.getClass();
                sj8 sj8Var = ox6.a;
                bq bqVar = this.Y;
                bqVar.getClass();
                sj8 sj8Var2 = ox6.a;
                if (!((Boolean) sj8Var2.getValue()).booleanValue()) {
                    AtomicInteger atomicInteger = d70Var.b;
                    while (true) {
                        int i = atomicInteger.get();
                        if (i > 0) {
                            if (atomicInteger.compareAndSet(i, i + 1)) {
                                sj8Var2.n(null, Boolean.TRUE);
                                ck1 ck1Var = bqVar.b;
                                px1 px1Var = w32.a;
                                rr5.Y(ck1Var, q55.a, null, new gb(d70Var, bqVar, rp1Var, null, (byte) 23), 2);
                            }
                        }
                    }
                }
                f13Var.a();
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ o8(bq bqVar, f13 f13Var, int i) {
        this.Y = bqVar;
        this.Z = f13Var;
    }
}
