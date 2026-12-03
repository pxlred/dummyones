package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class dx8 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public dx8(Handler handler) {
        this.a = handler;
    }

    public static cx8 e() {
        cx8 cx8Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                cx8Var = arrayList.isEmpty() ? new cx8() : (cx8) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return cx8Var;
    }

    public final cx8 a(int i) {
        cx8 cx8VarE = e();
        cx8VarE.a = this.a.obtainMessage(i);
        return cx8VarE;
    }

    public final cx8 b(int i, int i2, int i3) {
        cx8 cx8VarE = e();
        cx8VarE.a = this.a.obtainMessage(i, i2, i3);
        return cx8VarE;
    }

    public final cx8 c(int i, Object obj) {
        cx8 cx8VarE = e();
        cx8VarE.a = this.a.obtainMessage(i, obj);
        return cx8VarE;
    }

    public final cx8 d(Object obj, int i, int i2, int i3) {
        cx8 cx8VarE = e();
        cx8VarE.a = this.a.obtainMessage(i, i2, i3, obj);
        return cx8VarE;
    }

    public final void f(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void g(int i) {
        w02.A(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }

    public final void i(int i, int i2) {
        this.a.sendEmptyMessageDelayed(i, i2);
    }
}
