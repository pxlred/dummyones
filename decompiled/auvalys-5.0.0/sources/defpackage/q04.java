package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class q04 extends vt8 implements v13 {
    public long i0;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ bq l0;
    public final /* synthetic */ String m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ Context o0;
    public final /* synthetic */ boolean p0;
    public final /* synthetic */ zq5 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q04(bq bqVar, String str, String str2, Context context, boolean z, zq5 zq5Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = bqVar;
        this.m0 = str;
        this.n0 = str2;
        this.o0 = context;
        this.p0 = z;
        this.q0 = zq5Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((q04) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        q04 q04Var = new q04(this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, ek1Var);
        q04Var.k0 = obj;
        return q04Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d0, code lost:
    
        if (r11.g(r0, !r4, r23) == r3) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        long j;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) this.k0;
        jm1 jm1Var = jm1.X;
        byte b = this.j0;
        Object tg7Var = null;
        try {
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (b == 0) {
            x32.R(obj);
            vm6 vm6VarX = this.l0.a().x();
            long jCurrentTimeMillis = System.currentTimeMillis();
            wm6 wm6Var = (wm6) this.q0.getValue();
            if (wm6Var == null) {
                String str = this.m0;
                String string = this.n0;
                if (string == null) {
                    string = this.o0.getString(R.string.menus_unknown_podcast);
                    string.getClass();
                    wm6Var = new wm6(str, string, null, null, null, null, 0L, null, 252);
                } else {
                    if (rp8.e0(string)) {
                        string = null;
                    }
                    if (string == null) {
                    }
                    wm6Var = new wm6(str, string, null, null, null, null, 0L, null, 252);
                }
                Context context = this.o0;
                if (ug7.a(tg7Var) != null) {
                }
                return dj9Var;
            }
            wm6 wm6VarA = wm6.a(wm6Var, null, null, null, null, this.p0 ? null : new Long(jCurrentTimeMillis), jCurrentTimeMillis, null, 159);
            this.k0 = im1Var;
            this.i0 = jCurrentTimeMillis;
            this.j0 = (byte) 1;
            Object objV = sd0.V(this, new z66(vm6VarX, wm6VarA, (byte) 12), vm6VarX.a, false, true);
            if (objV != jm1Var) {
                objV = dj9Var;
            }
            if (objV != jm1Var) {
                j = jCurrentTimeMillis;
            }
            return jm1Var;
        }
        if (b != 1) {
            if (b != 2) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
            tg7Var = dj9Var;
            Context context2 = this.o0;
            if (ug7.a(tg7Var) != null) {
                Handler handler = io5.a;
                io5.a(context2, R.string.menus_msg_account_failed, new Object[0], false);
            }
            return dj9Var;
        }
        j = this.i0;
        x32.R(obj);
        String str2 = this.m0;
        boolean z = this.p0;
        v2a v2aVar = sd0.s;
        if (v2aVar == null || !v2aVar.d()) {
            v2aVar = null;
        }
        if (v2aVar == null) {
            v2aVar = null;
        }
        if (v2aVar != null) {
            this.k0 = null;
            this.i0 = j;
            this.j0 = (byte) 2;
        }
        Context context22 = this.o0;
        if (ug7.a(tg7Var) != null) {
        }
        return dj9Var;
    }
}
