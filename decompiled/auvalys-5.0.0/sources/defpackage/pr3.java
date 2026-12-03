package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pr3 extends d71 implements Runnable, kz5, View.OnAttachStateChangeListener {
    public final f0a Z;
    public boolean h0;
    public boolean i0;
    public b0a j0;

    public pr3(f0a f0aVar) {
        super(!f0aVar.s ? 1 : 0);
        this.Z = f0aVar;
    }

    @Override // defpackage.kz5
    public final b0a c(View view, b0a b0aVar) {
        this.j0 = b0aVar;
        f0a f0aVar = this.Z;
        ko9 ko9Var = f0aVar.q;
        yz9 yz9Var = b0aVar.a;
        ko9Var.f(op8.s(yz9Var.i(8)));
        if (this.h0) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.i0) {
            f0aVar.r.f(op8.s(yz9Var.i(8)));
            f0a.b(f0aVar, b0aVar);
        }
        return f0aVar.s ? b0a.b : b0aVar;
    }

    @Override // defpackage.d71
    public final void e(hz9 hz9Var) {
        this.h0 = false;
        this.i0 = false;
        b0a b0aVar = this.j0;
        if (hz9Var.a.b() > 0 && b0aVar != null) {
            yz9 yz9Var = b0aVar.a;
            f0a f0aVar = this.Z;
            f0aVar.r.f(op8.s(yz9Var.i(8)));
            f0aVar.q.f(op8.s(yz9Var.i(8)));
            f0a.b(f0aVar, b0aVar);
        }
        this.j0 = null;
    }

    @Override // defpackage.d71
    public final void f(hz9 hz9Var) {
        this.h0 = true;
        this.i0 = true;
    }

    @Override // defpackage.d71
    public final b0a g(b0a b0aVar, List list) {
        f0a f0aVar = this.Z;
        f0a.b(f0aVar, b0aVar);
        return f0aVar.s ? b0a.b : b0aVar;
    }

    @Override // defpackage.d71
    public final ka4 h(hz9 hz9Var, ka4 ka4Var) {
        this.h0 = false;
        return ka4Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.h0) {
            this.h0 = false;
            this.i0 = false;
            b0a b0aVar = this.j0;
            if (b0aVar != null) {
                f0a f0aVar = this.Z;
                f0aVar.r.f(op8.s(b0aVar.a.i(8)));
                f0a.b(f0aVar, b0aVar);
                this.j0 = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
