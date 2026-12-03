package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qv extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public Object l0;
    public /* synthetic */ Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(bq bqVar, String str, List list, boolean z, Context context, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = bqVar;
        this.n0 = str;
        this.o0 = list;
        this.k0 = z;
        this.l0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((qv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((qv) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 2:
                return ((qv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((qv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                return ((qv) o((ek1) obj2, (im1) obj)).q(dj9Var);
            default:
                return ((qv) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.o0;
        Object obj3 = this.n0;
        switch (b) {
            case 0:
                return new qv((Context) this.l0, (b66) this.m0, this.k0, (uv) obj3, (kj4) obj2, ek1Var);
            case 1:
                qv qvVar = new qv((bq) obj3, (String) obj2, this.k0, ek1Var);
                qvVar.m0 = obj;
                return qvVar;
            case 2:
                return new qv((lu1) this.l0, (yc8) this.m0, (fq2) obj3, this.k0, (fe8) obj2, ek1Var);
            case 3:
                return new qv((rc8) this.l0, this.k0, (th6) this.m0, (fc5) obj3, (k35) obj2, ek1Var);
            case 4:
                return new qv((bq) this.m0, (String) obj3, (List) obj2, this.k0, (Context) this.l0, ek1Var);
            default:
                return new qv((Context) this.l0, (s09) this.m0, (String) obj3, (o29) obj2, this.k0, ek1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objX0;
        Object objX02;
        Object objA;
        Object objD;
        qv qvVar = this;
        byte b = qvVar.i0;
        int i = 0;
        boolean z = qvVar.k0;
        dj9 dj9Var = dj9.a;
        Object obj2 = qvVar.o0;
        Object obj3 = qvVar.n0;
        jm1 jm1Var = jm1.X;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                Context context = (Context) qvVar.l0;
                boolean z2 = qvVar.j0;
                try {
                    if (!z2) {
                        x32.R(obj);
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        k0 k0Var = new k0((uv) obj3, (kj4) obj2, objArr == true ? 1 : 0, (byte) 14);
                        qvVar.j0 = true;
                        objX0 = rr5.x0(mw1Var, k0Var, qvVar);
                        if (objX0 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objX0 = obj;
                    }
                    x17 x17Var = (x17) objX0;
                    if (x17Var.a.isEmpty()) {
                        x32.P(context, R.string.pages_nothing_to_play, new Object[0]);
                        return dj9Var;
                    }
                    b66 b66Var = (b66) qvVar.m0;
                    ArrayList arrayList = x17Var.a;
                    if (!z) {
                        i = x17Var.b;
                    }
                    b66Var.a(arrayList, i, z);
                    return dj9Var;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    x32.Q(context, x32.K(context, e2));
                    return dj9Var;
                }
            case 1:
                fw6 fw6Var = (fw6) qvVar.m0;
                boolean z3 = qvVar.j0;
                if (!z3) {
                    x32.R(obj);
                    px1 px1Var2 = w32.a;
                    mw1 mw1Var2 = mw1.Z;
                    ld ldVar = new ld((bq) obj3, (Serializable) obj2, qvVar.k0, (ek1) null, (byte) 4);
                    qvVar.m0 = null;
                    qvVar.l0 = fw6Var;
                    qvVar.j0 = true;
                    objX02 = rr5.x0(mw1Var2, ldVar, qvVar);
                    if (objX02 == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fw6Var = (fw6) qvVar.l0;
                    x32.R(obj);
                    objX02 = obj;
                }
                fw6Var.setValue(objX02);
                return dj9Var;
            case 2:
                boolean z4 = qvVar.j0;
                if (z4) {
                    if (z4) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                lu1 lu1Var = (lu1) qvVar.l0;
                yc8 yc8Var = (yc8) qvVar.m0;
                fq2 fq2Var = (fq2) obj3;
                fe8 fe8Var = z ? null : (fe8) obj2;
                qvVar.j0 = true;
                Object objX = lu1Var.x(yc8Var, fq2Var, fe8Var, qvVar);
                return objX == jm1Var ? jm1Var : objX;
            case 3:
                th6 th6Var = (th6) qvVar.m0;
                boolean z5 = qvVar.j0;
                if (!z5) {
                    x32.R(obj);
                    if (((rc8) qvVar.l0) == null || !z) {
                        return dj9Var;
                    }
                    e86 e86Var = hb6.a;
                    if (!hb6.a().h) {
                        return dj9Var;
                    }
                    qvVar.j0 = true;
                    if (s38.z0(400L, qvVar) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z5) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                fc5 fc5Var = (fc5) i81.M0(th6Var.l.h() + 1, th6Var.d());
                if (fc5Var == null || tt3.o0(fc5Var.a, ((fc5) obj3).a)) {
                    return dj9Var;
                }
                k35 k35Var = (k35) obj2;
                k35Var.getClass();
                rr5.Y(k35Var.a.b, null, null, new d7(k35Var, fc5Var, objArr2 == true ? 1 : 0, (byte) 12), 3);
                return dj9Var;
            case 4:
                boolean z6 = qvVar.j0;
                if (!z6) {
                    x32.R(obj);
                    qvVar.j0 = true;
                    objA = il6.a.a((bq) qvVar.m0, (String) obj3, (List) obj2, qvVar.k0, qvVar);
                    if (objA == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z6) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objA = obj;
                }
                if (((Number) objA).intValue() != 0) {
                    return dj9Var;
                }
                Handler handler = io5.a;
                io5.a((Context) qvVar.l0, R.string.playlists_nothing_added, new Object[0], false);
                return dj9Var;
            default:
                boolean z7 = qvVar.j0;
                if (!z7) {
                    x32.R(obj);
                    Context context2 = (Context) qvVar.l0;
                    s09 s09Var = (s09) qvVar.m0;
                    String str = (String) obj3;
                    o29 o29Var = (o29) obj2;
                    Integer num = o29Var != null ? o29Var.b : null;
                    if (!z) {
                        num = null;
                    }
                    qz8 qz8Var = o29Var != null ? o29Var.c : null;
                    if (!z || o29Var == null || !o29Var.d) {
                        qz8Var = null;
                    }
                    qvVar.j0 = true;
                    objD = c09.a.d(context2, s09Var, str, num, qz8Var, qvVar);
                    qvVar = qvVar;
                    if (objD == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objD = obj;
                }
                if (((Boolean) objD).booleanValue()) {
                    return dj9Var;
                }
                e86 e86Var2 = jb9.a;
                wl1.x((Context) qvVar.l0, R.string.temu_card_failed, null);
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(bq bqVar, String str, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = bqVar;
        this.o0 = str;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(lu1 lu1Var, yc8 yc8Var, fq2 fq2Var, boolean z, fe8 fe8Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = lu1Var;
        this.m0 = yc8Var;
        this.n0 = fq2Var;
        this.k0 = z;
        this.o0 = fe8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(rc8 rc8Var, boolean z, th6 th6Var, fc5 fc5Var, k35 k35Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = rc8Var;
        this.k0 = z;
        this.m0 = th6Var;
        this.n0 = fc5Var;
        this.o0 = k35Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(Context context, b66 b66Var, boolean z, uv uvVar, kj4 kj4Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = context;
        this.m0 = b66Var;
        this.k0 = z;
        this.n0 = uvVar;
        this.o0 = kj4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(Context context, s09 s09Var, String str, o29 o29Var, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = context;
        this.m0 = s09Var;
        this.n0 = str;
        this.o0 = o29Var;
        this.k0 = z;
    }
}
