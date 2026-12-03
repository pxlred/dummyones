package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gd9 extends qd5 {
    public final /* synthetic */ vj1 f;
    public final nn5 g;
    public final hg0 h;
    public yi8 i;

    public gd9(vj1 vj1Var, er7 er7Var, be1 be1Var, r02 r02Var, nn5 nn5Var) {
        super(er7Var, be1Var, r02Var);
        this.f = vj1Var;
        this.g = nn5Var;
        this.h = rr5.c(Integer.MAX_VALUE, null, null, 6);
    }

    public static boolean H(long j) {
        return Float.intBitsToFloat((int) (j >> 32)) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f;
    }

    public static ed9 I(hg0 hg0Var) {
        ed9 ed9Var = null;
        kx7 kx7VarH = m52.H(new iw5(new gn5(hg0Var, (byte) 1), null));
        while (kx7VarH.hasNext()) {
            ed9 ed9VarA = (ed9) kx7VarH.next();
            if (ed9Var != null) {
                ed9VarA = ed9Var.a(ed9VarA);
            }
            ed9Var = ed9VarA;
        }
        return ed9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d8, code lost:
    
        if (r0.l(r3, r4) == r9) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(ed9 ed9Var, fk1 fk1Var) {
        fd9 fd9Var;
        yq3 yq3Var = (yq3) this.e;
        if (fk1Var instanceof fd9) {
            fd9Var = (fd9) fk1Var;
            int i = fd9Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fd9Var.j0 = i - Integer.MIN_VALUE;
            } else {
                fd9Var = new fd9(this, fk1Var);
            }
        }
        Object obj = fd9Var.h0;
        int i2 = fd9Var.j0;
        ek1 ek1Var = null;
        Object obj2 = jm1.X;
        if (i2 == 0) {
            ad7 ad7VarE = yf9.e(obj);
            ad7VarE.X = ed9Var;
            long j = ed9Var.b;
            long j2 = ed9Var.a;
            ((ip9) yq3Var.Y).a(j, Float.intBitsToFloat((int) (j2 >> 32)));
            ((ip9) yq3Var.Z).a(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
            ed9 ed9VarI = I(this.h);
            if (ed9VarI != null) {
                long j3 = ed9VarI.b;
                long j4 = ed9VarI.a;
                ((ip9) yq3Var.Y).a(j3, Float.intBitsToFloat((int) (j4 >> 32)));
                ((ip9) yq3Var.Z).a(j3, Float.intBitsToFloat((int) (j4 & 4294967295L)));
                ad7VarE.X = ((ed9) ad7VarE.X).a(ed9VarI);
            }
            v13 ji6Var = new ji6((Object) this, (Object) ad7VarE, ek1Var, (byte) 15);
            fd9Var.j0 = 1;
            if (F(ji6Var, fd9Var) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                x32.R(obj);
                return dj9.a;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x32.R(obj);
        v13 v13Var = (v13) this.c;
        gp9 gp9Var = new gp9(yr8.a(((ip9) yq3Var.Y).b(Float.MAX_VALUE), ((ip9) yq3Var.Z).b(Float.MAX_VALUE)));
        fd9Var.j0 = 2;
    }

    @Override // defpackage.qd5
    public final boolean b(jn6 jn6Var) {
        int i = jn6Var.f;
        return i == 10 || i == 11 || i == 12;
    }

    @Override // defpackage.qd5
    public final boolean u(jn6 jn6Var) {
        hg0 hg0Var;
        vj1 vj1Var;
        long j;
        er7 er7Var = this.g.Y;
        rn6 rn6Var = (rn6) i81.L0(jn6Var.a);
        if (rn6Var == null) {
            return this.a;
        }
        long j2 = rn6Var.l;
        if (jn6Var.f == 10 && H(j2)) {
            List listB = rn6Var.b();
            int size = listB.size();
            for (int i = 0; i < size; i++) {
                if (H(((ta3) listB.get(i)).d)) {
                }
            }
            return this.a;
        }
        List listB2 = rn6Var.b();
        int size2 = listB2.size();
        int i2 = 0;
        boolean z = false;
        while (true) {
            hg0Var = this.h;
            vj1Var = this.f;
            if (i2 >= size2) {
                break;
            }
            ta3 ta3Var = (ta3) listB2.get(i2);
            long j3 = ta3Var.d ^ (-9223372034707292160L);
            float fE = er7Var.e(vj1.c(vj1Var.m(j3)));
            if (fE < 0.0f ? er7Var.a.b() : fE > 0.0f ? er7Var.a.d() : false) {
                j = j2;
                z = !(hg0Var.b(new ed9(j3, ta3Var.a, false)) instanceof hw0) || z;
            } else {
                j = j2;
            }
            i2++;
            j2 = j;
        }
        long j4 = j2 ^ (-9223372034707292160L);
        boolean z2 = jn6Var.f == 12;
        float fE2 = er7Var.e(vj1.c(vj1Var.m(j4)));
        if ((fE2 < 0.0f ? er7Var.a.b() : fE2 > 0.0f ? er7Var.a.d() : false) || z2) {
            z = !(hg0Var.b(new ed9(j4, rn6Var.b, z2)) instanceof hw0) || z;
        }
        return z || this.a;
    }
}
