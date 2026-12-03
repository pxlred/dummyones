package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ne9 {
    public final cr5 a;
    public final ne9 b;
    public final String c;
    public final e86 d = n62.N(c());
    public final e86 e = n62.N(null);
    public final e86 f = n62.N(new ke9(c(), c()));
    public final c86 g = new c86(0);
    public final c86 h = new c86(Long.MIN_VALUE);
    public final e86 i;
    public final r98 j;
    public final r98 k;
    public final e86 l;

    public ne9(cr5 cr5Var, oe9 oe9Var, String str) {
        this.a = cr5Var;
        this.b = oe9Var;
        this.c = str;
        Boolean bool = Boolean.FALSE;
        this.i = n62.N(bool);
        this.j = new r98();
        this.k = new r98();
        this.l = n62.N(bool);
        o98.b(new fe9(this, (byte) 1));
    }

    public final void a(Object obj, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1493585151);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(obj) : b33Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.g(this) ? 32 : 16;
        }
        byte b2 = 0;
        if (!b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            b33Var.V();
        } else if (h()) {
            b33Var.b0(467722849);
            b33Var.q(false);
        } else {
            b33Var.b0(466062241);
            l(obj);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z || objP == zh0Var) {
                objP = o98.b(new fe9(this, b2));
                b33Var.k0(objP);
            }
            if (((Boolean) ((pj8) objP).getValue()).booleanValue()) {
                b33Var.b0(466470356);
                Object objP2 = b33Var.P();
                if (objP2 == zh0Var) {
                    objP2 = mj7.s0(b33Var);
                    b33Var.k0(objP2);
                }
                im1 im1Var = (im1) objP2;
                boolean zI = b33Var.i(im1Var) | (i3 == 32);
                Object objP3 = b33Var.P();
                if (zI || objP3 == zh0Var) {
                    objP3 = new rm8((Object) im1Var, (Object) this, (byte) 17);
                    b33Var.k0(objP3);
                }
                mj7.S(im1Var, this, (h13) objP3, b33Var);
                b33Var.q(false);
            } else {
                b33Var.b0(467712929);
                b33Var.q(false);
            }
            b33Var.q(false);
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq8(this, obj, i, b);
        }
    }

    public final long b() {
        r98 r98Var = this.j;
        int size = r98Var.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            jMax = Math.max(jMax, ((le9) r98Var.get(i)).n0.h());
        }
        r98 r98Var2 = this.k;
        int size2 = r98Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            jMax = Math.max(jMax, ((ne9) r98Var2.get(i2)).b());
        }
        return jMax;
    }

    public final Object c() {
        return this.a.b.getValue();
    }

    public final boolean d() {
        r98 r98Var = this.j;
        int size = r98Var.size();
        for (int i = 0; i < size; i++) {
            ((le9) r98Var.get(i)).getClass();
        }
        r98 r98Var2 = this.k;
        int size2 = r98Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (((ne9) r98Var2.get(i2)).d()) {
                return true;
            }
        }
        return false;
    }

    public final long e() {
        ne9 ne9Var = this.b;
        return ne9Var != null ? ne9Var.e() : this.g.h();
    }

    public final je9 f() {
        return (je9) this.f.getValue();
    }

    public final Object g() {
        return this.d.getValue();
    }

    public final boolean h() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    public final void i(long j, boolean z) {
        cr5 cr5Var = this.a;
        e86 e86Var = cr5Var.a;
        c86 c86Var = this.h;
        if (c86Var.h() == Long.MIN_VALUE) {
            c86Var.i(j);
            cr5Var.a.setValue(Boolean.TRUE);
        } else if (!((Boolean) e86Var.getValue()).booleanValue()) {
            e86Var.setValue(Boolean.TRUE);
        }
        this.i.setValue(Boolean.FALSE);
        r98 r98Var = this.j;
        int size = r98Var.size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            le9 le9Var = (le9) r98Var.get(i);
            e86 e86Var2 = le9Var.i0;
            e86 e86Var3 = le9Var.i0;
            if (!((Boolean) e86Var2.getValue()).booleanValue()) {
                long jC = z ? le9Var.a().c() : j;
                le9Var.e(le9Var.a().g(jC));
                le9Var.m0 = le9Var.a().e(jC);
                if (le9Var.a().f(jC)) {
                    e86Var3.setValue(Boolean.TRUE);
                }
            }
            if (!((Boolean) e86Var3.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        r98 r98Var2 = this.k;
        int size2 = r98Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ne9 ne9Var = (ne9) r98Var2.get(i2);
            if (!tt3.o0(ne9Var.d.getValue(), ne9Var.c())) {
                ne9Var.i(j, z);
            }
            if (!tt3.o0(ne9Var.d.getValue(), ne9Var.c())) {
                z2 = false;
            }
        }
        if (z2) {
            j();
        }
    }

    public final void j() {
        this.h.i(Long.MIN_VALUE);
        cr5 cr5Var = this.a;
        if (cr5Var instanceof cr5) {
            cr5Var.b.setValue(this.d.getValue());
        }
        if (this.b == null) {
            this.g.i(0L);
        }
        cr5Var.a.setValue(Boolean.FALSE);
        r98 r98Var = this.k;
        int size = r98Var.size();
        for (int i = 0; i < size; i++) {
            ((ne9) r98Var.get(i)).j();
        }
    }

    public final void k(Object obj, Object obj2) {
        this.h.i(Long.MIN_VALUE);
        cr5 cr5Var = this.a;
        cr5Var.a.setValue(Boolean.FALSE);
        boolean zH = h();
        e86 e86Var = this.d;
        if (!zH || !tt3.o0(c(), obj) || !tt3.o0(e86Var.getValue(), obj2)) {
            if (!tt3.o0(c(), obj) && (cr5Var instanceof cr5)) {
                cr5Var.b.setValue(obj);
            }
            e86Var.setValue(obj2);
            this.l.setValue(Boolean.TRUE);
            this.f.setValue(new ke9(obj, obj2));
        }
        r98 r98Var = this.k;
        int size = r98Var.size();
        for (int i = 0; i < size; i++) {
            ne9 ne9Var = (ne9) r98Var.get(i);
            ne9Var.getClass();
            if (ne9Var.h()) {
                ne9Var.k(ne9Var.c(), ne9Var.d.getValue());
            }
        }
        r98 r98Var2 = this.j;
        int size2 = r98Var2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((le9) r98Var2.get(i2)).b();
        }
    }

    public final void l(Object obj) {
        e86 e86Var = this.d;
        Object value = e86Var.getValue();
        if (tt3.o0(value, obj)) {
            return;
        }
        this.f.setValue(new ke9(value, obj));
        this.a.b.setValue(value);
        e86Var.setValue(obj);
        if (this.h.h() == Long.MIN_VALUE) {
            this.i.setValue(Boolean.TRUE);
        }
        List listS1 = i81.s1(this.j);
        int size = listS1.size();
        for (int i = 0; i < size; i++) {
            ((le9) listS1.get(i)).j0.i(-2.0f);
        }
    }

    public final String toString() {
        r98 r98Var = this.j;
        int size = r98Var.size();
        String str = "Transition animation values: ";
        for (int i = 0; i < size; i++) {
            str = str + ((le9) r98Var.get(i)) + ", ";
        }
        return str;
    }
}
