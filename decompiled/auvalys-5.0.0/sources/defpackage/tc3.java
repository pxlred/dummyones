package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class tc3 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ aj0 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tc3(boolean z, aj0 aj0Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = z;
        this.l0 = aj0Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((tc3) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new tc3(this.k0, this.l0, ek1Var, (byte) 0);
            case 1:
                return new tc3(this.k0, this.l0, ek1Var, (byte) 1);
            default:
                return new tc3(this.k0, this.l0, ek1Var, (byte) 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r9 != null) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083 A[Catch: Exception -> 0x005c, CancellationException -> 0x00a1, TryCatch #5 {CancellationException -> 0x00a1, Exception -> 0x005c, blocks: (B:30:0x0058, B:41:0x0073, B:43:0x0083, B:45:0x008d, B:38:0x0068), top: B:73:0x0054 }] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int size;
        int i;
        byte b = this.i0;
        aj0 aj0Var = this.l0;
        boolean z = this.k0;
        jm1 jm1Var = jm1.X;
        List list = null;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                try {
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    fo0.B("home: ", e2.getClass().getSimpleName(), ": ", e2.getMessage(), "Auvalys");
                }
                if (z2) {
                    if (z2) {
                        x32.R(obj);
                        return ((pk6) obj).d;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (z) {
                    this.j0 = true;
                    obj = aj0Var.W0("SE", this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                    return ((pk6) obj).d;
                }
                return null;
            case 1:
                boolean z3 = this.j0;
                try {
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e4) {
                    fo0.B("home: ", e4.getClass().getSimpleName(), ": ", e4.getMessage(), "Auvalys");
                }
                if (z3) {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    ArrayList arrayList = ((d14) obj).b;
                    ArrayList arrayList2 = new ArrayList();
                    size = arrayList.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (obj2 instanceof nj6) {
                            arrayList2.add(obj2);
                        }
                    }
                    return arrayList2;
                }
                x32.R(obj);
                if (z) {
                    be4 be4Var = be4.PODCASTS;
                    this.j0 = true;
                    obj = aj0Var.O0(be4Var, this);
                    if (obj == jm1Var) {
                        return jm1Var;
                    }
                    ArrayList arrayList3 = ((d14) obj).b;
                    ArrayList arrayList22 = new ArrayList();
                    size = arrayList3.size();
                    i = 0;
                    while (i < size) {
                    }
                    return arrayList22;
                }
                return null;
            default:
                boolean z4 = this.j0;
                ge2 ge2Var = ge2.X;
                try {
                } catch (CancellationException e5) {
                    throw e5;
                } catch (Exception e6) {
                    fo0.B("home: ", e6.getClass().getSimpleName(), ": ", e6.getMessage(), "Auvalys");
                    break;
                }
                if (!z4) {
                    x32.R(obj);
                    if (z) {
                        bd3 bd3Var = bd3.a;
                        this.j0 = true;
                        obj = bd3Var.a(aj0Var, this);
                        if (obj == jm1Var) {
                            return jm1Var;
                        }
                    }
                    return ge2Var;
                }
                if (!z4) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return list;
                }
                x32.R(obj);
                list = (List) obj;
                break;
        }
    }
}
