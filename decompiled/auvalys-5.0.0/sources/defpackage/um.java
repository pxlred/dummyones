package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class um {
    public final bh9 a;
    public final Object b;
    public final String c;
    public final ro d;
    public final e86 e;
    public final e86 f;
    public final lr5 g;
    public final li8 h;
    public final wo i;
    public final wo j;
    public wo k;
    public wo l;

    public um(Object obj, bh9 bh9Var, Object obj2, String str) {
        this.a = bh9Var;
        this.b = obj2;
        this.c = str;
        ro roVar = new ro(bh9Var, obj, null, 60);
        this.d = roVar;
        this.e = n62.N(Boolean.FALSE);
        this.f = n62.N(obj);
        this.g = new lr5();
        this.h = new li8(obj2);
        wo woVar = roVar.Z;
        boolean z = woVar instanceof so;
        wo woVar2 = z ? rr5.e : woVar instanceof to ? rr5.f : woVar instanceof uo ? rr5.g : rr5.h;
        this.i = woVar2;
        wo woVar3 = z ? rr5.a : woVar instanceof to ? rr5.b : woVar instanceof uo ? rr5.c : rr5.d;
        this.j = woVar3;
        this.k = woVar2;
        this.l = woVar3;
    }

    public static Object b(um umVar, Object obj, qo qoVar, Float f, h13 h13Var, ek1 ek1Var, int i) {
        if ((i & 2) != 0) {
            qoVar = umVar.h;
        }
        qo qoVar2 = qoVar;
        Object objB = f;
        if ((i & 4) != 0) {
            objB = umVar.a.b.b(umVar.d.Z);
        }
        Object obj2 = objB;
        if ((i & 8) != 0) {
            h13Var = null;
        }
        return umVar.a(obj, qoVar2, obj2, h13Var, ek1Var);
    }

    public final Object a(Object obj, qo qoVar, Object obj2, h13 h13Var, ek1 ek1Var) {
        Object objE = e();
        bh9 bh9Var = this.a;
        return lr5.a(this.g, new rm(this, obj2, new sy8(qoVar, bh9Var, objE, obj, (wo) bh9Var.a.b(obj2)), this.d.h0, h13Var, null), ek1Var);
    }

    public final Object c(Object obj) {
        if (!tt3.o0(this.k, this.i) || !tt3.o0(this.l, this.j)) {
            bh9 bh9Var = this.a;
            wo woVar = (wo) bh9Var.a.b(obj);
            int iB = woVar.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (woVar.a(i) < this.k.a(i) || woVar.a(i) > this.l.a(i)) {
                    woVar.e(v62.A(woVar.a(i), this.k.a(i), this.l.a(i)), i);
                    z = true;
                }
            }
            if (z) {
                return bh9Var.b.b(woVar);
            }
        }
        return obj;
    }

    public final void d() {
        ro roVar = this.d;
        roVar.Z.d();
        roVar.h0 = Long.MIN_VALUE;
        this.e.setValue(Boolean.FALSE);
    }

    public final Object e() {
        return this.d.Y.getValue();
    }

    public final boolean f() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final Object g(ek1 ek1Var, Object obj) {
        Object objA = lr5.a(this.g, new sm(this, obj, null, (byte) 0), ek1Var);
        return objA == jm1.X ? objA : dj9.a;
    }

    public final Object h(vt8 vt8Var) {
        Object objA = lr5.a(this.g, new tm(this, null, (byte) 0), vt8Var);
        return objA == jm1.X ? objA : dj9.a;
    }

    public /* synthetic */ um(Object obj, bh9 bh9Var, Object obj2, int i) {
        this(obj, bh9Var, (i & 4) != 0 ? null : obj2, "Animatable");
    }
}
