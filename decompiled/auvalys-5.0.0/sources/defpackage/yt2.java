package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yt2 extends zt2 {
    public final /* synthetic */ Iterable[] X;

    public yt2(Iterable[] iterableArr) {
        this.X = iterableArr;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        xt2 xt2Var = new xt2(this, this.X.length);
        j14 j14Var = new j14();
        j14Var.Y = i14.h0;
        j14Var.Z = xt2Var;
        return j14Var;
    }
}
