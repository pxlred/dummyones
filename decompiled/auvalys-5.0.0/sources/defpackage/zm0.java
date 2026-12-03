package defpackage;

import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zm0 extends ym0 {
    public final /* synthetic */ byte a;
    public final Object b;

    public zm0(List list) {
        this.a = (byte) 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ym0 ym0Var = (ym0) it.next();
            if (!(ym0Var instanceof an0)) {
                ((ArrayList) this.b).add(ym0Var);
            }
        }
    }

    @Override // defpackage.ym0
    public void a(int i) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ym0) obj).a(i);
                }
                break;
        }
    }

    @Override // defpackage.ym0
    public final void b(int i, en0 en0Var) {
        String str;
        lp0 lp0VarB;
        Float fA;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ym0) obj).b(i, en0Var);
                }
                return;
            case 1:
                ni5 ni5Var = (ni5) this.b;
                synchronized (ni5Var.X) {
                    try {
                        if (ni5Var.i0) {
                            return;
                        }
                        ni5Var.m0.put(en0Var.g(), new fn0(en0Var));
                        ni5Var.j();
                        return;
                    } finally {
                    }
                }
            case 2:
                qv9 qv9Var = (qv9) ((WeakReference) this.b).get();
                if (qv9Var != null) {
                    Iterator it = qv9Var.X.iterator();
                    while (it.hasNext()) {
                        ly7 ly7Var = ((jl9) it.next()).s;
                        Iterator it2 = ly7Var.g.d.iterator();
                        while (it2.hasNext()) {
                            ((ym0) it2.next()).b(i, new rv9(en0Var, ly7Var.g.e, -1L));
                        }
                    }
                    return;
                }
                return;
            default:
                g6a g6aVar = (g6a) this.b;
                AtomicReference atomicReference = g6aVar.n0;
                if (Build.VERSION.SDK_INT < 29 || (str = (String) g6aVar.o0.b(en0Var)) == null || str.equals(atomicReference.get())) {
                    return;
                }
                zn0 zn0Var = g6aVar.Y;
                if (zn0Var != null) {
                    vo0.a(str);
                    lp0VarB = zn0Var.b(str);
                } else {
                    lp0VarB = null;
                }
                final float fFloatValue = (lp0VarB == null || (fA = g6aVar.Z.a(lp0VarB)) == null) ? 1.0f : fA.floatValue();
                atomicReference.set(str);
                AtomicReference atomicReference2 = g6aVar.k0;
                if (((h6a) atomicReference2.get()).b() == fFloatValue) {
                    return;
                }
                atomicReference2.updateAndGet(new UnaryOperator() { // from class: f6a
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        h6a h6aVar = (h6a) obj2;
                        h6a h6aVar2 = h6aVar instanceof h6a ? h6aVar : null;
                        float f = fFloatValue;
                        return h6aVar2 != null ? h6a.a(h6aVar2, f) : new h6a(h6aVar.e(), h6aVar.d(), h6aVar.c(), f, 0);
                    }
                });
                kl8.x(new xx8((Object) g6aVar, (byte) 11));
                return;
        }
    }

    @Override // defpackage.ym0
    public void c(int i, zh0 zh0Var) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ym0) obj).c(i, zh0Var);
                }
                break;
        }
    }

    @Override // defpackage.ym0
    public void d(int i, int i2) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((ym0) obj).d(i, i2);
                }
                break;
        }
    }

    @Override // defpackage.ym0
    public void e(int i) {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((ym0) obj).e(i);
                }
                break;
        }
    }

    public zm0(qv9 qv9Var) {
        this.a = (byte) 2;
        this.b = new WeakReference(qv9Var);
    }

    public /* synthetic */ zm0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
