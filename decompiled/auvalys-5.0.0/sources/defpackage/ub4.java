package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ub4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ int j0;
    public boolean k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub4(int i, int[] iArr, boolean z, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.j0 = i;
        this.l0 = iArr;
        this.k0 = z;
        this.m0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((ub4) o((ek1) obj2, (kq7) obj)).q(dj9Var);
            case 1:
                ((ub4) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            case 2:
                return ((ub4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((ub4) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((ub4) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        int i = this.j0;
        Object obj2 = this.m0;
        switch (b) {
            case 0:
                ub4 ub4Var = new ub4((wb4) obj2, i, ek1Var);
                ub4Var.l0 = obj;
                return ub4Var;
            case 1:
                return new ub4(this.j0, (int[]) this.l0, this.k0, (zq5) obj2, ek1Var);
            case 2:
                return new ub4(this.j0, this.l0, obj2, ek1Var, (byte) 2);
            case 3:
                return new ub4((String) this.l0, (Context) obj2, i, ek1Var);
            default:
                return new ub4(this.j0, this.l0, obj2, ek1Var, (byte) 4);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        boolean z = false;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        Object obj2 = this.m0;
        int i = this.j0;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z2 = this.k0;
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                wb4 wb4Var = (wb4) obj2;
                c94 c94Var = new c94((kq7) this.l0, wb4Var, b2);
                r02 r02Var = ((qb4) wb4Var.f.getValue()).i;
                this.k0 = true;
                return w02.r(c94Var, i, 100, r02Var, this) == jm1Var ? jm1Var : dj9Var;
            case 1:
                x32.R(obj);
                int[] iArr = (int[]) this.l0;
                if (i != iArr[0]) {
                    iArr[0] = i;
                    if (this.k0) {
                        ((zq5) obj2).setValue(Boolean.TRUE);
                    }
                }
                return dj9Var;
            case 2:
                wb4 wb4Var2 = (wb4) obj2;
                s47 s47Var = (s47) this.l0;
                boolean z3 = this.k0;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                int i2 = i - 1;
                if (i2 < 0) {
                    i2 = 0;
                }
                if (((Number) s47Var.a.e()).floatValue() <= 5.0E-4f && !s47Var.a.f()) {
                    z = true;
                }
                if (!s47Var.b() || !z) {
                    return dj9Var;
                }
                if (wb4Var2.h() == i2 && wb4Var2.i() == 0) {
                    return dj9Var;
                }
                this.k0 = true;
                return wb4.l(wb4Var2, i2, this) == jm1Var ? jm1Var : dj9Var;
            case 3:
                boolean z4 = this.k0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return (Bitmap) obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                String str = (String) this.l0;
                if (str != null) {
                    String strQ0 = o42.q0(new e99(str, 0, 0), i);
                    this.k0 = true;
                    obj = k02.I((Context) obj2, strQ0, i, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                    return (Bitmap) obj;
                }
                return null;
            default:
                boolean z5 = this.k0;
                if (z5) {
                    if (z5) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                px1 px1Var = w32.a;
                mw1 mw1Var = mw1.Z;
                z20 z20Var = new z20(i, (bq) this.l0, (aj0) obj2, (ek1) null);
                this.k0 = true;
                return rr5.x0(mw1Var, z20Var, this) == jm1Var ? jm1Var : dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub4(int i, Object obj, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = i;
        this.l0 = obj;
        this.m0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub4(wb4 wb4Var, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.m0 = wb4Var;
        this.j0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub4(String str, Context context, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.l0 = str;
        this.m0 = context;
        this.j0 = i;
    }
}
