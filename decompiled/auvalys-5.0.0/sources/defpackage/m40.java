package defpackage;

import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m40 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m40(int i, ek1 ek1Var, byte b) {
        super(i, ek1Var);
        this.i0 = b;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) throws Throwable {
        byte b = this.i0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((m40) o((ek1) obj2, (Context) obj)).q(dj9Var);
            case 1:
                ((m40) o((ek1) obj2, (fw6) obj)).q(dj9Var);
                return jm1Var;
            case 2:
                return ((m40) o((ek1) obj2, (Context) obj)).q(dj9Var);
            case 3:
                ((m40) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return jm1Var;
            case 4:
                return ((m40) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 5:
                return ((m40) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 6:
                return ((m40) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((m40) o((ek1) obj2, (Context) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                m40 m40Var = new m40(2, ek1Var, (byte) 0);
                m40Var.k0 = obj;
                return m40Var;
            case 1:
                m40 m40Var2 = new m40(2, ek1Var, (byte) 1);
                m40Var2.k0 = obj;
                return m40Var2;
            case 2:
                m40 m40Var3 = new m40(2, ek1Var, (byte) 2);
                m40Var3.k0 = obj;
                return m40Var3;
            case 3:
                m40 m40Var4 = new m40(2, ek1Var, (byte) 3);
                m40Var4.k0 = obj;
                return m40Var4;
            case 4:
                m40 m40Var5 = new m40(2, ek1Var, (byte) 4);
                m40Var5.k0 = obj;
                return m40Var5;
            case 5:
                m40 m40Var6 = new m40(2, ek1Var, (byte) 5);
                m40Var6.k0 = obj;
                return m40Var6;
            case 6:
                m40 m40Var7 = new m40(2, ek1Var, (byte) 6);
                m40Var7.k0 = obj;
                return m40Var7;
            default:
                m40 m40Var8 = new m40(2, ek1Var, (byte) 7);
                m40Var8.k0 = obj;
                return m40Var8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00a5 -> B:38:0x00a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00de -> B:103:0x00e2). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objA;
        x41 x41Var;
        Object tg7Var;
        im1 im1Var;
        byte b = this.i0;
        zl1 zl1Var = this.Y;
        dj9 dj9Var = dj9.a;
        jm1 jm1Var = jm1.X;
        switch (b) {
            case 0:
                Context context = (Context) this.k0;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.k0 = null;
                    this.j0 = true;
                    if (fb8.d.getValue() != null) {
                        objA = dj9Var;
                    } else {
                        x51 x51Var = x51.a;
                        x51.g();
                        objA = b8.a.a(context, this);
                        if (objA != jm1Var) {
                        }
                    }
                    if (objA == jm1Var) {
                        break;
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 1:
                fw6 fw6Var = (fw6) this.k0;
                boolean z2 = this.j0;
                if (z2 && !z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    do {
                        x41Var = new x41((Object) fw6Var, (byte) 28);
                        this.k0 = fw6Var;
                        this.j0 = true;
                        zl1Var.getClass();
                    } while (a52.H(zl1Var).o0(this, new g53(x41Var, (byte) 1)) != jm1Var);
                }
            case 2:
                Context context2 = (Context) this.k0;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    gs4.a.k();
                    xt4 xt4Var = xt4.a;
                    this.k0 = null;
                    this.j0 = true;
                    if (xt4Var.e(context2, this) == jm1Var) {
                        break;
                    }
                } else if (!z3) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
            case 3:
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    y67 y67Var = yf6.d;
                    a7 a7Var = new a7((byte) 17);
                    this.k0 = null;
                    this.j0 = true;
                    if (y67Var.X.a(a7Var, this) == jm1Var) {
                    }
                } else if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                }
                ju1.j();
                break;
            case 4:
                im1 im1Var2 = (im1) this.k0;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    if (r55.X(im1Var2)) {
                    }
                } else if (!z5) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    try {
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    bq bqVar = lq4.a;
                    lq4.p();
                    tg7Var = dj9Var;
                    Throwable thA = ug7.a(tg7Var);
                    if (thA != null) {
                        Log.w("AuvalysLive", "tick failed: ".concat(thA.getClass().getSimpleName()));
                    }
                    if (r55.X(im1Var2)) {
                        this.k0 = im1Var2;
                        this.j0 = true;
                        if (s38.z0(500L, this) == jm1Var) {
                            break;
                        }
                        bq bqVar2 = lq4.a;
                        lq4.p();
                        tg7Var = dj9Var;
                        Throwable thA2 = ug7.a(tg7Var);
                        if (thA2 != null) {
                        }
                        if (r55.X(im1Var2)) {
                        }
                    }
                }
                break;
            case 5:
                im1 im1Var3 = (im1) this.k0;
                boolean z6 = this.j0;
                if (!z6) {
                    x32.R(obj);
                    ln4 ln4Var = ln4.a;
                    ln4.i();
                    if (r55.X(im1Var3)) {
                    }
                } else if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    if (gs4.b.getValue() != null) {
                        ln4 ln4Var2 = ln4.a;
                        ln4.i();
                    }
                    if (r55.X(im1Var3) && gs4.b.getValue() != null) {
                        this.k0 = im1Var3;
                        this.j0 = true;
                        if (s38.z0(30000L, this) == jm1Var) {
                            break;
                        }
                        if (gs4.b.getValue() != null) {
                        }
                        if (r55.X(im1Var3)) {
                        }
                    }
                }
                break;
            case 6:
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    im1Var = (im1) this.k0;
                } else if (!z7) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    im1Var = (im1) this.k0;
                    x32.R(obj);
                }
                while (y12.k0(im1Var.H())) {
                    lj5 lj5Var = new lj5((byte) 22);
                    this.k0 = im1Var;
                    this.j0 = true;
                    zl1Var.getClass();
                    if (a52.H(zl1Var).o0(this, lj5Var) == jm1Var) {
                        break;
                    }
                }
                break;
            default:
                Context context3 = (Context) this.k0;
                boolean z8 = this.j0;
                if (!z8) {
                    x32.R(obj);
                    n29 n29Var = n29.a;
                    this.k0 = null;
                    this.j0 = true;
                    if (n29Var.b(context3, this) == jm1Var) {
                        break;
                    }
                } else if (!z8) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    break;
                }
                break;
        }
        return jm1Var;
    }
}
