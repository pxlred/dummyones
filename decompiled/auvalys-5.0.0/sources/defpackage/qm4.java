package defpackage;

import ai.onnxruntime.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qm4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public Object l0;
    public Object m0;
    public final /* synthetic */ Object n0;
    public final /* synthetic */ Object o0;
    public final /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm4(fw0 fw0Var, yp4 yp4Var, String str, qf1 qf1Var, Context context, boolean z, Integer num, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = fw0Var;
        this.m0 = yp4Var;
        this.n0 = str;
        this.o0 = qf1Var;
        this.p0 = context;
        this.k0 = z;
        this.q0 = num;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((qm4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.n0;
        Object obj3 = this.q0;
        Object obj4 = this.p0;
        Object obj5 = this.o0;
        switch (b) {
            case 0:
                return new qm4((fw0) this.l0, (yp4) this.m0, (String) obj2, (qf1) obj5, (Context) obj4, this.k0, (Integer) obj3, ek1Var);
            case 1:
                return new qm4((Activity) obj2, (View) obj5, this.k0, (ej6) obj4, (s47) obj3, ek1Var);
            default:
                qm4 qm4Var = new qm4((tr7) this.m0, (xg7) obj5, (fh7) obj4, (bj1) obj3, this.k0, (String) obj2, ek1Var);
                qm4Var.l0 = obj;
                return qm4Var;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0160  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object objC;
        int iP;
        Window window;
        Window window2;
        vc7 vc7Var;
        js2 js2VarF;
        Object tg7Var;
        fh7 fh7Var;
        Object objP1;
        byte b = this.i0;
        boolean z = this.k0;
        Object obj2 = this.q0;
        Object obj3 = this.n0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = this.p0;
        Object obj5 = this.o0;
        switch (b) {
            case 0:
                qf1 qf1Var = (qf1) obj5;
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    fw0 fw0Var = (fw0) this.l0;
                    this.j0 = true;
                    fw0Var.getClass();
                    objC = sl4.a.c(fw0Var.a, ((yp4) this.m0).a, (String) obj3, this);
                    if (objC == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objC = obj;
                }
                vr4 vr4Var = (vr4) objC;
                if (tt3.o0(vr4Var, tr4.a)) {
                    qf1Var.a(true);
                } else {
                    if (!(vr4Var instanceof ur4)) {
                        k91.d();
                        return null;
                    }
                    e86 e86Var = jb9.a;
                    Context context = (Context) obj4;
                    ur4 ur4Var = (ur4) vr4Var;
                    String str = ur4Var.a;
                    Long l = ur4Var.b;
                    Integer num = (Integer) obj2;
                    str.getClass();
                    switch (str.hashCode()) {
                        case -1866263621:
                            if (!str.equals("edit_late")) {
                                iP = a52.p(str, l, z);
                                break;
                            } else if (num != null && num.intValue() != 60) {
                                iP = R.string.live_chat_edit_closed;
                                break;
                            } else {
                                iP = R.string.live_chat_edit_late;
                                break;
                            }
                        case -1183699191:
                            if (str.equals("invite")) {
                                iP = R.string.live_chat_edit_invite;
                                break;
                            }
                            break;
                        case 1615526678:
                            if (str.equals("not_found")) {
                                iP = R.string.live_chat_edit_gone;
                                break;
                            }
                            break;
                        case 1633073716:
                            if (str.equals("not_yours")) {
                                iP = R.string.live_chat_edit_not_yours;
                                break;
                            }
                            break;
                    }
                    wl1.x(context, iP, null);
                }
                qf1Var.d.setValue(Boolean.FALSE);
                return dj9Var;
            case 1:
                View view = (View) obj5;
                ej6 ej6Var = (ej6) obj4;
                boolean z3 = this.j0;
                if (!z3) {
                    x32.R(obj);
                    Activity activity = (Activity) obj3;
                    if (activity != null && (window = activity.getWindow()) != null) {
                        vc7 vc7Var2 = new vc7();
                        try {
                            js2VarF = l80.F(m52.O(new gq((s47) obj2, ej6Var)));
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            m47 m47Var = new m47(window, (View) obj5, vc7Var2, this.k0, ej6Var);
                            ej6Var = ej6Var;
                            this.l0 = window;
                            this.m0 = vc7Var2;
                            this.j0 = true;
                            if (js2VarF.a(m47Var, this) == jm1Var) {
                                return jm1Var;
                            }
                            window2 = window;
                            vc7Var = vc7Var2;
                            if (vc7Var.X) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ej6Var = ej6Var;
                            window2 = window;
                            vc7Var = vc7Var2;
                            if (vc7Var.X) {
                            }
                            throw th;
                        }
                    }
                } else {
                    if (!z3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vc7Var = (vc7) this.m0;
                    window2 = (Window) this.l0;
                    try {
                        x32.R(obj);
                        if (vc7Var.X) {
                            o47.v(window2, view, z, ej6Var);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (vc7Var.X) {
                            o47.v(window2, view, z, ej6Var);
                        }
                        throw th;
                    }
                }
                return dj9Var;
            default:
                fh7 fh7Var2 = (fh7) obj4;
                xg7 xg7Var = (xg7) obj5;
                tr7 tr7Var = (tr7) this.m0;
                boolean z4 = this.j0;
                try {
                    if (!z4) {
                        x32.R(obj);
                        String str2 = (String) obj3;
                        aj0 aj0Var = tr7Var.c;
                        boolean z5 = !((Boolean) tr7Var.d.T0(i2a.b)).booleanValue();
                        this.l0 = null;
                        this.j0 = true;
                        objP1 = aj0Var.p1(str2, z5, this);
                        if (objP1 == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (!z4) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        x32.R(obj);
                        objP1 = obj;
                    }
                    tg7Var = (m38) objP1;
                } catch (Throwable th4) {
                    tg7Var = new tg7(th4);
                }
                m38 m38Var = (m38) (tg7Var instanceof tg7 ? null : tg7Var);
                if (tr7Var.c() == xg7Var) {
                    if (m38Var == null) {
                        fh7Var = fh7.a(fh7Var2, false, 1);
                    } else {
                        List list = fh7Var2.a;
                        pr7 pr7Var = tr7.p;
                        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(pr7.c((sp5) it.next()));
                        }
                        HashSet hashSetQ1 = i81.q1(arrayList);
                        List list2 = fh7Var2.a;
                        ArrayList arrayListB = tr7.b(m38Var.b, xg7Var, (bj1) obj2, z);
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayListB.size();
                        int i = 0;
                        while (i < size) {
                            Object obj6 = arrayListB.get(i);
                            i++;
                            pr7 pr7Var2 = tr7.p;
                            if (!hashSetQ1.contains(pr7.c((sp5) obj6))) {
                                arrayList2.add(obj6);
                            }
                        }
                        fh7Var = new fh7(m38Var.d, i81.b1(list2, arrayList2), false);
                    }
                    tr7Var.i.setValue(fh7Var);
                }
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm4(tr7 tr7Var, xg7 xg7Var, fh7 fh7Var, bj1 bj1Var, boolean z, String str, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = tr7Var;
        this.o0 = xg7Var;
        this.p0 = fh7Var;
        this.q0 = bj1Var;
        this.k0 = z;
        this.n0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm4(Activity activity, View view, boolean z, ej6 ej6Var, s47 s47Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.n0 = activity;
        this.o0 = view;
        this.k0 = z;
        this.p0 = ej6Var;
        this.q0 = s47Var;
    }
}
