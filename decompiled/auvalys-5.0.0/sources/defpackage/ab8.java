package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ab8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public Iterator j0;
    public boolean k0;
    public /* synthetic */ Object l0;
    public final /* synthetic */ Context m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ab8(Context context, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.m0 = context;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((ab8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        switch (this.i0) {
            case 0:
                ab8 ab8Var = new ab8(this.m0, ek1Var, (byte) 0);
                ab8Var.l0 = obj;
                return ab8Var;
            default:
                ab8 ab8Var2 = new ab8(this.m0, ek1Var, (byte) 1);
                ab8Var2.l0 = obj;
                return ab8Var2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0053 -> B:20:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0059 -> B:22:0x005e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00b6 -> B:43:0x00ba). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00bc -> B:45:0x00c1). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Iterator it;
        Object tg7Var;
        Iterator it2;
        Object tg7Var2;
        byte b = this.i0;
        Context context = this.m0;
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                im1 im1Var = (im1) this.l0;
                boolean z = this.k0;
                if (!z) {
                    x32.R(obj);
                    Iterator it3 = fb8.g.iterator();
                    it3.getClass();
                    it = it3;
                    if (it.hasNext()) {
                    }
                } else if (!z) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    it = this.j0;
                    try {
                        x32.R(obj);
                    } catch (Throwable th) {
                        tg7Var = new tg7(th);
                    }
                    tg7Var = dj9Var;
                    Throwable thA = ug7.a(tg7Var);
                    if (thA != null) {
                        Log.w("AuvalysSocial", "wipe listener failed: ".concat(thA.getClass().getSimpleName()));
                    }
                    if (it.hasNext()) {
                        v13 v13Var = (v13) it.next();
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        this.l0 = im1Var;
                        this.j0 = it;
                        this.k0 = true;
                        if (v13Var.l(applicationContext, this) == jm1Var) {
                            break;
                        }
                        tg7Var = dj9Var;
                        Throwable thA2 = ug7.a(tg7Var);
                        if (thA2 != null) {
                        }
                        if (it.hasNext()) {
                            break;
                        }
                    }
                }
            default:
                im1 im1Var2 = (im1) this.l0;
                boolean z2 = this.k0;
                if (!z2) {
                    x32.R(obj);
                    Iterator it4 = fb8.g.iterator();
                    it4.getClass();
                    it2 = it4;
                    if (it2.hasNext()) {
                    }
                } else if (!z2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    it2 = this.j0;
                    try {
                        x32.R(obj);
                    } catch (Throwable th2) {
                        tg7Var2 = new tg7(th2);
                    }
                    tg7Var2 = dj9Var;
                    Throwable thA3 = ug7.a(tg7Var2);
                    if (thA3 != null) {
                        Log.w("AuvalysSocial", "wipe listener failed: ".concat(thA3.getClass().getSimpleName()));
                    }
                    if (it2.hasNext()) {
                        v13 v13Var2 = (v13) it2.next();
                        Context applicationContext2 = context.getApplicationContext();
                        applicationContext2.getClass();
                        this.l0 = im1Var2;
                        this.j0 = it2;
                        this.k0 = true;
                        if (v13Var2.l(applicationContext2, this) == jm1Var) {
                            break;
                        }
                        tg7Var2 = dj9Var;
                        Throwable thA32 = ug7.a(tg7Var2);
                        if (thA32 != null) {
                        }
                        if (it2.hasNext()) {
                            break;
                        }
                    }
                }
        }
        return dj9Var;
    }
}
