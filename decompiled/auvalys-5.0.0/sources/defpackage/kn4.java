package defpackage;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kn4 extends vt8 implements v13 {
    public int i0;
    public int j0;
    public boolean k0;

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((kn4) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new kn4(2, ek1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008f -> B:25:0x0092). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        int i;
        int i2;
        jm1 jm1Var = jm1.X;
        boolean z = this.k0;
        if (!z) {
            x32.R(obj);
            i = 0;
            i2 = 5;
            if (i < i2) {
            }
        } else {
            if (!z) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.j0;
            i2 = this.i0;
            x32.R(obj);
            i++;
            if (i < i2) {
                ln4 ln4Var = ln4.a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                HashMap map = ln4.w;
                synchronized (map) {
                    map.put(new Long(jElapsedRealtime), new Long(jElapsedRealtime));
                    if (map.size() > 20) {
                        Set setKeySet = map.keySet();
                        setKeySet.getClass();
                        Iterator it = i81.m1(i81.j1(setKeySet), map.size() - 20).iterator();
                        while (it.hasNext()) {
                            ln4.w.remove((Long) it.next());
                        }
                    }
                }
                ln4 ln4Var2 = ln4.a;
                gd7 gd7Var = fq4.a;
                ln4.g(fq4.b(2, new y5(jElapsedRealtime, (byte) 12), "ping", null));
                this.i0 = i2;
                this.j0 = i;
                this.k0 = true;
                if (s38.z0(150L, this) == jm1Var) {
                    return jm1Var;
                }
                i++;
                if (i < i2) {
                    return dj9.a;
                }
            }
        }
    }
}
