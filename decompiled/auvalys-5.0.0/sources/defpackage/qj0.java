package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class qj0 {
    public Object a;
    public tj0 b;
    public zf7 c;
    public boolean d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Object obj) {
        boolean z = true;
        this.d = true;
        tj0 tj0Var = this.b;
        if (tj0Var != null) {
            sj0 sj0Var = tj0Var.Y;
            sj0Var.getClass();
            if (obj == null) {
                obj = f3.k0;
            }
            if (f3.j0.z(sj0Var, null, obj)) {
                f3.c(sj0Var);
            } else {
                z = false;
            }
        }
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void b() {
        this.d = true;
        tj0 tj0Var = this.b;
        if (tj0Var == null || !tj0Var.Y.cancel(true)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final boolean c(Throwable th) {
        this.d = true;
        tj0 tj0Var = this.b;
        boolean z = tj0Var != null && tj0Var.Y.i(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        zf7 zf7Var;
        tj0 tj0Var = this.b;
        if (tj0Var != null && !tj0Var.Y.isDone()) {
            tj0Var.b(new e1("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, (byte) 2));
        }
        if (this.d || (zf7Var = this.c) == null) {
            return;
        }
        zf7Var.j(null);
    }
}
