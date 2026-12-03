package defpackage;

import android.graphics.Path;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class x86 extends io9 {
    public nf0 b;
    public float f;
    public nf0 g;
    public float k;
    public float m;
    public boolean p;
    public bq8 q;
    public final sj r;
    public sj s;
    public sj t;
    public final g84 u;
    public float c = 1.0f;
    public List d = ge2.X;
    public float e = 1.0f;
    public int h = 0;
    public int i = 0;
    public float j = 4.0f;
    public float l = 1.0f;
    public boolean n = true;
    public boolean o = true;

    public x86() {
        sj sjVarA = vj.a();
        this.r = sjVarA;
        this.s = sjVarA;
        this.u = q42.I(fc4.Y, new ou5((byte) 10));
    }

    @Override // defpackage.io9
    public final void a(n92 n92Var) {
        bq8 bq8Var;
        if (this.n) {
            m52.S(this.d, this.r);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        nf0 nf0Var = this.b;
        if (nf0Var != null) {
            n92.E0(n92Var, this.s, nf0Var, this.c, null, 0, 56);
        }
        nf0 nf0Var2 = this.g;
        if (nf0Var2 != null) {
            bq8 bq8Var2 = this.q;
            if (this.o || bq8Var2 == null) {
                bq8 bq8Var3 = new bq8(this.f, this.j, this.h, this.i, null, 16);
                this.q = bq8Var3;
                this.o = false;
                bq8Var = bq8Var3;
            } else {
                bq8Var = bq8Var2;
            }
            n92.E0(n92Var, this.s, nf0Var2, this.e, bq8Var, 0, 48);
        }
    }

    public final void e() {
        float f = this.k;
        sj sjVar = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            this.s = sjVar;
            return;
        }
        sj sjVar2 = this.s;
        if (sjVar2 != sjVar) {
            int i = sjVar2.a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.s.k();
            this.s.l(i);
        } else {
            this.s = vj.a();
        }
        g84 g84Var = this.u;
        ((uj) g84Var.getValue()).b(sjVar);
        float length = ((uj) g84Var.getValue()).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((uj) g84Var.getValue()).a(f4, f5, this.s);
            return;
        }
        sj sjVarA = this.t;
        if (sjVarA == null) {
            sjVarA = vj.a();
            this.t = sjVarA;
        }
        sjVarA.j();
        ((uj) g84Var.getValue()).a(f4, length, sjVarA);
        sj.a(this.s, sjVarA);
        sjVarA.j();
        ((uj) g84Var.getValue()).a(0.0f, f5, sjVarA);
        sj.a(this.s, sjVarA);
    }

    public final String toString() {
        return this.r.toString();
    }
}
