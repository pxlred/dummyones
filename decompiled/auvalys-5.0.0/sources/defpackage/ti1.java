package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ti1 implements n68, f74 {
    public long b;
    public ArrayList c;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.n68
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ek1 ek1Var) throws Throwable {
        si1 si1Var;
        ad7 ad7Var;
        Throwable th;
        v22 t22Var;
        if (ek1Var instanceof si1) {
            si1Var = (si1) ek1Var;
            int i = si1Var.k0;
            if ((i & Integer.MIN_VALUE) != 0) {
                si1Var.k0 = i - Integer.MIN_VALUE;
            } else {
                si1Var = new si1(this, (fk1) ek1Var);
            }
        }
        Object obj = si1Var.i0;
        int i2 = si1Var.k0;
        if (i2 == 0) {
            x32.R(obj);
            if (qi1.k(this.b)) {
                ad7 ad7Var2 = new ad7();
                try {
                    si1Var.h0 = ad7Var2;
                    si1Var.k0 = 1;
                    dt0 dt0Var = new dt0(1, a52.N(si1Var));
                    dt0Var.q();
                    ad7Var2.X = dt0Var;
                    this.c.add(dt0Var);
                    Object objO = dt0Var.o();
                    jm1 jm1Var = jm1.X;
                    if (objO == jm1Var) {
                        return jm1Var;
                    }
                    ad7Var = ad7Var2;
                    ArrayList arrayList = this.c;
                    eh9.S(arrayList).remove(ad7Var.X);
                } catch (Throwable th2) {
                    ad7Var = ad7Var2;
                    th = th2;
                    ArrayList arrayList2 = this.c;
                    eh9.S(arrayList2).remove(ad7Var.X);
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ad7Var = si1Var.h0;
            try {
                x32.R(obj);
                ArrayList arrayList3 = this.c;
                eh9.S(arrayList3).remove(ad7Var.X);
            } catch (Throwable th3) {
                th = th3;
                ArrayList arrayList22 = this.c;
                eh9.S(arrayList22).remove(ad7Var.X);
                throw th;
            }
        }
        long j = this.b;
        int iH = qi1.h(j);
        v22 t22Var2 = u22.a;
        if (iH != Integer.MAX_VALUE) {
            t22.a(iH);
            t22Var = new t22(iH);
        } else {
            t22Var = t22Var2;
        }
        int iG = qi1.g(j);
        if (iG != Integer.MAX_VALUE) {
            t22.a(iG);
            t22Var2 = new t22(iG);
        }
        return new e68(t22Var, t22Var2);
    }

    public final void g(long j) {
        this.b = j;
        if (qi1.k(j)) {
            return;
        }
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return;
        }
        this.c = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ek1) obj).u(dj9.a);
        }
    }

    @Override // defpackage.f74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        g(j);
        ud6 ud6VarS = x75Var.S(j);
        return e85Var.c0(ud6VarS.X, ud6VarS.Y, he2.X, new z0(ud6VarS, (byte) 5));
    }
}
