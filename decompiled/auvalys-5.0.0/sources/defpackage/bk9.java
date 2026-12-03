package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bk9 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public mk9 j0;
    public long k0;
    public byte l0;
    public final /* synthetic */ Context m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk9(Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((bk9) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Context context = this.m0;
        switch (b) {
            case 0:
                return new bk9(context, ek1Var, (byte) 0);
            default:
                return new bk9(context, ek1Var, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        long j;
        mk9 mk9Var;
        mk9 mk9Var2;
        mk9 mk9Var3;
        long j2;
        byte b = this.i0;
        byte b2 = 17;
        jm1 jm1Var = jm1.X;
        Context context = this.m0;
        dj9 dj9Var = dj9.a;
        boolean z = true;
        Object obj2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                byte b3 = this.l0;
                try {
                    if (b3 == 0) {
                        x32.R(obj);
                        ek9 ek9Var = ek9.a;
                        long jE = ek9.e(context);
                        this.k0 = jE;
                        this.l0 = (byte) 1;
                        px1 px1Var = w32.a;
                        obj = rr5.x0(mw1.Z, new v7(context, objArr == true ? 1 : 0, b2), this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                        j = jE;
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            j = this.k0;
                            mk9Var = this.j0;
                            x32.R(obj);
                            ek9 ek9Var2 = ek9.a;
                            ek9.f(context, mk9Var, j);
                            return dj9Var;
                        }
                        j = this.k0;
                        x32.R(obj);
                    }
                    tx0 tx0Var = (tx0) obj;
                    ox0 ox0Var = tx0Var instanceof ox0 ? (ox0) tx0Var : null;
                    mk9 mk9Var4 = ox0Var != null ? ox0Var.a : null;
                    if (mk9Var4 != null) {
                        long j3 = mk9Var4.a;
                        gd7 gd7Var = qk9.a;
                        if (j3 <= j) {
                            z = false;
                        }
                        if (z) {
                            aj0 aj0Var = y76.D(context).e;
                            du6 du6Var = pk9.b;
                            Long l = new Long(Math.max(((Number) aj0Var.T0(du6Var)).longValue(), j3));
                            this.j0 = mk9Var4;
                            this.k0 = j;
                            this.l0 = (byte) 2;
                            if (aj0Var.q1(du6Var, l, this) == jm1Var) {
                                return jm1Var;
                            }
                            mk9Var = mk9Var4;
                            ek9 ek9Var22 = ek9.a;
                            ek9.f(context, mk9Var, j);
                            return dj9Var;
                        }
                    }
                    if (tx0Var instanceof px0) {
                        e86 e86Var = jb9.a;
                        String string = context.getString(R.string.update_failed);
                        string.getClass();
                        jb9.b(string, null);
                    } else if (!(tx0Var instanceof sx0)) {
                        e86 e86Var2 = jb9.a;
                        String string2 = context.getString(R.string.update_up_to_date, "5.0.0");
                        string2.getClass();
                        jb9.b(string2, null);
                    }
                    return dj9Var;
                } finally {
                    sj8 sj8Var = ek9.d;
                    Boolean bool = Boolean.FALSE;
                    sj8Var.getClass();
                    sj8Var.n(null, bool);
                }
            default:
                byte b4 = this.l0;
                if (b4 == 0) {
                    x32.R(obj);
                    ek9 ek9Var3 = ek9.a;
                    this.l0 = (byte) 1;
                    px1 px1Var2 = w32.a;
                    obj = rr5.x0(mw1.Z, new v7(context, objArr2 == true ? 1 : 0, b2), this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j2 = this.k0;
                        mk9Var3 = this.j0;
                        x32.R(obj);
                        ek9 ek9Var4 = ek9.a;
                        ek9.f(context, mk9Var3, j2);
                        return dj9Var;
                    }
                    x32.R(obj);
                }
                ox0 ox0Var2 = obj instanceof ox0 ? (ox0) obj : null;
                if (ox0Var2 != null && (mk9Var2 = ox0Var2.a) != null) {
                    long j4 = mk9Var2.a;
                    ek9 ek9Var5 = ek9.a;
                    long jE2 = ek9.e(context);
                    gd7 gd7Var2 = qk9.a;
                    if (j4 > jE2) {
                        aj0 aj0Var2 = y76.D(context).e;
                        du6 du6Var2 = pk9.b;
                        Long l2 = new Long(Math.max(((Number) aj0Var2.T0(du6Var2)).longValue(), j4));
                        this.j0 = mk9Var2;
                        this.k0 = jE2;
                        this.l0 = (byte) 2;
                        if (aj0Var2.q1(du6Var2, l2, this) == jm1Var) {
                            return jm1Var;
                        }
                        mk9Var3 = mk9Var2;
                        j2 = jE2;
                        ek9 ek9Var42 = ek9.a;
                        ek9.f(context, mk9Var3, j2);
                    }
                }
                return dj9Var;
        }
    }
}
