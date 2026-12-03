package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class oi6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public boolean j0;
    public final /* synthetic */ th6 k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ List m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oi6(th6 th6Var, Context context, List list, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = th6Var;
        this.l0 = context;
        this.m0 = list;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((oi6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                return new oi6(this.k0, this.l0, this.m0, ek1Var, (byte) 0);
            default:
                return new oi6(this.k0, this.l0, this.m0, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        Object objX;
        Object objX2;
        byte b = this.i0;
        byte b2 = 3;
        th6 th6Var = this.k0;
        jm1 jm1Var = jm1.X;
        List list = this.m0;
        dj9 dj9Var = dj9.a;
        Context context = this.l0;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                boolean z = this.j0;
                if (!z) {
                    x32.R(obj);
                    this.j0 = true;
                    y95 y95VarB = th6Var.b();
                    objX = y95VarB == null ? c0a.x(8000L, new jr(th6Var, ek1Var, b2), this) : y95VarB;
                    if (objX == jm1Var) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objX = obj;
                }
                y95 y95Var = (y95) objX;
                if (y95Var == null) {
                    Handler handler = io5.a;
                    io5.a(context, R.string.library_msg_player_not_ready, new Object[0], false);
                } else {
                    if (y95Var.O0() == 0) {
                        ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(n72.b0((oc9) it.next()));
                        }
                        y95Var.Z0(arrayList);
                        y95Var.c();
                        y95Var.j();
                    } else {
                        ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(n72.b0((oc9) it2.next()));
                        }
                        y95Var.u0(arrayList2);
                    }
                    Handler handler2 = io5.a;
                    String string = list.size() == 1 ? context.getString(R.string.library_msg_queued) : context.getString(R.string.library_msg_queued_n, new Integer(list.size()));
                    string.getClass();
                    io5.b(context, string, false);
                }
                break;
            default:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    y95 y95VarB2 = th6Var.b();
                    objX2 = y95VarB2 == null ? c0a.x(8000L, new jr(th6Var, ek1Var, b2), this) : y95VarB2;
                    if (objX2 == jm1Var) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    x32.R(obj);
                    objX2 = obj;
                }
                y95 y95Var2 = (y95) objX2;
                if (y95Var2 == null) {
                    Handler handler3 = io5.a;
                    io5.a(context, R.string.library_msg_player_not_ready, new Object[0], false);
                } else {
                    if (y95Var2.O0() == 0) {
                        ArrayList arrayList3 = new ArrayList(j81.r0(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList3.add(n72.b0((oc9) it3.next()));
                        }
                        y95Var2.Z0(arrayList3);
                        y95Var2.c();
                        y95Var2.j();
                    } else {
                        int iM0 = y95Var2.m0() + 1;
                        ArrayList arrayList4 = new ArrayList(j81.r0(list, 10));
                        Iterator it4 = list.iterator();
                        while (it4.hasNext()) {
                            arrayList4.add(n72.b0((oc9) it4.next()));
                        }
                        y95Var2.Z(iM0, arrayList4);
                    }
                    Handler handler4 = io5.a;
                    String string2 = list.size() == 1 ? context.getString(R.string.library_msg_play_next) : context.getString(R.string.library_msg_play_next_n, new Integer(list.size()));
                    string2.getClass();
                    io5.b(context, string2, false);
                }
                break;
        }
        return null;
    }
}
