package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h82 extends sg7 implements v13 {
    public final /* synthetic */ byte Z = 2;
    public byte h0;
    public /* synthetic */ Object i0;
    public Object j0;
    public Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(un1 un1Var, yf0 yf0Var, v13 v13Var, f13 f13Var, m60 m60Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = un1Var;
        this.k0 = yf0Var;
        this.l0 = v13Var;
        this.m0 = f13Var;
        this.n0 = m60Var;
    }

    public static final void s(bu8 bu8Var, wc7 wc7Var, z83 z83Var, zq5 zq5Var, float f) {
        float f2 = (int) (bu8Var.i0.C0 & 4294967295L);
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        double dRound = Math.round(v62.z(12.0d - (((f / f2) * 2.0f) * 12.0d), -12.0d, 12.0d) * 2.0d) / 2.0d;
        double d = wc7Var.X;
        if (dRound == d) {
            return;
        }
        if ((d < 0.0d && dRound >= 0.0d) || (d > 0.0d && dRound <= 0.0d)) {
            ((de6) z83Var).a(9);
        }
        wc7Var.X = dRound;
        List list = mi2.a;
        ((h13) zq5Var.getValue()).b(Double.valueOf(dRound));
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.Z;
        dj9 dj9Var = dj9.a;
        bu8 bu8Var = (bu8) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((h82) o(ek1Var, bu8Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.Z;
        Object obj2 = this.n0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        switch (b) {
            case 0:
                h82 h82Var = new h82((un1) this.j0, (yf0) this.k0, (v13) obj4, (f13) obj3, (m60) obj2, ek1Var);
                h82Var.i0 = obj;
                return h82Var;
            case 1:
                h82 h82Var2 = new h82((zq5) obj4, (z83) obj3, (zq5) obj2, ek1Var);
                h82Var2.i0 = obj;
                return h82Var2;
            default:
                h82 h82Var3 = new h82((im1) this.k0, (q59) obj4, (xq7) obj3, (ev6) obj2, ek1Var);
                h82Var3.i0 = obj;
                return h82Var3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
    
        if (r1 == r9) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f6, code lost:
    
        if (r2 == r9) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0132, code lost:
    
        if (r5 != r9) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [t14] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0132 -> B:40:0x0136). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        bu8 bu8Var;
        Object objA;
        Object objB;
        long j;
        rn6 rn6Var;
        wc7 wc7Var;
        Object objD;
        Object next;
        bu8 bu8Var2;
        yi8 yi8VarY;
        Object objB2;
        ek1 ek1Var;
        Object objJ;
        byte b = this.Z;
        kn6 kn6Var = kn6.Y;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        jm1 jm1Var = jm1.X;
        Object obj4 = this.n0;
        byte b2 = 2;
        switch (b) {
            case 0:
                byte b3 = this.h0;
                if (b3 == 0) {
                    x32.R(obj);
                    bu8Var = (bu8) this.i0;
                    this.i0 = bu8Var;
                    this.h0 = (byte) 1;
                    objA = ly8.a(bu8Var, false, kn6.X, this);
                    if (objA != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bu8Var = (bu8) this.i0;
                x32.R(obj);
                objA = obj;
                this.i0 = null;
                this.h0 = (byte) 2;
                if (kz7.v0(bu8Var, (rn6) objA, (un1) this.j0, (yf0) this.k0, (v13) obj3, (f13) obj2, (m60) obj4, this) != jm1Var) {
                    return dj9Var;
                }
                return jm1Var;
            case 1:
                zq5 zq5Var = (zq5) obj4;
                z83 z83Var = (z83) obj2;
                bu8 bu8Var3 = (bu8) this.i0;
                byte b4 = this.h0;
                if (b4 == 0) {
                    x32.R(obj);
                    this.i0 = bu8Var3;
                    this.h0 = (byte) 1;
                    objB = ly8.b(bu8Var3, this, 3);
                    break;
                } else if (b4 == 1) {
                    x32.R(obj);
                    objB = obj;
                } else {
                    if (b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    wc7Var = (wc7) this.k0;
                    rn6Var = (rn6) this.j0;
                    x32.R(obj);
                    objD = obj;
                    j = 4294967295L;
                    Iterator it = ((jn6) objD).a.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (qn6.a(((rn6) next).a, rn6Var.a)) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    rn6 rn6Var2 = (rn6) next;
                    if (rn6Var2 == null || !rn6Var2.d) {
                        return dj9Var;
                    }
                    s(bu8Var3, wc7Var, z83Var, zq5Var, Float.intBitsToFloat((int) (rn6Var2.c & j)));
                    rn6Var2.a();
                    b2 = 2;
                    this.i0 = bu8Var3;
                    this.j0 = rn6Var;
                    this.k0 = wc7Var;
                    this.h0 = b2;
                    objD = bu8Var3.d(kn6Var, this);
                    break;
                }
                rn6 rn6Var3 = (rn6) objB;
                rn6Var3.a();
                wc7 wc7Var2 = new wc7();
                List list = mi2.a;
                j = 4294967295L;
                wc7Var2.X = ((Number) ((zq5) obj3).getValue()).doubleValue();
                s(bu8Var3, wc7Var2, z83Var, zq5Var, Float.intBitsToFloat((int) (rn6Var3.c & 4294967295L)));
                rn6Var = rn6Var3;
                wc7Var = wc7Var2;
                this.i0 = bu8Var3;
                this.j0 = rn6Var;
                this.k0 = wc7Var;
                this.h0 = b2;
                objD = bu8Var3.d(kn6Var, this);
                break;
            default:
                im1 im1Var = (im1) this.k0;
                ev6 ev6Var = (ev6) obj4;
                byte b5 = this.h0;
                ek1 ek1Var2 = null;
                if (b5 == 0) {
                    x32.R(obj);
                    bu8Var2 = (bu8) this.i0;
                    yi8VarY = rr5.Y(im1Var, null, lm1.h0, new fy8(ev6Var, null, (byte) 0), 1);
                    this.i0 = bu8Var2;
                    this.j0 = yi8VarY;
                    this.h0 = (byte) 1;
                    objB2 = ly8.b(bu8Var2, this, 3);
                    if (objB2 != jm1Var) {
                    }
                    return jm1Var;
                }
                if (b5 != 1) {
                    if (b5 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r1 = (t14) this.i0;
                    x32.R(obj);
                    yi8VarY = r1;
                    ek1Var = null;
                    objJ = obj;
                    rn6 rn6Var4 = (rn6) objJ;
                    if (rn6Var4 == null) {
                        ly8.g(im1Var, yi8VarY, new ey8(ev6Var, ek1Var, (byte) 0));
                        return dj9Var;
                    }
                    rn6Var4.a();
                    ly8.g(im1Var, yi8VarY, new ey8(ev6Var, ek1Var, (byte) 1));
                    ((xq7) obj2).b(new dy5(rn6Var4.c));
                    return dj9Var;
                }
                yi8 yi8Var = (yi8) this.j0;
                bu8Var2 = (bu8) this.i0;
                x32.R(obj);
                yi8VarY = yi8Var;
                objB2 = obj;
                rn6 rn6Var5 = (rn6) objB2;
                rn6Var5.a();
                q59 q59Var = (q59) obj3;
                if (q59Var != ly8.a) {
                    ek1Var = null;
                    ly8.g(im1Var, yi8VarY, new qo8(q59Var, ev6Var, rn6Var5, ek1Var2, (byte) 3));
                } else {
                    ek1Var = null;
                }
                this.i0 = yi8VarY;
                this.j0 = ek1Var;
                this.h0 = (byte) 2;
                objJ = ly8.j(bu8Var2, kn6Var, this);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(im1 im1Var, q59 q59Var, xq7 xq7Var, ev6 ev6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = im1Var;
        this.l0 = q59Var;
        this.m0 = xq7Var;
        this.n0 = ev6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h82(zq5 zq5Var, z83 z83Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = zq5Var;
        this.m0 = z83Var;
        this.n0 = zq5Var2;
    }
}
