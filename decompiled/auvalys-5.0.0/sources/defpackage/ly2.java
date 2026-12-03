package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ly2 implements AutoCloseable {
    public final /* synthetic */ byte X;
    public final ky Y;
    public final Object Z;
    public final Object h0;
    public final Object i0;

    public ly2(uy2 uy2Var) {
        this.X = (byte) 0;
        ArrayList arrayList = uy2Var.g;
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(new tn8(((sy2) obj).c));
        }
        Set setX1 = i81.x1(arrayList2);
        this.Z = uy2Var;
        this.h0 = setX1;
        ArrayList arrayList3 = new ArrayList(j81.r0(arrayList, 10));
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            arrayList3.add(new h36(((sy2) obj2).d));
        }
        i81.x1(arrayList3);
        this.Y = rw.t(false);
        this.i0 = rw.t(false);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        switch (this.X) {
            case 0:
                d();
                break;
            default:
                ((u31) ((n85) this.i0).Y).close();
                ky kyVar = this.Y;
                kyVar.getClass();
                if (ky.b.getAndSet(kyVar, 1) != 1) {
                    ((qg8) this.h0).a();
                    break;
                }
                break;
        }
    }

    public boolean d() throws Exception {
        int i;
        int i2;
        if (!this.Y.a()) {
            return false;
        }
        ry2 ry2Var = ((uy2) this.Z).d;
        if (my.b.decrementAndGet((my) ry2Var.a) == 0) {
            ((ed1) ry2Var.b).X(new m36(new n36(2)));
        }
        int size = ((uy2) this.Z).g.size();
        for (int i3 = 0; i3 < size; i3++) {
            sy2 sy2Var = (sy2) ((uy2) this.Z).g.get(i3);
            if (((Set) this.h0).contains(new tn8(sy2Var.c))) {
                if (my.b.decrementAndGet((my) sy2Var.a) == 0) {
                    ((ed1) sy2Var.b).X(new m36(new n36(2)));
                    ed1 ed1Var = (ed1) sy2Var.b;
                    Object obj = null;
                    if (ed1Var.V() && !ed1Var.isCancelled()) {
                        Object obj2 = ((m36) ed1Var.I()).a;
                        if (m36.a(obj2)) {
                            obj = obj2;
                        }
                    }
                    q28 q28Var = (q28) obj;
                    if (q28Var != null) {
                        q28Var.close();
                    }
                }
                if (((ky) this.i0).b()) {
                    my myVar = sy2Var.f;
                    do {
                        i = myVar.a;
                        i2 = i != Integer.MIN_VALUE ? i - 1 : Integer.MIN_VALUE;
                    } while (!my.b.compareAndSet(myVar, i, i2));
                    if (i2 == Integer.MIN_VALUE) {
                        um2.s(sy2Var.g.a);
                    }
                }
            }
        }
        return true;
    }

    public final void finalize() throws Exception {
        switch (this.X) {
            case 0:
                if (d()) {
                    Log.e("CXCP", "Failed to close " + this + "! This indicates a memory leak and could cause the camera to stall, or images to be lost.");
                    break;
                }
                break;
            default:
                ((u31) ((n85) this.i0).Y).a();
                close();
                break;
        }
    }

    public String toString() {
        switch (this.X) {
            case 0:
                return ((uy2) this.Z).toString();
            default:
                return super.toString();
        }
    }

    public ly2(Surface surface, lv9 lv9Var, qg8 qg8Var) {
        n85 n85Var;
        this.X = (byte) 1;
        this.Z = surface;
        this.h0 = qg8Var;
        this.Y = rw.t(false);
        byte b = 24;
        if (Build.VERSION.SDK_INT >= 30) {
            n85Var = new n85(new t31(), b);
        } else {
            n85Var = new n85(new zh0((byte) 8), b);
        }
        ((u31) n85Var.Y).c();
        this.i0 = n85Var;
    }
}
