package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class md {
    public final im1 a;
    public final bq b;
    public final String c;
    public final boolean d;
    public final e86 e;
    public final e86 f;
    public final e86 g;
    public final e86 h;
    public final e86 i;
    public final e86 j;
    public final mu7 k;
    public final y67 l;

    public md(bq bqVar, im1 im1Var, String str) {
        str.getClass();
        this.a = im1Var;
        this.b = bqVar;
        this.c = str;
        p34 p34Var = xk1.a;
        this.d = zp8.N(str, "local:", false);
        ek1 ek1Var = null;
        this.e = n62.N(null);
        this.f = n62.N(null);
        Boolean bool = Boolean.FALSE;
        this.g = n62.N(bool);
        this.h = n62.N(null);
        this.i = n62.N(ge2.X);
        this.j = n62.N(bool);
        this.k = new mu7();
        this.l = s22.p0(a66.t(bqVar), im1Var, new kj8(5000L, Long.MAX_VALUE), s65.d);
        rr5.Y(im1Var, null, null, new fd(this, ek1Var, (byte) 0), 3);
        rr5.Y(im1Var, null, null, new fd(this, ek1Var, (byte) 1), 3);
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        jd jdVar;
        if (fk1Var instanceof jd) {
            jdVar = (jd) fk1Var;
            int i = jdVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                jdVar.j0 = i - Integer.MIN_VALUE;
            } else {
                jdVar = new jd(this, fk1Var);
            }
        }
        Object obj = jdVar.h0;
        int i2 = jdVar.j0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            px1 px1Var = w32.a;
            mw1 mw1Var = mw1.Z;
            k0 k0Var = new k0((Object) this, ek1Var, (byte) 2);
            jdVar.j0 = 1;
            Object objX0 = rr5.x0(mw1Var, k0Var, jdVar);
            jm1 jm1Var = jm1.X;
            if (objX0 == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        return dj9.a;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        e86 e86Var = this.g;
        if (((Boolean) e86Var.getValue()).booleanValue()) {
            return;
        }
        e86Var.setValue(Boolean.TRUE);
        this.f.setValue(null);
        rr5.Y(this.a, null, null, new d7((Object) this, (ek1) null, (byte) 1), 3);
    }
}
