package defpackage;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.util.SparseLongArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lk2 implements se7 {
    public final uy0 a;
    public final vc2 b;
    public final eq c;
    public final int d;
    public final zw e;
    public final LogSessionId f;

    public lk2(vc2 vc2Var, eq eqVar, int i, zw zwVar, LogSessionId logSessionId) {
        this.b = vc2Var;
        this.c = eqVar;
        this.d = i;
        this.e = zwVar;
        this.f = logSessionId;
        uy0 uy0Var = new uy0();
        uy0Var.Y = new SparseLongArray();
        this.a = uy0Var;
    }

    @Override // defpackage.se7
    public final ha0[] b(Handler handler, yk2 yk2Var, yk2 yk2Var2, yk2 yk2Var3, yk2 yk2Var4) {
        ArrayList arrayList = new ArrayList();
        vc2 vc2Var = this.b;
        boolean z = vc2Var.b;
        zw zwVar = this.e;
        uy0 uy0Var = this.a;
        eq eqVar = this.c;
        if (!z) {
            arrayList.add(new bk2(eqVar, uy0Var, zwVar, this.f));
        }
        if (!vc2Var.c) {
            arrayList.add(new dk2(eqVar, this.d, uy0Var, zwVar, this.f, vc2Var.e));
        }
        return (ha0[]) arrayList.toArray(new ha0[0]);
    }
}
