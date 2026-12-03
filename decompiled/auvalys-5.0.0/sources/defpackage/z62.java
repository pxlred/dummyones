package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class z62 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ bq l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z62(Context context, bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((z62) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                return new z62(context, bqVar, ek1Var, (byte) 0);
            default:
                return new z62(context, bqVar, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        bq bqVar = this.l0;
        Context context = this.k0;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    if (s38.z0(30000L, this) != jm1Var) {
                    }
                    break;
                } else if (b2 == 1) {
                    x32.R(obj);
                } else if (b2 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                cy5 cy5Var = cy5.a;
                this.j0 = (byte) 2;
                if (cy5Var.a(context, bqVar, this) != jm1Var) {
                }
                break;
            default:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    n29 n29Var = n29.a;
                    this.j0 = (byte) 1;
                    if (n29Var.j(context, this) != jm1Var) {
                    }
                    break;
                } else if (b3 == 1) {
                    x32.R(obj);
                } else if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                n29 n29Var2 = n29.a;
                this.j0 = (byte) 2;
                if (n29Var2.l(bqVar, this) != jm1Var) {
                }
                break;
        }
        return jm1Var;
    }
}
