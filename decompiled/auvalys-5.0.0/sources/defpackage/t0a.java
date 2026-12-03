package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class t0a implements zh4 {
    public final /* synthetic */ ck1 X;
    public final /* synthetic */ am Y;
    public final /* synthetic */ fc7 Z;
    public final /* synthetic */ ad7 h0;

    public t0a(ck1 ck1Var, am amVar, fc7 fc7Var, ad7 ad7Var) {
        this.X = ck1Var;
        this.Y = amVar;
        this.Z = fc7Var;
        this.h0 = ad7Var;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        boolean z;
        ct0 ct0VarY = null;
        switch (s0a.a[nh4Var.ordinal()]) {
            case 1:
                rr5.Y(this.X, null, lm1.h0, new ji6(this.h0, this.Z, bi4Var, this, null, (byte) 16), 1);
                return;
            case 2:
                am amVar = this.Y;
                if (amVar != null) {
                    eq2 eq2Var = (eq2) amVar.Z;
                    synchronized (eq2Var.Y) {
                        try {
                            synchronized (eq2Var.Y) {
                                z = eq2Var.X;
                            }
                            if (!z) {
                                ArrayList arrayList = (ArrayList) eq2Var.Z;
                                eq2Var.Z = (ArrayList) eq2Var.h0;
                                eq2Var.h0 = arrayList;
                                eq2Var.X = true;
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    ((ek1) arrayList.get(i)).u(dj9.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                fc7 fc7Var = this.Z;
                synchronized (fc7Var.c) {
                    if (fc7Var.t) {
                        fc7Var.t = false;
                        ct0VarY = fc7Var.y();
                    }
                }
                if (ct0VarY != null) {
                    ((dt0) ct0VarY).u(dj9.a);
                    return;
                }
                return;
            case 3:
                fc7 fc7Var2 = this.Z;
                synchronized (fc7Var2.c) {
                    fc7Var2.t = true;
                }
                return;
            case 4:
                this.Z.x();
                return;
            case 5:
            case 6:
            case 7:
                return;
            default:
                k91.d();
                return;
        }
    }
}
