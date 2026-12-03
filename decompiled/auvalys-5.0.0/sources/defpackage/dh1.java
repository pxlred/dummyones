package defpackage;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh1 implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public /* synthetic */ dh1(aj0 aj0Var, eh1 eh1Var, AtomicBoolean atomicBoolean, fh1 fh1Var, AtomicBoolean atomicBoolean2) {
        this.X = (byte) 0;
        this.Y = aj0Var;
        this.Z = eh1Var;
        this.h0 = atomicBoolean;
        this.j0 = fh1Var;
        this.i0 = atomicBoolean2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object tg7Var;
        byte b = this.X;
        z22 z22Var = z22.X;
        Object obj = this.i0;
        Object obj2 = this.j0;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.h0;
        switch (b) {
            case 0:
                ((eh1) obj3).run().a(new qm0(obj4, obj5, obj2, obj, (byte) 2), z22Var);
                break;
            case 1:
                yw8 yw8Var = (yw8) obj3;
                yw8 yw8Var2 = (yw8) obj5;
                View view = (View) obj2;
                Window window = ((td1) obj).getWindow();
                window.getClass();
                h13 h13Var = yw8Var.d;
                Resources resources = view.getResources();
                resources.getClass();
                boolean zBooleanValue = ((Boolean) h13Var.b(resources)).booleanValue();
                h13 h13Var2 = yw8Var2.d;
                Resources resources2 = view.getResources();
                resources2.getClass();
                ((nc2) obj4).b(yw8Var, yw8Var2, window, view, zBooleanValue, ((Boolean) h13Var2.b(resources2)).booleanValue());
                break;
            case 2:
                ((AtomicReference) obj3).set(((oc5) obj4).p0.r((md5) obj5, (hc5) obj));
                ((ug1) obj2).e();
                break;
            case 3:
                oc5 oc5Var = (oc5) obj4;
                md5 md5Var = (md5) obj5;
                p85 p85Var = (p85) obj;
                Bundle bundle = (Bundle) obj2;
                ey7 ey7Var = new ey7((String) obj3, Bundle.EMPTY);
                if (!oc5Var.o0.L0(md5Var, ey7Var)) {
                    p85Var.e();
                    break;
                } else {
                    tl3 tl3VarP = oc5Var.p0.p(md5Var, ey7Var, bundle);
                    tl3VarP.a(new vp2((Object) tl3VarP, (Object) p85Var, (byte) 12), z22Var);
                    break;
                }
            case 4:
                oc5 oc5Var2 = (oc5) obj4;
                md5 md5Var2 = (md5) obj3;
                v85 v85Var = (v85) obj5;
                Bundle bundle2 = (Bundle) obj;
                String str = (String) obj2;
                tc5 tc5Var = oc5Var2.p0;
                hc5 hc5VarH = null;
                if (!oc5Var2.o0.K0(md5Var2, 50003)) {
                    v85Var.f(null);
                    break;
                } else {
                    byte b2 = 1;
                    if (bundle2 != null) {
                        bundle2.setClassLoader(tc5Var.f.getClassLoader());
                        try {
                            int i = bundle2.getInt("android.media.browse.extra.PAGE");
                            int i2 = bundle2.getInt("android.media.browse.extra.PAGE_SIZE");
                            hc5VarH = lc4.h(tc5Var.f, bundle2);
                            if (i >= 0 && i2 > 0) {
                                lz7 lz7VarY = ao9.Y(tc5Var.q(md5Var2, str, i2, hc5VarH), new kc5(oc5Var2, b2));
                                lz7VarY.a(new mc5(lz7VarY, v85Var, b2), z22Var);
                                break;
                            }
                        } catch (BadParcelableException unused) {
                        }
                    }
                    lz7 lz7VarY2 = ao9.Y(tc5Var.q(md5Var2, str, Integer.MAX_VALUE, hc5VarH), new kc5(oc5Var2, b2));
                    lz7VarY2.a(new mc5(lz7VarY2, v85Var, b2), z22Var);
                    break;
                }
            default:
                Handler handler = (Handler) obj4;
                String str2 = (String) obj3;
                zq5 zq5Var = (zq5) obj2;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (!((AtomicBoolean) obj5).get()) {
                    try {
                        tg7Var = (Boolean) ((h13) zq5Var.getValue()).b(str2);
                        tg7Var.getClass();
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    Object obj6 = Boolean.FALSE;
                    if (tg7Var instanceof tg7) {
                        tg7Var = obj6;
                    }
                    if (!((Boolean) tg7Var).booleanValue()) {
                        handler.postDelayed(new zm2((Object) atomicBoolean, (byte) 16), 1500L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ dh1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
        this.h0 = obj3;
        this.i0 = obj4;
        this.j0 = obj5;
    }

    public /* synthetic */ dh1(AtomicBoolean atomicBoolean, k42 k42Var, Handler handler, String str, zq5 zq5Var, AtomicBoolean atomicBoolean2) {
        this.X = (byte) 5;
        this.h0 = atomicBoolean;
        this.Y = handler;
        this.Z = str;
        this.j0 = zq5Var;
        this.i0 = atomicBoolean2;
    }
}
