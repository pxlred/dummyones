package defpackage;

import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jl0 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public byte j0;
    public int k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl0(v66 v66Var, int i, fj6 fj6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = v66Var;
        this.k0 = i;
        this.m0 = fj6Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((jl0) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                return new jl0((kl0) obj3, (String) obj2, ek1Var);
            case 1:
                return new jl0((v66) obj3, this.k0, (fj6) obj2, ek1Var);
            default:
                return new jl0((th6) obj3, (wb4) obj2, this.k0, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r2.f(r0, r10) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        if (r2.f(0, r10) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e5, code lost:
    
        if (r11 == r5) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0139, code lost:
    
        if (defpackage.s38.A0(r3, r10) == r5) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0139 -> B:72:0x013d). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ArrayList arrayListE;
        int i;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.l0;
        switch (b) {
            case 0:
                kl0 kl0Var = (kl0) obj3;
                String str = (String) obj2;
                byte b2 = this.j0;
                if (b2 == 0) {
                    x32.R(obj);
                    this.j0 = (byte) 1;
                    int i2 = kl0.o;
                    obj = kl0Var.c(str, this);
                    break;
                } else if (b2 == 1) {
                    x32.R(obj);
                } else {
                    if (b2 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i = this.k0;
                    x32.R(obj);
                    int i3 = kl0.o;
                    arrayListE = kl0Var.e();
                    i++;
                    if (i >= 4) {
                        return dj9Var;
                    }
                    if (arrayListE != null && !arrayListE.contains(new vo0(str))) {
                        Log.i("CXCP", "External " + vo0.b(str) + " was removed");
                        return dj9Var;
                    }
                    long j = kl0.n;
                    this.k0 = i;
                    this.j0 = (byte) 2;
                    break;
                }
                if (!((Boolean) obj).booleanValue()) {
                    return dj9Var;
                }
                Log.i("CXCP", "Critical camera error occurred on external ".concat(vo0.b(str)));
                int i4 = kl0.o;
                arrayListE = kl0Var.e();
                i = 1;
                if (i >= 4) {
                }
                break;
            case 1:
                int i5 = this.k0;
                v66 v66Var = (v66) obj3;
                byte b3 = this.j0;
                if (b3 != 0) {
                    if (b3 == 1 || b3 == 2) {
                        x32.R(obj);
                        return dj9Var;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (v66Var.k() == i5 || v66Var.k.a()) {
                    return dj9Var;
                }
                fj6 fj6Var = (fj6) obj2;
                if ((fj6Var == null || !((Boolean) fj6Var.c.getValue()).booleanValue()) && Math.abs(v66Var.k() - i5) == 1) {
                    this.j0 = (byte) 1;
                    if (v66Var.f(i5, rw.f0(0.0f, 0.0f, null, 7), this) != jm1Var) {
                        return dj9Var;
                    }
                } else {
                    this.j0 = (byte) 2;
                    if (v66.t(v66Var, i5, this) != jm1Var) {
                        return dj9Var;
                    }
                }
                return jm1Var;
            default:
                th6 th6Var = (th6) obj3;
                byte b4 = this.j0;
                if (b4 == 0) {
                    x32.R(obj);
                    wb4 wb4Var = (wb4) obj2;
                    if (!((Boolean) th6Var.m.getValue()).booleanValue()) {
                        int i6 = this.k0;
                        int i7 = i6 >= 0 ? i6 : 0;
                        this.j0 = (byte) 1;
                        ya4 ya4Var = wb4.y;
                        break;
                    } else {
                        this.j0 = (byte) 2;
                        ya4 ya4Var2 = wb4.y;
                        break;
                    }
                } else {
                    if (b4 != 1 && b4 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                th6Var.v(8000L, new vg6((byte) 6));
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl0(kl0 kl0Var, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = kl0Var;
        this.m0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl0(th6 th6Var, wb4 wb4Var, int i, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = th6Var;
        this.m0 = wb4Var;
        this.k0 = i;
    }
}
