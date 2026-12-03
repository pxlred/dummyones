package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.util.Log;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h62 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public byte j0;
    public final /* synthetic */ bq k0;
    public final /* synthetic */ String l0;
    public final /* synthetic */ Context m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h62(bq bqVar, String str, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = bqVar;
        this.l0 = str;
        this.m0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((h62) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Context context = this.m0;
        String str = this.l0;
        bq bqVar = this.k0;
        switch (b) {
            case 0:
                return new h62(context, bqVar, str, ek1Var);
            default:
                return new h62(bqVar, str, context, ek1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
    
        if (r13.e(r2, r7, r3, r12) == r5) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c5, code lost:
    
        if (r4.o(r7, r3, r13, r12) != r5) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14, types: [mw1] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        b50 b50Var;
        mw1 mw1Var;
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Context context = this.m0;
        String str = this.l0;
        Object obj2 = jm1.X;
        bq bqVar = this.k0;
        ek1 ek1Var = null;
        byte b2 = 2;
        switch (b) {
            case 0:
                ck1 ck1Var = bqVar.b;
                byte b3 = this.j0;
                try {
                    try {
                    } catch (CancellationException e) {
                        throw e;
                    } catch (Exception e2) {
                        Log.w("AuvalysDownloads", "download of " + str + " failed", e2);
                        l62 l62Var = l62.a;
                        String message = e2.getMessage();
                        this.j0 = (byte) 2;
                        break;
                    }
                    if (b3 == 0) {
                        x32.R(obj);
                        l62 l62Var2 = l62.a;
                        this.j0 = (byte) 1;
                        break;
                    } else {
                        if (b3 != 1) {
                            if (b3 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            x32.R(obj);
                            l62.e.remove(str);
                            l62.f.remove(str);
                            px1 px1Var = w32.a;
                            mw1 mw1Var2 = mw1.Z;
                            b50Var = new b50(context, bqVar, ek1Var, b2);
                            mw1Var = mw1Var2;
                            rr5.Y(ck1Var, mw1Var, null, b50Var, 2);
                            return dj9Var;
                        }
                        x32.R(obj);
                    }
                    l62.e.remove(str);
                    l62.f.remove(str);
                    px1 px1Var2 = w32.a;
                    this = mw1.Z;
                    b50Var = new b50(context, bqVar, ek1Var, b2);
                    mw1Var = this;
                    rr5.Y(ck1Var, mw1Var, null, b50Var, 2);
                    return dj9Var;
                } catch (Throwable th) {
                    l62.e.remove(str);
                    l62.f.remove(str);
                    px1 px1Var3 = w32.a;
                    rr5.Y(ck1Var, mw1.Z, null, new b50(context, bqVar, ek1Var, b2), 2);
                    throw th;
                }
            default:
                byte b4 = this.j0;
                try {
                    if (b4 == 0) {
                        x32.R(obj);
                        oa8 oa8Var = oa8.a;
                        this.j0 = (byte) 1;
                        if (oa8Var.g(bqVar, str, this) == obj2) {
                        }
                        return obj2;
                    }
                    if (b4 != 1) {
                        if (b4 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    n29 n29Var = n29.a;
                    this.j0 = (byte) 2;
                    if (n29Var.l(bqVar, this) != obj2) {
                        return dj9Var;
                    }
                    return obj2;
                } catch (va8 e3) {
                    e86 e86Var = jb9.a;
                    oa8 oa8Var2 = oa8.a;
                    gb8 gb8Var = e3.X;
                    gb8Var.getClass();
                    wl1.x(context, gb8Var == gb8.Z ? R.string.social_err_name : ua8.b(gb8Var), null);
                    return dj9Var;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h62(Context context, bq bqVar, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = context;
        this.k0 = bqVar;
        this.l0 = str;
    }
}
