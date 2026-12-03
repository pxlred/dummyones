package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h04 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h04(boolean z, um umVar, boolean z2, um umVar2, um umVar3, um umVar4, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 4;
        this.j0 = z;
        this.m0 = umVar;
        this.k0 = z2;
        this.n0 = umVar2;
        this.o0 = umVar3;
        this.p0 = umVar4;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                return ((h04) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 1:
                return ((h04) o((ek1) obj2, (fw6) obj)).q(dj9Var);
            case 2:
                return ((h04) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 3:
                return ((h04) o((ek1) obj2, (im1) obj)).q(dj9Var);
            case 4:
                ((h04) o((ek1) obj2, (im1) obj)).q(dj9Var);
                return dj9Var;
            default:
                return ((h04) o((ek1) obj2, (im1) obj)).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.p0;
        switch (b) {
            case 0:
                return new h04((bq) this.l0, (String) this.m0, (String) this.n0, (String) this.o0, (yt) obj2, this.k0, ek1Var, (byte) 0);
            case 1:
                bq bqVar = (bq) this.l0;
                String str = (String) this.m0;
                h04 h04Var = new h04(this.k0, (List) obj2, bqVar, str, ek1Var);
                h04Var.o0 = obj;
                return h04Var;
            case 2:
                return new h04((fw0) this.l0, (String) this.m0, (String) this.n0, (qf1) this.o0, (Context) obj2, this.k0, ek1Var, (byte) 2);
            case 3:
                h04 h04Var2 = new h04((Context) this.n0, (wp7) this.o0, this.k0, (String) this.m0, (h13) obj2, ek1Var);
                h04Var2.l0 = obj;
                return h04Var2;
            case 4:
                h04 h04Var3 = new h04(this.j0, (um) this.m0, this.k0, (um) this.n0, (um) this.o0, (um) obj2, ek1Var);
                h04Var3.l0 = obj;
                return h04Var3;
            default:
                h04 h04Var4 = new h04((ArrayList) obj2, this.k0, ek1Var);
                h04Var4.o0 = obj;
                return h04Var4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Type inference failed for: r15v18, types: [kj4] */
    /* JADX WARN: Type inference failed for: r15v47, types: [v2a] */
    /* JADX WARN: Type inference failed for: r15v8, types: [tg7] */
    /* JADX WARN: Type inference failed for: r7v11, types: [v2a] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object, v2a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x006c -> B:27:0x0070). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0072 -> B:29:0x0077). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        ek1 tg7Var;
        Object tg7Var2;
        ?? r7;
        Iterator it;
        Object tg7Var3;
        boolean z;
        boolean z2;
        byte b = 6;
        switch (this.i0) {
            case 0:
                jm1 jm1Var = jm1.X;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    zg5 zg5Var = zg5.a;
                    bq bqVar = (bq) this.l0;
                    String str = (String) this.m0;
                    String str2 = (String) this.n0;
                    String str3 = (String) this.o0;
                    boolean z4 = ((yt) this.p0).e;
                    boolean z5 = !this.k0;
                    this.j0 = true;
                    if (zg5Var.d(bqVar, str, str2, str3, z4, z5, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            case 1:
                fw6 fw6Var = (fw6) this.o0;
                jm1 jm1Var2 = jm1.X;
                boolean z6 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (!z6) {
                    x32.R(obj);
                    if (!this.k0 && ((List) this.p0).isEmpty()) {
                        bq bqVar2 = (bq) this.l0;
                        String str4 = (String) this.m0;
                        px1 px1Var = w32.a;
                        mw1 mw1Var = mw1.Z;
                        w52 w52Var = new w52(bqVar2, str4, ek1Var, (byte) 2);
                        this.o0 = null;
                        this.n0 = fw6Var;
                        this.j0 = true;
                        obj = rr5.x0(mw1Var, w52Var, this);
                        if (obj == jm1Var2) {
                            return jm1Var2;
                        }
                    }
                    return dj9.a;
                }
                if (!z6) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fw6Var = (fw6) this.n0;
                x32.R(obj);
                tg7Var = (kj4) obj;
                fw6Var.setValue(tg7Var instanceof tg7 ? null : tg7Var);
                return dj9.a;
            case 2:
                qf1 qf1Var = (qf1) this.o0;
                jm1 jm1Var3 = jm1.X;
                boolean z7 = this.j0;
                if (!z7) {
                    x32.R(obj);
                    fw0 fw0Var = (fw0) this.l0;
                    String str5 = (String) this.m0;
                    String str6 = (String) this.n0;
                    this.j0 = true;
                    fw0Var.getClass();
                    obj = sl4.a.h(fw0Var.a, str5, str6, this);
                    if (obj == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    if (!z7) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                vr4 vr4Var = (vr4) obj;
                if (tt3.o0(vr4Var, tr4.a)) {
                    qf1Var.getClass();
                    qf1Var.a.setValue(new h69(0L, 6, ""));
                    qf1Var.b.setValue(null);
                } else {
                    if (!(vr4Var instanceof ur4)) {
                        k91.d();
                        return null;
                    }
                    e86 e86Var = jb9.a;
                    ur4 ur4Var = (ur4) vr4Var;
                    String string = ((Context) this.p0).getString(a52.p(ur4Var.a, ur4Var.b, this.k0));
                    string.getClass();
                    jb9.b(string, null);
                }
                qf1Var.d.setValue(Boolean.FALSE);
                return dj9.a;
            case 3:
                Context context = (Context) this.n0;
                dj9 dj9Var = dj9.a;
                jm1 jm1Var4 = jm1.X;
                boolean z8 = this.j0;
                try {
                    if (!z8) {
                        x32.R(obj);
                        h13 h13Var = (h13) this.p0;
                        px1 px1Var2 = w32.a;
                        mw1 mw1Var2 = mw1.Z;
                        qg5 qg5Var = new qg5(h13Var, null, (byte) 1);
                        this.l0 = null;
                        this.j0 = true;
                        obj = rr5.x0(mw1Var2, qg5Var, this);
                        if (obj == jm1Var4) {
                            return jm1Var4;
                        }
                    } else {
                        if (!z8) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                    }
                    tg7Var2 = (List) obj;
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (ug7.a(tg7Var2) != null) {
                    tg7Var2 = ge2.X;
                }
                List list = (List) tg7Var2;
                if (list.isEmpty()) {
                    Handler handler = io5.a;
                    io5.a(context, R.string.menus_msg_no_songs, new Object[0], false);
                } else {
                    ck1 ck1Var = qh5.a;
                    th6 th6Var = ((wp7) this.o0).b;
                    boolean z9 = this.k0;
                    String str7 = (String) this.m0;
                    context.getClass();
                    ck1Var.getClass();
                    th6Var.getClass();
                    if (!list.isEmpty()) {
                        rr5.Y(ck1Var, null, null, new pi6(th6Var, context, z9, list, 0, str7, null), 3);
                    }
                }
                return dj9Var;
            case 4:
                im1 im1Var = (im1) this.l0;
                x32.R(obj);
                um umVar = (um) this.m0;
                boolean z10 = this.j0;
                boolean z11 = this.k0;
                ek1 ek1Var = null;
                rr5.Y(im1Var, null, null, new mt5(umVar, z10, z11, ek1Var, (byte) 1), 3);
                rr5.Y(im1Var, null, null, new ir((byte) 5, (um) this.n0, ek1Var, z10), 3);
                rr5.Y(im1Var, null, null, new ir(b, (um) this.o0, ek1Var, z10), 3);
                if (z10) {
                    rr5.Y(im1Var, null, null, new r37((um) this.p0, z11, null), 3);
                }
                return dj9.a;
            default:
                dj9 dj9Var2 = dj9.a;
                im1 im1Var2 = (im1) this.o0;
                jm1 jm1Var5 = jm1.X;
                boolean z12 = this.j0;
                if (!z12) {
                    x32.R(obj);
                    ?? r15 = sd0.s;
                    if (r15 != 0 && r15.d()) {
                        ek1Var = r15;
                    }
                    if (ek1Var != null) {
                        r7 = ek1Var;
                        it = ((ArrayList) this.p0).iterator();
                        if (it.hasNext()) {
                        }
                    }
                    return dj9Var2;
                }
                if (!z12) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str8 = (String) this.m0;
                it = (Iterator) this.n0;
                r7 = (v2a) this.l0;
                try {
                    x32.R(obj);
                    z2 = r7;
                } catch (Throwable th3) {
                    tg7Var3 = new tg7(th3);
                    z = r7;
                }
                tg7Var3 = dj9Var2;
                z = z2;
                Throwable thA = ug7.a(tg7Var3);
                r7 = z;
                if (thA != null) {
                    wl1.A("like ", str8, " on YouTube failed", "AuvalysLibrary", thA);
                    r7 = z;
                }
                if (it.hasNext()) {
                    str8 = (String) it.next();
                    boolean z13 = this.k0;
                    this.o0 = im1Var2;
                    this.l0 = r7;
                    this.n0 = it;
                    this.m0 = str8;
                    this.j0 = true;
                    Object objF = r7.f(str8, z13, this);
                    z2 = r7;
                    if (objF == jm1Var5) {
                        return jm1Var5;
                    }
                    tg7Var3 = dj9Var2;
                    z = z2;
                    Throwable thA2 = ug7.a(tg7Var3);
                    r7 = z;
                    if (thA2 != null) {
                    }
                    if (it.hasNext()) {
                    }
                }
                return dj9Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h04(Object obj, String str, String str2, Object obj2, Object obj3, boolean z, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = obj;
        this.m0 = str;
        this.n0 = str2;
        this.o0 = obj2;
        this.p0 = obj3;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h04(ArrayList arrayList, boolean z, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 5;
        this.p0 = arrayList;
        this.k0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h04(Context context, wp7 wp7Var, boolean z, String str, h13 h13Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 3;
        this.n0 = context;
        this.o0 = wp7Var;
        this.k0 = z;
        this.m0 = str;
        this.p0 = h13Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h04(boolean z, List list, bq bqVar, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.i0 = (byte) 1;
        this.k0 = z;
        this.p0 = list;
        this.l0 = bqVar;
        this.m0 = str;
    }
}
