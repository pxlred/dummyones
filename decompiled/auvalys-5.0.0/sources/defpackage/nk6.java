package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nk6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public byte k0;
    public final /* synthetic */ boolean l0;
    public Object m0;
    public Object n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk6(bq bqVar, List list, hk6 hk6Var, boolean z, String str, boolean z2, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.n0 = list;
        this.o0 = hk6Var;
        this.j0 = z;
        this.p0 = str;
        this.l0 = z2;
        this.q0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((nk6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.q0;
        Object obj3 = this.p0;
        switch (b) {
            case 0:
                return new nk6((bq) this.m0, (List) this.n0, (hk6) this.o0, this.j0, (String) obj3, this.l0, (Context) obj2, ek1Var);
            default:
                nk6 nk6Var = new nk6((fn6) obj3, this.l0, (nj6) obj2, ek1Var);
                nk6Var.o0 = obj;
                return nk6Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
    
        if (r1.g(r4, r6, r22) == r3) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d0, code lost:
    
        if (r0 == r1) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        jm1 jm1Var;
        Object objX0;
        Object objX02;
        q83 q83Var;
        as asVar;
        v2a v2aVar;
        nj6 nj6Var;
        boolean z;
        um6 um6VarF;
        Object objV;
        switch (this.i0) {
            case 0:
                Context context = (Context) this.q0;
                jm1 jm1Var2 = jm1.X;
                byte b = this.k0;
                try {
                } catch (Exception e) {
                    Log.w("AuvalysExport", "export failed", e);
                    Handler handler = io5.a;
                    io5.a(context, R.string.backup_export_failed, new Object[0], false);
                }
                if (b == 0) {
                    x32.R(obj);
                    kk6 kk6Var = kk6.a;
                    bq bqVar = (bq) this.m0;
                    List list = (List) this.n0;
                    hk6 hk6Var = (hk6) this.o0;
                    boolean z2 = this.j0;
                    this.k0 = (byte) 1;
                    objB = kk6Var.b(bqVar, list, hk6Var, z2, this);
                    if (objB == jm1Var2) {
                        jm1Var = jm1Var2;
                    }
                    return jm1Var;
                }
                if (b != 1) {
                    if (b == 2) {
                        x32.R(obj);
                        objX02 = obj;
                        File file = (File) objX02;
                        px1 px1Var = w32.a;
                        q83Var = q55.a;
                        jm1Var = jm1Var2;
                        asVar = new as(context, file, (hk6) this.o0, null, (byte) 24);
                        this.k0 = (byte) 3;
                        if (rr5.x0(q83Var, asVar, this) == jm1Var) {
                            return jm1Var;
                        }
                        return dj9.a;
                    }
                    if (b == 3) {
                        x32.R(obj);
                        return dj9.a;
                    }
                    if (b != 4) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objX0 = obj;
                    ik6 ik6Var = (ik6) objX0;
                    boolean z3 = ik6Var.b;
                    String str = ik6Var.a;
                    if (z3) {
                        Handler handler2 = io5.a;
                        io5.a(context, R.string.backup_export_saved_app, new Object[]{str}, true);
                    } else {
                        Handler handler3 = io5.a;
                        io5.a(context, R.string.backup_export_saved, new Object[]{str}, true);
                    }
                    return dj9.a;
                }
                x32.R(obj);
                objB = obj;
                String str2 = (String) objB;
                kk6 kk6Var2 = kk6.a;
                String str3 = (String) this.p0;
                str3.getClass();
                String strA0 = rp8.A0(100, rp8.D0(rp8.E0(rp8.D0(kk6.b.f(str3, "_")).toString(), '.')).toString());
                if (strA0.length() == 0) {
                    strA0 = "Auvalys";
                }
                String str4 = strA0;
                if (!this.l0) {
                    jm1Var = jm1Var2;
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var = mw1.Z;
                    mk6 mk6Var = new mk6((Context) this.q0, str4, (hk6) this.o0, str2, null, (byte) 1);
                    this.k0 = (byte) 4;
                    objX0 = rr5.x0(mw1Var, mk6Var, this);
                    break;
                } else {
                    px1 px1Var3 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    mk6 mk6Var2 = new mk6((Context) this.q0, str4, (hk6) this.o0, str2, null, (byte) 0);
                    this.k0 = (byte) 2;
                    objX02 = rr5.x0(mw1Var2, mk6Var2, this);
                    if (objX02 == jm1Var2) {
                        jm1Var = jm1Var2;
                        return jm1Var;
                    }
                    File file2 = (File) objX02;
                    px1 px1Var4 = w32.a;
                    q83Var = q55.a;
                    jm1Var = jm1Var2;
                    asVar = new as(context, file2, (hk6) this.o0, null, (byte) 24);
                    this.k0 = (byte) 3;
                    if (rr5.x0(q83Var, asVar, this) == jm1Var) {
                    }
                    return dj9.a;
                }
            default:
                dj9 dj9Var = dj9.a;
                jm1 jm1Var3 = jm1.X;
                byte b2 = this.k0;
                if (b2 == 0) {
                    x32.R(obj);
                    fn6 fn6Var = (fn6) this.p0;
                    nj6Var = (nj6) this.q0;
                    z = this.l0;
                    um6VarF = fn6Var.b.a().F();
                    String str5 = fn6Var.c;
                    this.o0 = null;
                    this.m0 = nj6Var;
                    this.n0 = um6VarF;
                    this.j0 = z;
                    this.k0 = (byte) 1;
                    objV = sd0.V(this, new sj6(str5, (byte) 6), um6VarF.a, true, false);
                    if (objV == jm1Var3) {
                    }
                    return jm1Var3;
                }
                if (b2 == 1) {
                    boolean z4 = this.j0;
                    um6 um6Var = (um6) this.n0;
                    nj6Var = (nj6) this.m0;
                    x32.R(obj);
                    um6VarF = um6Var;
                    z = z4;
                    objV = obj;
                } else {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    v2aVar = sd0.s;
                    if (v2aVar != null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar != null) {
                        return null;
                    }
                    String str6 = ((fn6) this.p0).c;
                    boolean z5 = this.l0;
                    this.o0 = null;
                    this.m0 = null;
                    this.n0 = null;
                    this.k0 = (byte) 3;
                    break;
                }
                wm6 wm6VarA = wm6.a(xk1.j(nj6Var, (wm6) objV), null, null, null, null, z ? new Long(System.currentTimeMillis()) : null, 0L, null, 223);
                this.o0 = null;
                this.m0 = null;
                this.n0 = null;
                this.k0 = (byte) 2;
                Object objV2 = sd0.V(this, new z66(um6VarF, wm6VarA, (byte) 11), um6VarF.a, false, true);
                if (objV2 != jm1Var3) {
                    objV2 = dj9Var;
                }
                if (objV2 != jm1Var3) {
                    v2aVar = sd0.s;
                    if (v2aVar != null) {
                    }
                    v2aVar = null;
                    if (v2aVar != null) {
                    }
                }
                return jm1Var3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk6(fn6 fn6Var, boolean z, nj6 nj6Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = fn6Var;
        this.l0 = z;
        this.q0 = nj6Var;
    }
}
