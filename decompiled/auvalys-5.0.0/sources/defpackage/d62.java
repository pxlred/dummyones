package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d62 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ Context l0;
    public final /* synthetic */ bq m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d62(Context context, bq bqVar, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.l0 = context;
        this.m0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((d62) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        bq bqVar = this.m0;
        Context context = this.l0;
        switch (b) {
            case 0:
                d62 d62Var = new d62(context, bqVar, ek1Var, (byte) 0);
                d62Var.k0 = obj;
                return d62Var;
            default:
                d62 d62Var2 = new d62(context, bqVar, ek1Var, (byte) 1);
                d62Var2.k0 = obj;
                return d62Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
    
        if (r3.h(r0, r2, r17) == r8) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015a, code lost:
    
        if (r0.r(r2, r3, r17) == r8) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b7  */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        Object objV;
        String str;
        Object tg7Var2;
        Throwable thA;
        byte b = this.i0;
        boolean z = true;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                jm1 jm1Var = jm1.X;
                byte b2 = this.j0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b2 == 0) {
                    x32.R(obj);
                    l52 l52VarP = this.m0.a().p();
                    this.k0 = null;
                    this.j0 = (byte) 1;
                    objV = sd0.V(this, new o22((byte) 13), l52VarP.a, true, false);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (b2 != 1) {
                        if (b2 == 2) {
                            x32.R(obj);
                            return dj9Var;
                        }
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    objV = obj;
                }
                for (m62 m62Var : (List) objV) {
                    if (tt3.o0(m62Var.b, "DONE") && (str = m62Var.i) != null) {
                        l62.c.put(m62Var.a, new o52(str, m62Var.d));
                    }
                }
                tg7Var = dj9Var;
                Throwable thA2 = ug7.a(tg7Var);
                if (thA2 != null) {
                    Log.w("AuvalysDownloads", "reading downloads failed", thA2);
                }
                l62 l62Var = l62.a;
                l62.d = true;
                l62 l62Var2 = l62.a;
                Context context = this.l0;
                context.getClass();
                bq bqVar = this.m0;
                this.k0 = null;
                this.j0 = (byte) 2;
                break;
            default:
                im1 im1Var = (im1) this.k0;
                jm1 jm1Var2 = jm1.X;
                byte b3 = this.j0;
                try {
                } catch (Throwable th2) {
                    tg7Var2 = new tg7(th2);
                }
                if (b3 == 0) {
                    x32.R(obj);
                    this.k0 = im1Var;
                    this.j0 = (byte) 1;
                    if (s38.z0(8000L, this) != jm1Var2) {
                    }
                    return jm1Var2;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    tg7Var2 = dj9Var;
                    thA = ug7.a(tg7Var2);
                    if (thA != null) {
                        Log.w("AuvalysLocal", "automatic scan failed", thA);
                    }
                    return dj9Var;
                }
                x32.R(obj);
                Context context2 = this.l0;
                bq bqVar2 = this.m0;
                context2.getClass();
                if (st3.m(context2, Build.VERSION.SDK_INT >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                    long jLongValue = ((Number) bqVar2.e.T0(gw4.a)).longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z2 = jLongValue == 0 || jCurrentTimeMillis - jLongValue >= 600000 || jCurrentTimeMillis < jLongValue;
                    Object systemService = context2.getSystemService("power");
                    PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                    if (powerManager == null || !powerManager.isPowerSaveMode()) {
                        z = false;
                    }
                    if (z2 && !z) {
                        sw4 sw4Var = sw4.a;
                        this.k0 = null;
                        this.j0 = (byte) 2;
                        break;
                    }
                    tg7Var2 = dj9Var;
                    thA = ug7.a(tg7Var2);
                    if (thA != null) {
                    }
                }
                return dj9Var;
        }
    }
}
