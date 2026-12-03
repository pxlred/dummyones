package defpackage;

import android.os.Build;
import android.view.ViewConfiguration;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ln5 extends qd5 {
    public final /* synthetic */ vj1 f;
    public final n85 g;
    public final nn5 h;
    public final hg0 i;
    public yi8 j;

    public ln5(vj1 vj1Var, er7 er7Var, n85 n85Var, be1 be1Var, r02 r02Var, nn5 nn5Var) {
        super(er7Var, be1Var, r02Var);
        this.f = vj1Var;
        this.g = n85Var;
        this.h = nn5Var;
        this.i = rr5.c(Integer.MAX_VALUE, null, null, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object H(ln5 ln5Var, ad7 ad7Var, zc7 zc7Var, ad7 ad7Var2, long j, fk1 fk1Var) {
        kn5 kn5Var;
        ln5 ln5Var2;
        ad7 ad7Var3;
        zc7 zc7Var2;
        ad7 ad7Var4;
        boolean z;
        if (fk1Var instanceof kn5) {
            kn5Var = (kn5) fk1Var;
            int i = kn5Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                kn5Var.m0 = i - Integer.MIN_VALUE;
            } else {
                kn5Var = new kn5(fk1Var);
            }
        }
        Object objX = kn5Var.l0;
        int i2 = kn5Var.m0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(objX);
            if (j < 0) {
                return Boolean.FALSE;
            }
            ww1 ww1Var = ta2.Y;
            long jC0 = o32.c0(j, xa2.MILLISECONDS);
            j9 j9Var = new j9(ln5Var, ek1Var, (byte) 28);
            kn5Var.h0 = ln5Var;
            kn5Var.i0 = ad7Var;
            kn5Var.j0 = zc7Var;
            kn5Var.k0 = ad7Var2;
            kn5Var.m0 = 1;
            objX = c0a.x(s38.c1(jC0), j9Var, kn5Var);
            jm1 jm1Var = jm1.X;
            if (objX == jm1Var) {
                return jm1Var;
            }
            ln5Var2 = ln5Var;
            ad7Var3 = ad7Var;
            zc7Var2 = zc7Var;
            ad7Var4 = ad7Var2;
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7 ad7Var5 = kn5Var.k0;
            zc7Var2 = kn5Var.j0;
            ad7Var3 = kn5Var.i0;
            ln5 ln5Var3 = kn5Var.h0;
            x32.R(objX);
            ad7Var4 = ad7Var5;
            ln5Var2 = ln5Var3;
        }
        hn5 hn5Var = (hn5) objX;
        if (hn5Var != null) {
            boolean z2 = ((hn5) ad7Var3.X).c;
            long j2 = hn5Var.a;
            ad7Var3.X = new hn5(j2, hn5Var.b, z2);
            vj1 vj1Var = ln5Var2.f;
            zc7Var2.X = vj1Var.m(j2);
            ad7Var4.X = vj1Var.g();
            yq3 yq3Var = (yq3) ln5Var2.e;
            long j3 = hn5Var.b;
            long j4 = hn5Var.a;
            ((ip9) yq3Var.Y).a(j3, Float.intBitsToFloat((int) (j4 >> 32)));
            ((ip9) yq3Var.Z).a(j3, Float.intBitsToFloat((int) (j4 & 4294967295L)));
            z = !vj1Var.e(zc7Var2.X);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static hn5 I(hg0 hg0Var) {
        hn5 hn5Var = null;
        kx7 kx7VarH = m52.H(new iw5(new gn5(hg0Var, (byte) 0), null));
        while (kx7VarH.hasNext()) {
            hn5 hn5VarA = (hn5) kx7VarH.next();
            if (hn5Var != null) {
                hn5VarA = hn5Var.a(hn5VarA);
            }
            hn5Var = hn5VarA;
        }
        return hn5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(hn5 hn5Var, float f, float f2, fk1 fk1Var) {
        in5 in5Var;
        dj9 dj9Var;
        zc7 zc7Var;
        float f3;
        yq3 yq3Var = (yq3) this.e;
        if (fk1Var instanceof in5) {
            in5Var = (in5) fk1Var;
            int i = in5Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                in5Var.l0 = i - Integer.MIN_VALUE;
            } else {
                in5Var = new in5(this, fk1Var);
            }
        }
        in5 in5Var2 = in5Var;
        Object obj = in5Var2.j0;
        int i2 = in5Var2.l0;
        dj9 dj9Var2 = dj9.a;
        vj1 vj1Var = this.f;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            ad7 ad7VarE = yf9.e(obj);
            ad7VarE.X = hn5Var;
            long j = hn5Var.b;
            long j2 = hn5Var.a;
            dj9Var = dj9Var2;
            ((ip9) yq3Var.Y).a(j, Float.intBitsToFloat((int) (j2 >> 32)));
            ((ip9) yq3Var.Z).a(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
            hn5 hn5VarI = I(this.i);
            if (hn5VarI != null) {
                long j3 = hn5VarI.b;
                long j4 = hn5VarI.a;
                ((ip9) yq3Var.Y).a(j3, Float.intBitsToFloat((int) (j4 >> 32)));
                ((ip9) yq3Var.Z).a(j3, Float.intBitsToFloat((int) (j4 & 4294967295L)));
                ad7VarE.X = ((hn5) ad7VarE.X).a(hn5VarI);
            }
            zc7Var = new zc7();
            long jM = vj1Var.m(((hn5) ad7VarE.X).a);
            zc7Var.X = jM;
            if (!vj1Var.e(jM)) {
                ad7 ad7Var = new ad7();
                ad7Var.X = vj1Var.g();
                v13 jn5Var = new jn5(this, ad7Var, zc7Var, ad7VarE, f, f2, null);
                in5Var2.i0 = zc7Var;
                in5Var2.h0 = f2;
                in5Var2.l0 = 1;
                if (F(jn5Var, in5Var2) != obj2) {
                    f3 = f2;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9Var2;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        f3 = in5Var2.h0;
        zc7Var = in5Var2.i0;
        x32.R(obj);
        dj9Var = dj9Var2;
        long jA = yr8.a(((ip9) yq3Var.Y).b(Float.MAX_VALUE), ((ip9) yq3Var.Z).b(Float.MAX_VALUE));
        if (jA == 0) {
            float fC = vj1.c(vj1Var.k(vj1Var.k(vj1Var.h(zc7Var.X), Math.min(vj1Var.j(zc7Var.X) / 100.0f, f3)), 1000.0f));
            if (fC == 0.0f) {
                jA = 0;
            } else {
                jA = ((Boolean) vj1Var.a.a()).booleanValue() ? yr8.a(0.0f, fC) : yr8.a(fC, 0.0f);
            }
        }
        v13 v13Var = (v13) this.c;
        gp9 gp9Var = new gp9(jA);
        in5Var2.i0 = null;
        in5Var2.l0 = 2;
        return v13Var.l(gp9Var, in5Var2) == obj2 ? obj2 : dj9Var;
    }

    @Override // defpackage.qd5
    public final boolean u(jn6 jn6Var) {
        long j;
        r02 r02Var = (r02) this.d;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.g.Y;
        int i = Build.VERSION.SDK_INT;
        float f = -(i > 26 ? viewConfiguration.getScaledVerticalScrollFactor() : r02Var.D0(64.0f));
        float f2 = -(i > 26 ? viewConfiguration.getScaledHorizontalScrollFactor() : r02Var.D0(64.0f));
        List list = jn6Var.a;
        dy5 dy5Var = new dy5(0L);
        int size = list.size();
        boolean zD = false;
        int i2 = 0;
        while (true) {
            j = dy5Var.a;
            if (i2 >= size) {
                break;
            }
            dy5Var = new dy5(dy5.f(j, ((rn6) list.get(i2)).j));
            i2++;
        }
        long jM = this.f.m((Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) * f2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) * f) & 4294967295L));
        er7 er7Var = this.h.Y;
        float fE = er7Var.e(vj1.c(jM));
        if (fE < 0.0f) {
            zD = er7Var.a.b();
        } else if (fE > 0.0f) {
            zD = er7Var.a.d();
        }
        if (zD) {
            return !(this.i.b(new hn5(r6, ((rn6) i81.J0(jn6Var.a)).b, false)) instanceof hw0);
        }
        return this.a;
    }
}
