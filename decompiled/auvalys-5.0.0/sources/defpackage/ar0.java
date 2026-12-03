package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ar0 {
    public static final long j;
    public static final long k;
    public final xd5 a;
    public final im0 b;
    public final fm0 c;
    public final jm0 d;
    public final mm0 e;
    public final hx8 f;
    public final op0 g;
    public final x89 h;
    public final ed1 i;

    static {
        ww1 ww1Var = ta2.Y;
        xa2 xa2Var = xa2.SECONDS;
        j = o32.b0(3, xa2Var);
        k = o32.b0(2, xa2Var);
    }

    public ar0(xd5 xd5Var, im0 im0Var, fm0 fm0Var, jm0 jm0Var, mm0 mm0Var, hx8 hx8Var, op0 op0Var, x89 x89Var) {
        im0Var.getClass();
        fm0Var.getClass();
        jm0Var.getClass();
        mm0Var.getClass();
        hx8Var.getClass();
        x89Var.getClass();
        this.a = xd5Var;
        this.b = im0Var;
        this.c = fm0Var;
        this.d = jm0Var;
        this.e = mm0Var;
        this.f = hx8Var;
        this.g = op0Var;
        this.h = x89Var;
        this.i = new ed1();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, int i, long j2, ml0 ml0Var, f00 f00Var, fk1 fk1Var) {
        wq0 wq0Var;
        f00 f00Var2;
        String str2;
        ml0 ml0Var2;
        int i2;
        long j3;
        if (fk1Var instanceof wq0) {
            wq0Var = (wq0) fk1Var;
            int i3 = wq0Var.o0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wq0Var.o0 = i3 - Integer.MIN_VALUE;
            } else {
                wq0Var = new wq0(this, fk1Var);
            }
        }
        Object obj = wq0Var.m0;
        int i4 = wq0Var.o0;
        jm1 jm1Var = jm1.X;
        if (i4 == 0) {
            x32.R(obj);
            wq0Var.h0 = str;
            wq0Var.i0 = ml0Var;
            f00Var2 = f00Var;
            wq0Var.j0 = f00Var2;
            wq0Var.k0 = i;
            wq0Var.l0 = j2;
            wq0Var.o0 = 1;
            Object objE = this.b.e(str, wq0Var);
            if (objE != jm1Var) {
                str2 = str;
                ml0Var2 = ml0Var;
                i2 = i;
                j3 = j2;
                obj = objE;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                x32.R(obj);
                return obj;
            }
            qi0.p("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        long j4 = wq0Var.l0;
        int i5 = wq0Var.k0;
        f00Var2 = wq0Var.j0;
        ml0 ml0Var3 = wq0Var.i0;
        String str3 = wq0Var.h0;
        x32.R(obj);
        i2 = i5;
        j3 = j4;
        ml0Var2 = ml0Var3;
        str2 = str3;
        f00 f00Var3 = f00Var2;
        op0 op0Var = this.g;
        zq0 zq0Var = new zq0(this, str2, new vf(str2, (lp0) obj, i2, j3, this.f, this.c, ml0Var2, this.d, this.e, this.h, f00Var3, op0Var.a, op0Var.b), null);
        wq0Var.h0 = null;
        wq0Var.i0 = null;
        wq0Var.j0 = null;
        wq0Var.k0 = i2;
        wq0Var.l0 = j3;
        wq0Var.o0 = 2;
        sr8 sr8Var = new sr8(wq0Var, wq0Var.z());
        Object objH = ur8.h(sr8Var, true, sr8Var, zq0Var);
        return objH == jm1Var ? jm1Var : objH;
    }
}
