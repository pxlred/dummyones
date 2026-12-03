package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pi6 extends vt8 implements v13 {
    public boolean i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ th6 k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ boolean m0;
    public final /* synthetic */ List n0;
    public final /* synthetic */ int o0;
    public final /* synthetic */ String p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi6(th6 th6Var, Context context, boolean z, List list, int i, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = th6Var;
        this.l0 = context;
        this.m0 = z;
        this.n0 = list;
        this.o0 = i;
        this.p0 = str;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((pi6) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        pi6 pi6Var = new pi6(this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, ek1Var);
        pi6Var.j0 = obj;
        return pi6Var;
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        int iB;
        im1 im1Var = (im1) this.j0;
        boolean z = this.i0;
        ek1 ek1Var = null;
        if (!z) {
            x32.R(obj);
            this.j0 = im1Var;
            this.i0 = true;
            th6 th6Var = this.k0;
            y95 y95VarB = th6Var.b();
            obj = y95VarB == null ? c0a.x(8000L, new jr(th6Var, ek1Var, (byte) 3), this) : y95VarB;
            jm1 jm1Var = jm1.X;
            if (obj == jm1Var) {
                return jm1Var;
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        y95 y95Var = (y95) obj;
        dj9 dj9Var = dj9.a;
        if (y95Var == null) {
            Handler handler = io5.a;
            io5.a(this.l0, R.string.library_msg_player_not_ready, new Object[0], false);
            return dj9Var;
        }
        boolean z2 = this.m0;
        y95Var.u(z2);
        List list = this.n0;
        if (z2) {
            ps3 ps3VarQ = r55.Q(list);
            x57 x57Var = y57.X;
            iB = v62.d0(ps3VarQ);
        } else {
            iB = v62.B(this.o0, 0, r55.R(list));
        }
        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(n72.b0((oc9) it.next()));
        }
        y95Var.T(arrayList, iB, 0L);
        String str = this.p0;
        if (str != null) {
            try {
                vc5 vc5Var = new vc5();
                vc5Var.a = str;
                y95Var.k0(new wc5(vc5Var));
            } catch (Throwable unused) {
            }
        }
        y95Var.c();
        y95Var.j();
        return dj9Var;
    }
}
