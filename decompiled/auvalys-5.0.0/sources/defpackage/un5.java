package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class un5 extends uf0 {
    public final long Z;
    public final ArrayList h0;
    public final ArrayList i0;

    public un5(int i, long j) {
        super(i);
        this.Z = j;
        this.h0 = new ArrayList();
        this.i0 = new ArrayList();
    }

    public final un5 d(int i) {
        ArrayList arrayList = this.i0;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            un5 un5Var = (un5) arrayList.get(i2);
            if (un5Var.Y == i) {
                return un5Var;
            }
        }
        return null;
    }

    public final vn5 e(int i) {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vn5 vn5Var = (vn5) arrayList.get(i2);
            if (vn5Var.Y == i) {
                return vn5Var;
            }
        }
        return null;
    }

    @Override // defpackage.uf0
    public final String toString() {
        return uf0.b(this.Y) + " leaves: " + Arrays.toString(this.h0.toArray()) + " containers: " + Arrays.toString(this.i0.toArray());
    }
}
