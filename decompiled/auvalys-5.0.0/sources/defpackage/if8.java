package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class if8 implements c00 {
    public final Object b;
    public final s57 c;
    public final tw8 d;
    public final xc2 e;
    public final ArrayDeque f;
    public final boolean g;
    public final z44 h;
    public float i;
    public long j;
    public boolean k;
    public zz l;
    public zz m;
    public zz n;
    public boolean o;

    public if8(s57 s57Var, boolean z) {
        zz zzVar = zz.e;
        this.m = zzVar;
        this.n = zzVar;
        this.l = zzVar;
        this.c = s57Var;
        this.h = new z44(s57Var);
        Object obj = new Object();
        this.b = obj;
        this.d = new tw8(obj);
        this.e = new xc2();
        this.f = new ArrayDeque();
        this.i = 1.0f;
        this.g = z;
    }

    public static void a(int i, long j, s57 s57Var) {
        long jLongValueExact;
        s57 s57Var2 = s57Var;
        long j2 = i;
        long jS = ao9.S(j, j2, 1000000L, RoundingMode.HALF_EVEN);
        w02.A(s57Var2 != null);
        w02.A(i > 0);
        long j3 = 0;
        w02.A(jS >= 0);
        long j4 = 0;
        long j5 = 0;
        while (j4 < jS) {
            long jI = y32.I(i, j4, s57Var2);
            if (jI == -1 || jI > jS) {
                jI = jS;
            }
            w02.A(j4 >= j3);
            w02.A(i > 0);
            float fZ = s57Var2.z(ao9.Q(i, j4));
            float f = i;
            float f2 = (f / f) * fZ;
            double d = fZ / fZ;
            BigDecimal bigDecimal = new BigDecimal(String.valueOf(f2));
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(jI - j4);
            if (d > 1.0000100135803223d || d < 0.9999899864196777d) {
                bigDecimalValueOf = bigDecimalValueOf.divide(BigDecimal.valueOf(d), RoundingMode.HALF_EVEN);
            }
            if (f2 == 1.0f) {
                jLongValueExact = bigDecimalValueOf.longValueExact();
            } else {
                RoundingMode roundingMode = RoundingMode.HALF_EVEN;
                long jLongValueExact2 = bigDecimalValueOf.divide(bigDecimal, roundingMode).longValueExact();
                BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(j2);
                BigDecimal bigDecimalDivide = bigDecimalValueOf.divide(bigDecimalValueOf2, 20, roundingMode);
                BigDecimal bigDecimalDivide2 = bigDecimalValueOf2.divide(bigDecimal, 20, roundingMode);
                RoundingMode roundingMode2 = RoundingMode.FLOOR;
                jLongValueExact = jLongValueExact2 - bigDecimalDivide.multiply(bigDecimalDivide2.subtract(bigDecimalDivide2.setScale(0, roundingMode2))).setScale(0, roundingMode2).longValueExact();
            }
            j5 += jLongValueExact;
            s57Var2 = s57Var;
            j4 = jI;
            j3 = 0;
        }
        ao9.Q(i, j5);
    }

    public final void b() {
        synchronized (this.b) {
            try {
                if (this.l.a == -1) {
                    return;
                }
                if (this.f.isEmpty()) {
                    return;
                }
                long jF = this.e.f();
                if (this.f.remove() != null) {
                    throw new ClassCastException();
                }
                a(this.l.a, jF, this.c);
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c00
    public final boolean c() {
        return this.o && this.d.c();
    }

    @Override // defpackage.c00
    public final boolean d() {
        return !this.n.equals(zz.e);
    }

    @Override // defpackage.c00
    public final ByteBuffer e() {
        return this.d.e();
    }

    @Override // defpackage.c00
    public final void f(a00 a00Var) {
        this.o = false;
        this.j = 0L;
        this.k = false;
        synchronized (this.b) {
            try {
                this.l = this.m;
                this.d.f(a00Var);
                b();
                long jY = a00Var.a;
                if (this.g) {
                    jY = this.h.y(jY);
                }
                this.j = ao9.n(this.l.a, jY);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c00
    public final void g(ByteBuffer byteBuffer) {
        zz zzVar;
        int i;
        synchronized (this.b) {
            zzVar = this.l;
        }
        s57 s57Var = this.c;
        long j = this.j;
        int i2 = zzVar.a;
        w02.A(j >= 0);
        w02.A(i2 > 0);
        float fZ = s57Var.z(ao9.Q(i2, j));
        long jI = y32.I(zzVar.a, this.j, this.c);
        if (fZ != this.i) {
            this.i = fZ;
            tw8 tw8Var = this.d;
            synchronized (tw8Var.b) {
                rd8 rd8Var = tw8Var.c;
                w02.A(fZ > 0.0f);
                if (rd8Var.d != fZ) {
                    rd8Var.d = fZ;
                    rd8Var.j = true;
                }
            }
            tw8 tw8Var2 = this.d;
            synchronized (tw8Var2.b) {
                rd8 rd8Var2 = tw8Var2.c;
                w02.A(fZ > 0.0f);
                if (rd8Var2.e != fZ) {
                    rd8Var2.e = fZ;
                    rd8Var2.j = true;
                }
            }
            this.d.f(a00.b);
            this.k = false;
        }
        int iLimit = byteBuffer.limit();
        if (jI != -1) {
            i = (int) ((jI - this.j) * zzVar.d);
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + i));
        } else {
            i = -1;
        }
        long jPosition = byteBuffer.position();
        this.d.g(byteBuffer);
        if (i != -1 && byteBuffer.position() - jPosition == i) {
            this.d.i();
            this.k = true;
        }
        long jPosition2 = byteBuffer.position() - jPosition;
        w02.K("A frame was not queued completely.", jPosition2 % ((long) zzVar.d) == 0);
        this.j = (jPosition2 / zzVar.d) + this.j;
        byteBuffer.limit(iLimit);
    }

    @Override // defpackage.c00
    public final zz h(zz zzVar) {
        this.m = zzVar;
        zz zzVarH = this.d.h(zzVar);
        this.n = zzVarH;
        return zzVarH;
    }

    @Override // defpackage.c00
    public final void i() {
        this.o = true;
        if (this.k) {
            return;
        }
        this.d.i();
        this.k = true;
    }

    @Override // defpackage.c00
    public final long j(long j) {
        return this.g ? j : y32.F(this.c, j);
    }

    @Override // defpackage.c00
    public final void reset() {
        f(a00.b);
        zz zzVar = zz.e;
        this.m = zzVar;
        this.n = zzVar;
        synchronized (this.b) {
            this.l = zzVar;
            xc2 xc2Var = this.e;
            xc2Var.b = 0;
            xc2Var.c = -1;
            xc2Var.d = 0;
            this.f.clear();
        }
        this.i = 1.0f;
        this.j = 0L;
        this.k = false;
        this.d.reset();
    }
}
