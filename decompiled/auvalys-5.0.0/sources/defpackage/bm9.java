package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bm9 implements cf7 {
    public final /* synthetic */ fm9 X;

    public bm9(fm9 fm9Var) {
        this.X = fm9Var;
    }

    @Override // defpackage.cf7
    public final void E(km0 km0Var, long j, ki kiVar) {
        Integer num;
        if (this.X.q.a == 0 || (num = (Integer) km0Var.f(vx8.b)) == null) {
            return;
        }
        fm9 fm9Var = this.X;
        int iIntValue = num.intValue();
        synchronized (fm9Var.c) {
            et etVar = fm9Var.f;
            while (!etVar.isEmpty() && ((cm9) etVar.first()).a <= iIntValue) {
                ((cm9) etVar.first()).b.X(dj9.a);
                if (etVar.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                etVar.remove(0);
                this.X.q.a();
            }
        }
    }

    @Override // defpackage.cf7
    public final void p(km0 km0Var, long j, nf7 nf7Var) {
        Integer num;
        if (this.X.q.a == 0 || (num = (Integer) km0Var.f(vx8.b)) == null) {
            return;
        }
        fm9 fm9Var = this.X;
        int iIntValue = num.intValue();
        synchronized (fm9Var.c) {
            et etVar = fm9Var.f;
            Throwable th = new Throwable("Failed in framework level".concat(" with CaptureFailure.reason = " + nf7Var.H()));
            while (!etVar.isEmpty() && ((cm9) etVar.first()).a <= iIntValue) {
                ((cm9) etVar.first()).b.q0(th);
                if (etVar.isEmpty()) {
                    throw new NoSuchElementException("List is empty.");
                }
                etVar.remove(0);
                this.X.q.a();
            }
        }
    }
}
