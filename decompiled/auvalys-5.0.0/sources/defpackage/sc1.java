package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sc1 extends p2 {
    public final Object X;
    public int Y;
    public final /* synthetic */ tc1 Z;

    public sc1(tc1 tc1Var, int i) {
        this.Z = tc1Var;
        Object obj = tc1.n0;
        this.X = tc1Var.j()[i];
        this.Y = i;
    }

    public final void a() {
        int i = this.Y;
        Object obj = this.X;
        tc1 tc1Var = this.Z;
        if (i != -1 && i < tc1Var.size()) {
            if (n62.v(obj, tc1Var.j()[this.Y])) {
                return;
            }
        }
        Object obj2 = tc1.n0;
        this.Y = tc1Var.e(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.X;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        tc1 tc1Var = this.Z;
        Map mapC = tc1Var.c();
        if (mapC != null) {
            return mapC.get(this.X);
        }
        a();
        int i = this.Y;
        if (i == -1) {
            return null;
        }
        return tc1Var.k()[i];
    }

    @Override // defpackage.p2, java.util.Map.Entry
    public final Object setValue(Object obj) {
        tc1 tc1Var = this.Z;
        Map mapC = tc1Var.c();
        Object obj2 = this.X;
        if (mapC != null) {
            return mapC.put(obj2, obj);
        }
        a();
        int i = this.Y;
        if (i == -1) {
            tc1Var.put(obj2, obj);
            return null;
        }
        Object obj3 = tc1Var.k()[i];
        tc1Var.k()[this.Y] = obj;
        return obj3;
    }
}
