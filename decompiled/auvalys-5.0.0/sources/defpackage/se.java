package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class se extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public long k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ se(long j, Object obj, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = j;
        this.l0 = obj;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((se) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return ((se) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        switch (b) {
            case 0:
                return new se((a86) obj2, ek1Var);
            case 1:
                return new se(obj2, this.k0, ek1Var, (byte) 1);
            case 2:
                return new se(this.k0, obj2, ek1Var, (byte) 2);
            case 3:
                return new se(this.k0, obj2, ek1Var, (byte) 3);
            default:
                return new se(obj2, this.k0, ek1Var, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:33:0x008c). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long jNanoTime;
        long j;
        yi8 yi8Var;
        switch (this.i0) {
            case 0:
                a86 a86Var = (a86) this.l0;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    jNanoTime = System.nanoTime() - ((long) (a86Var.h() * 1.0E9f));
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jNanoTime = this.k0;
                    x32.R(obj);
                }
                do {
                    a86Var.i((System.nanoTime() - jNanoTime) / 1.0E9f);
                    this.k0 = jNanoTime;
                    this.j0 = true;
                } while (s38.z0(50L, this) != jm1Var);
                return jm1Var;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    ju5 ju5Var = ((km) this.l0).h0;
                    long j2 = this.k0;
                    this.j0 = true;
                    if (ju5Var.b(j2, this) == jm1Var2) {
                        return jm1Var2;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 2:
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    long j3 = this.k0;
                    this.j0 = true;
                    if (s38.A0(j3, this) == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                nk0 nk0Var = (nk0) this.l0;
                synchronized (nk0Var.r) {
                    if (!nk0Var.c() && !nk0Var.t.equals(tn0.R) && !nk0Var.t.equals(tn0.Q)) {
                        Log.d("CXCP", "Restarting " + nk0Var + "...");
                        nk0Var.m.j();
                        nk0Var.f();
                        nk0Var.e();
                    }
                }
                return dj9.a;
            case 3:
                c86 c86Var = (c86) this.l0;
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                if (!z4) {
                    x32.R(obj);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    fk7 fk7Var = ym4.a;
                    c86Var.i(jCurrentTimeMillis);
                    j = this.k0;
                    fk7 fk7Var2 = ym4.a;
                    if (j > c86Var.h()) {
                    }
                } else {
                    if (!z4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    fk7 fk7Var3 = ym4.a;
                    c86Var.i(jCurrentTimeMillis2);
                    j = this.k0;
                    fk7 fk7Var22 = ym4.a;
                    if (j > c86Var.h()) {
                        this.j0 = true;
                        if (s38.z0(250L, this) == jm1Var4) {
                            return jm1Var4;
                        }
                        long jCurrentTimeMillis22 = System.currentTimeMillis();
                        fk7 fk7Var32 = ym4.a;
                        c86Var.i(jCurrentTimeMillis22);
                        j = this.k0;
                        fk7 fk7Var222 = ym4.a;
                        if (j > c86Var.h()) {
                            return dj9.a;
                        }
                    }
                }
            default:
                xa7 xa7Var = (xa7) this.l0;
                jm1 jm1Var5 = jm1.X;
                boolean z5 = this.j0;
                if (!z5) {
                    x32.R(obj);
                    px1 px1Var = w32.a;
                    mw1 mw1Var = mw1.Z;
                    lu0 lu0Var = new lu0((Object) xa7Var, this.k0, (ek1) null, (byte) 5);
                    this.j0 = true;
                    obj = rr5.x0(mw1Var, lu0Var, this);
                    if (obj == jm1Var5) {
                        return jm1Var5;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                za7 za7Var = (za7) obj;
                if (za7Var != null && ((yi8Var = xa7Var.f) == null || !yi8Var.d())) {
                    xa7Var.b(new pb7(za7Var));
                }
                return dj9.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(a86 a86Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 0;
        this.l0 = a86Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ se(Object obj, long j, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.k0 = j;
    }
}
