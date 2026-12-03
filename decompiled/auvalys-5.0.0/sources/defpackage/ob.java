package defpackage;

import android.app.AlarmManager;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ob extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public /* synthetic */ Object j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ qp5 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ob(Context context, qp5 qp5Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = context;
        this.l0 = qp5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
            case 0:
                ((ob) o(ek1Var, im1Var)).q(dj9Var);
                break;
            default:
                ((ob) o(ek1Var, im1Var)).q(dj9Var);
                break;
        }
        return dj9Var;
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        qp5 qp5Var = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                ob obVar = new ob(context, qp5Var, ek1Var, (byte) 0);
                obVar.j0 = obj;
                return obVar;
            default:
                ob obVar2 = new ob(context, qp5Var, ek1Var, (byte) 1);
                obVar2.j0 = obj;
                return obVar2;
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        qp5 qp5Var = this.l0;
        Context context = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                String str = qp5Var.a;
                try {
                    context.getClass();
                    str.getClass();
                    try {
                        AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
                        if (alarmManager != null) {
                            alarmManager.cancel(t.m(context, str));
                        }
                    } catch (Throwable unused) {
                    }
                    jb jbVar = jb.a;
                    str.getClass();
                    jbVar.b(context, new w5(str, (byte) 19));
                    break;
                } catch (Throwable unused2) {
                    break;
                }
            default:
                x32.R(obj);
                try {
                    jb jbVar2 = jb.a;
                    context.getClass();
                    jbVar2.b(context, new t0(qp5Var, (byte) 3));
                    t.u(context, qp5Var);
                    break;
                } catch (Throwable unused3) {
                    break;
                }
        }
        return dj9Var;
        return dj9Var;
    }
}
