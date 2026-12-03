package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class u60 extends sg7 implements v13 {
    public long Z;
    public long h0;
    public int i0;
    public float j0;
    public float k0;
    public byte l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ sp1 n0;
    public final /* synthetic */ long o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u60(sp1 sp1Var, long j, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = sp1Var;
        this.o0 = j;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((u60) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        u60 u60Var = new u60(this.n0, this.o0, ek1Var);
        u60Var.m0 = obj;
        return u60Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004b, code lost:
    
        if (r6 == r14) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
    
        if (r12 != r14) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
    
        return r14;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0085 -> B:20:0x0088). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        float f;
        Object objB;
        long jE;
        float fG;
        float f2;
        long jF;
        int i;
        Object objD;
        long j;
        boolean z;
        long jE2;
        sp1 sp1Var;
        float f3;
        long j2;
        long j3;
        char c;
        long j4;
        float f4;
        float f5;
        float fA;
        u60 u60Var = this;
        sp1 sp1Var2 = u60Var.n0;
        z50 z50Var = sp1Var2.a;
        bu8 bu8Var = (bu8) u60Var.m0;
        byte b = u60Var.l0;
        long j5 = u60Var.o0;
        boolean z2 = true;
        jm1 jm1Var = jm1.X;
        if (b == 0) {
            f = 1.0f;
            x32.R(obj);
            u60Var.m0 = bu8Var;
            u60Var.l0 = (byte) 1;
            objB = ly8.b(bu8Var, u60Var, 2);
        } else {
            if (b != 1) {
                if (b != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fG = u60Var.k0;
                jF = u60Var.h0;
                f2 = u60Var.j0;
                f = 1.0f;
                int i2 = u60Var.i0;
                jE = u60Var.Z;
                x32.R(obj);
                objD = obj;
                i = i2;
                jn6 jn6Var = (jn6) objD;
                float fD = yr8.d(jn6Var, z2);
                float fD2 = yr8.d(jn6Var, false);
                float f6 = (fD == 0.0f || fD2 == 0.0f) ? f : fD / fD2;
                List<rn6> list = jn6Var.a;
                bu8 bu8Var2 = bu8Var;
                float f7 = fG;
                long jC = yr8.c(jn6Var, true);
                long j6 = jE;
                if (dy5.c(jC, 9205357640488583168L)) {
                    j = 9205357640488583168L;
                    z = false;
                    jE2 = 0;
                } else {
                    j = 9205357640488583168L;
                    z = false;
                    jE2 = dy5.e(jC, yr8.c(jn6Var, false));
                }
                if (i == 0) {
                    f2 *= f6;
                    jF = dy5.f(jF, jE2);
                    i = (yr8.d(jn6Var, z) * Math.abs(f - f2) > f7 || dy5.d(jF) > f7) ? 1 : 0;
                }
                if (i != 0) {
                    c = ' ';
                    j4 = 4294967295L;
                    long jC2 = yr8.c(jn6Var, true);
                    if ((jC2 & 9223372034707292159L) != j) {
                        jE = dy5.e(jC2, j5);
                        qp1 qp1VarA = sp1Var2.a();
                        sp1 sp1Var3 = sp1Var2;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE2 >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE2 & 4294967295L));
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jE >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jE & 4294967295L));
                        qp1VarA.getClass();
                        float f8 = qp1VarA.a;
                        if (f6 <= 0.0f || Math.abs(f6) > Float.MAX_VALUE) {
                            f4 = fIntBitsToFloat4;
                            f5 = f;
                        } else {
                            f4 = fIntBitsToFloat4;
                            f5 = f6;
                        }
                        if (f5 == f) {
                            fA = f8;
                            f3 = f2;
                            j2 = jF;
                        } else {
                            f3 = f2;
                            j2 = jF;
                            fA = v62.A((float) Math.exp(l6a.A((float) Math.log(f8), (float) Math.log(f5), z50Var.f, z50Var.g)), z50Var.d * 0.6f, z50Var.e * 1.6f);
                        }
                        float f9 = fA / f8;
                        float f10 = z50Var.a * fA;
                        float f11 = z50Var.b * fA;
                        j3 = j5;
                        qp1 qp1Var = new qp1(fA, l6a.A(z50.a(qp1VarA.b, fIntBitsToFloat3 - fIntBitsToFloat, f9), fIntBitsToFloat, z50Var.c(f10), z50Var.b(f10)), l6a.A(z50.a(qp1VarA.c, f4 - fIntBitsToFloat2, f9), fIntBitsToFloat2, z50Var.c(f11), z50Var.b(f11)));
                        sp1Var = sp1Var3;
                        sp1Var.c.setValue(qp1Var);
                    } else {
                        sp1Var = sp1Var2;
                        f3 = f2;
                        j2 = jF;
                        j3 = j5;
                        jE = j6;
                    }
                    for (rn6 rn6Var : list) {
                        if (!dy5.c(s22.Y(rn6Var, false), 0L)) {
                            rn6Var.a();
                        }
                    }
                } else {
                    sp1Var = sp1Var2;
                    f3 = f2;
                    j2 = jF;
                    j3 = j5;
                    c = ' ';
                    j4 = 4294967295L;
                    jE = j6;
                }
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((rn6) it.next()).d) {
                            sp1Var2 = sp1Var;
                            f2 = f3;
                            bu8Var = bu8Var2;
                            fG = f7;
                            jF = j2;
                            j5 = j3;
                            z2 = true;
                            u60Var = this;
                            u60Var.m0 = bu8Var;
                            u60Var.Z = jE;
                            u60Var.i0 = i;
                            u60Var.j0 = f2;
                            u60Var.h0 = jF;
                            u60Var.k0 = fG;
                            u60Var.l0 = (byte) 2;
                            objD = bu8Var.d(kn6.Y, u60Var);
                        }
                    }
                }
                qp1 qp1VarA2 = sp1Var.a();
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jE >> c));
                float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jE & j4));
                qp1VarA2.getClass();
                sp1Var.b(z50Var.d(qp1VarA2, v62.A(qp1VarA2.a, z50Var.d, z50Var.e), fIntBitsToFloat5, fIntBitsToFloat6));
                return dj9.a;
            }
            f = 1.0f;
            x32.R(obj);
            objB = obj;
        }
        rn6 rn6Var2 = (rn6) objB;
        yi8 yi8Var = sp1Var2.d;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        sp1Var2.d = null;
        sp1Var2.e = null;
        jE = dy5.e(rn6Var2.c, j5);
        fG = bu8Var.l().g();
        f2 = f;
        jF = 0;
        i = 0;
        u60Var.m0 = bu8Var;
        u60Var.Z = jE;
        u60Var.i0 = i;
        u60Var.j0 = f2;
        u60Var.h0 = jF;
        u60Var.k0 = fG;
        u60Var.l0 = (byte) 2;
        objD = bu8Var.d(kn6.Y, u60Var);
    }
}
