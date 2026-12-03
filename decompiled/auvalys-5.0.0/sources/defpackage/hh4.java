package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hh4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public fw6 j0;
    public boolean k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Context m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hh4(Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        fw6 fw6Var = (fw6) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((hh4) o(ek1Var, fw6Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                hh4 hh4Var = new hh4(this.m0, ek1Var, (byte) 0);
                hh4Var.l0 = obj;
                return hh4Var;
            default:
                hh4 hh4Var2 = new hh4(this.m0, ek1Var, (byte) 1);
                hh4Var2.l0 = obj;
                return hh4Var2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Context context = this.m0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                fw6 fw6Var = (fw6) this.l0;
                boolean z = this.k0;
                if (!z) {
                    x32.R(obj);
                    if (fw6Var.X.getValue() == null) {
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        v7 v7Var = new v7(context, null, (byte) 6);
                        this.l0 = null;
                        this.j0 = fw6Var;
                        this.k0 = true;
                        obj = rr5.x0(mw1Var, v7Var, this);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    fw6Var = this.j0;
                    x32.R(obj);
                }
                fw6Var.setValue(obj);
                break;
            default:
                fw6 fw6Var2 = (fw6) this.l0;
                boolean z2 = this.k0;
                if (!z2) {
                    x32.R(obj);
                    if (fw6Var2.X.getValue() == null) {
                        px1 px1Var2 = w32.a;
                        mw1 mw1Var2 = mw1.Z;
                        v7 v7Var2 = new v7(context, null, (byte) 7);
                        this.l0 = null;
                        this.j0 = fw6Var2;
                        this.k0 = true;
                        obj = rr5.x0(mw1Var2, v7Var2, this);
                        if (obj == jm1Var) {
                            break;
                        }
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    fw6Var2 = this.j0;
                    x32.R(obj);
                }
                fw6Var2.setValue(obj);
                break;
        }
        return dj9Var;
    }
}
