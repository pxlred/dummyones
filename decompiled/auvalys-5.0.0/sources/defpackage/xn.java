package defpackage;

import java.io.OutputStream;
import java.time.Duration;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class xn extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ String l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xn(String str, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((xn) o((ek1) obj2, (OutputStream) obj)).q(dj9Var);
            case 1:
                return ((xn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 2:
                return ((xn) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((xn) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        String str = this.l0;
        switch (b) {
            case 0:
                xn xnVar = new xn(str, ek1Var, (byte) 0);
                xnVar.k0 = obj;
                return xnVar;
            case 1:
                xn xnVar2 = new xn(str, ek1Var, (byte) 1);
                xnVar2.k0 = obj;
                return xnVar2;
            case 2:
                xn xnVar3 = new xn(str, ek1Var, (byte) 2);
                xnVar3.k0 = obj;
                return xnVar3;
            default:
                xn xnVar4 = new xn(str, ek1Var, (byte) 3);
                xnVar4.k0 = obj;
                return xnVar4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws ug8 {
        Throwable thA;
        Object tg7Var = null;
        switch (this.i0) {
            case 0:
                dj9 dj9Var = dj9.a;
                OutputStream outputStream = (OutputStream) this.k0;
                jm1 jm1Var = jm1.X;
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    ig8 ig8Var = k.e;
                    if (ig8Var == null) {
                        qi0.p("Spotify not started");
                        return null;
                    }
                    String str = this.l0;
                    this.k0 = null;
                    this.j0 = true;
                    og8 og8Var = ig8Var.c;
                    Duration durationOfSeconds = Duration.ofSeconds(45L);
                    durationOfSeconds.getClass();
                    Object objC = og8Var.c(str, 12582912L, outputStream, durationOfSeconds, this);
                    if (objC != jm1Var) {
                        objC = dj9Var;
                    }
                    if (objC == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9Var;
            case 1:
                jm1 jm1Var2 = jm1.X;
                boolean z2 = this.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        String str2 = this.l0;
                        if (str2 != null) {
                            v2a v2aVar = sd0.s;
                            if (v2aVar == null || !v2aVar.d()) {
                                v2aVar = null;
                            }
                            if (v2aVar == null) {
                                v2aVar = null;
                            }
                            if (v2aVar != null) {
                                this.k0 = null;
                                this.j0 = true;
                                if (v2aVar.i(str2, false, this) == jm1Var2) {
                                    return jm1Var2;
                                }
                            }
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused) {
                }
                return dj9.a;
            case 2:
                jm1 jm1Var3 = jm1.X;
                boolean z3 = this.j0;
                try {
                    if (!z3) {
                        x32.R(obj);
                        String str3 = this.l0;
                        if (str3 != null) {
                            v2a v2aVar2 = sd0.s;
                            if (v2aVar2 == null || !v2aVar2.d()) {
                                v2aVar2 = null;
                            }
                            if (v2aVar2 == null) {
                                v2aVar2 = null;
                            }
                            if (v2aVar2 != null) {
                                this.k0 = null;
                                this.j0 = true;
                                if (v2aVar2.i(str3, false, this) == jm1Var3) {
                                    return jm1Var3;
                                }
                            }
                        }
                    } else {
                        if (!z3) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                } catch (Throwable unused2) {
                }
                return dj9.a;
            default:
                Object obj2 = dj9.a;
                jm1 jm1Var4 = jm1.X;
                boolean z4 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z4) {
                    x32.R(obj);
                    String str4 = this.l0;
                    v2a v2aVar3 = sd0.s;
                    if (v2aVar3 == null || !v2aVar3.d()) {
                        v2aVar3 = null;
                    }
                    if (v2aVar3 != null) {
                        this.k0 = null;
                        this.j0 = true;
                        if (v2aVar3.h(str4, true, this) == jm1Var4) {
                            return jm1Var4;
                        }
                    }
                    String str5 = this.l0;
                    thA = ug7.a(tg7Var);
                    if (thA != null) {
                        wl1.A("saving ", str5, " on YouTube failed", "AuvalysMenus", thA);
                    }
                    return obj2;
                }
                if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                tg7Var = obj2;
                String str52 = this.l0;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                return obj2;
        }
    }
}
