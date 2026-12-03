package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class md2 extends v62 {
    public final /* synthetic */ nd2 i;

    public md2(nd2 nd2Var) {
        super((byte) 1);
        this.i = nd2Var;
    }

    @Override // defpackage.v62
    public final void a0(Throwable th) {
        this.i.a.f(th);
    }

    @Override // defpackage.v62
    public final void b0(aj0 aj0Var) {
        nd2 nd2Var = this.i;
        nd2Var.c = aj0Var;
        aj0 aj0Var2 = nd2Var.c;
        qd2 qd2Var = nd2Var.a;
        nd2Var.b = new eq(aj0Var2, qd2Var.g, qd2Var.i, Build.VERSION.SDK_INT >= 34 ? vd2.a() : f72.E());
        qd2 qd2Var2 = nd2Var.a;
        ArrayList arrayList = new ArrayList();
        qd2Var2.a.writeLock().lock();
        try {
            qd2Var2.c = (byte) 1;
            arrayList.addAll(qd2Var2.b);
            qd2Var2.b.clear();
            qd2Var2.a.writeLock().unlock();
            qd2Var2.d.post(new od2(arrayList, qd2Var2.c, null));
        } catch (Throwable th) {
            qd2Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
