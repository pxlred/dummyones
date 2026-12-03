package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l73 extends io9 {
    public float[] b;
    public sj h;
    public h13 i;
    public float l;
    public float m;
    public float n;
    public float q;
    public float r;
    public final ArrayList c = new ArrayList();
    public boolean d = true;
    public long e = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
    public List f = ge2.X;
    public boolean g = true;
    public final x41 j = new x41(this, (byte) 23);
    public String k = "";
    public float o = 1.0f;
    public float p = 1.0f;
    public boolean s = true;

    @Override // defpackage.io9
    public final void a(n92 n92Var) {
        if (this.s) {
            float[] fArrA = this.b;
            if (fArrA == null) {
                fArrA = l75.a();
                this.b = fArrA;
            } else {
                l75.d(fArrA);
            }
            l75.g(fArrA, this.q + this.m, this.r + this.n);
            float f = this.l;
            if (fArrA.length >= 16) {
                double d = f * 0.017453292519943295d;
                float fSin = (float) Math.sin(d);
                float fCos = (float) Math.cos(d);
                float f2 = fArrA[0];
                float f3 = fArrA[4];
                float f4 = (fSin * f3) + (fCos * f2);
                float f5 = -fSin;
                float f6 = fArrA[1];
                float f7 = fArrA[5];
                float f8 = (fSin * f7) + (fCos * f6);
                float f9 = fArrA[2];
                float f10 = fArrA[6];
                float f11 = (fSin * f10) + (fCos * f9);
                float f12 = fArrA[3];
                float f13 = fArrA[7];
                fArrA[0] = f4;
                fArrA[1] = f8;
                fArrA[2] = f11;
                fArrA[3] = (fSin * f13) + (fCos * f12);
                fArrA[4] = (f3 * fCos) + (f2 * f5);
                fArrA[5] = (f7 * fCos) + (f6 * f5);
                fArrA[6] = (f10 * fCos) + (f9 * f5);
                fArrA[7] = (fCos * f13) + (f5 * f12);
            }
            l75.e(fArrA, this.o, this.p);
            l75.g(fArrA, -this.m, -this.n);
            this.s = false;
        }
        if (this.g) {
            if (!this.f.isEmpty()) {
                sj sjVarA = this.h;
                if (sjVarA == null) {
                    sjVarA = vj.a();
                    this.h = sjVarA;
                }
                m52.S(this.f, sjVarA);
            }
            this.g = false;
        }
        eq eqVarH0 = n92Var.H0();
        long jF = eqVarH0.F();
        eqVarH0.z().i();
        try {
            n85 n85Var = (n85) eqVarH0.Y;
            float[] fArr = this.b;
            if (fArr != null) {
                ((eq) n85Var.Y).z().k(fArr);
            }
            sj sjVar = this.h;
            if (!this.f.isEmpty() && sjVar != null) {
                n85Var.w(sjVar);
            }
            ArrayList arrayList = this.c;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((io9) arrayList.get(i)).a(n92Var);
            }
            wl1.t(eqVarH0, jF);
        } catch (Throwable th) {
            wl1.t(eqVarH0, jF);
            throw th;
        }
    }

    @Override // defpackage.io9
    public final h13 b() {
        return this.i;
    }

    @Override // defpackage.io9
    public final void d(x41 x41Var) {
        this.i = x41Var;
    }

    public final void e(int i, io9 io9Var) {
        ArrayList arrayList = this.c;
        if (i < arrayList.size()) {
            arrayList.set(i, io9Var);
        } else {
            arrayList.add(io9Var);
        }
        g(io9Var);
        io9Var.d(this.j);
        c();
    }

    public final void f(long j) {
        if (this.d && j != 16) {
            long j2 = this.e;
            if (j2 == 16) {
                this.e = j;
            } else {
                if (p81.h(j2) == p81.h(j) && p81.g(j2) == p81.g(j) && p81.e(j2) == p81.e(j)) {
                    return;
                }
                this.d = false;
                this.e = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
            }
        }
    }

    public final void g(io9 io9Var) {
        if (!(io9Var instanceof x86)) {
            if (io9Var instanceof l73) {
                l73 l73Var = (l73) io9Var;
                if (l73Var.d && this.d) {
                    f(l73Var.e);
                    return;
                } else {
                    this.d = false;
                    this.e = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
                    return;
                }
            }
            return;
        }
        x86 x86Var = (x86) io9Var;
        nf0 nf0Var = x86Var.b;
        if (this.d && nf0Var != null) {
            if (nf0Var instanceof nb8) {
                f(((nb8) nf0Var).a);
            } else {
                this.d = false;
                this.e = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
            }
        }
        nf0 nf0Var2 = x86Var.g;
        if (this.d && nf0Var2 != null) {
            if (nf0Var2 instanceof nb8) {
                f(((nb8) nf0Var2).a);
            } else {
                this.d = false;
                this.e = k75.d(0.0f, 0.0f, 0.0f, 0.0f, l91.u);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.k);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            io9 io9Var = (io9) arrayList.get(i);
            sb.append("\t");
            sb.append(io9Var.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
