package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class go3 implements tr5 {
    public final ao5 X;
    public final LinkedHashSet Y = new LinkedHashSet();

    public go3(ao5 ao5Var) {
        this.X = ao5Var;
    }

    @Override // defpackage.tr5
    public final void G(ji5 ji5Var) {
        if (o32.Q(ji5Var)) {
            this.Y.add(ji5Var);
        }
    }

    @Override // defpackage.tr5
    public final void R(int i, ByteBuffer byteBuffer, vf0 vf0Var) {
        this.X.R(i, byteBuffer, vf0Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Iterator it = this.Y.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            ao5 ao5Var = this.X;
            if (!zHasNext) {
                ao5Var.close();
                return;
            }
            ao5Var.G((ji5) it.next());
        }
    }

    @Override // defpackage.tr5
    public final int r0(jx2 jx2Var) {
        ao5 ao5Var = this.X;
        int iR0 = ao5Var.r0(jx2Var);
        if (tj5.j(jx2Var.o)) {
            ao5Var.G(new bo5(jx2Var.A));
        }
        return iR0;
    }
}
