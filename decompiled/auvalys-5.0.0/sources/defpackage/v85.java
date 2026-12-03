package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class v85 {
    public final Object a;
    public boolean b;
    public boolean c;
    public boolean d;

    public v85(Object obj) {
        this.a = obj;
    }

    public void a() {
        boolean z = this.b;
        Object obj = this.a;
        if (z) {
            df5.t("detach() called when detach() had already been called for: ", obj);
            return;
        }
        if (this.c) {
            df5.t("detach() called when sendResult() had already been called for: ", obj);
        } else if (this.d) {
            df5.t("detach() called when sendError() had already been called for: ", obj);
        } else {
            this.b = true;
        }
    }

    public final boolean b() {
        return this.b || this.c || this.d;
    }

    public void c() {
        throw new UnsupportedOperationException("It is not supported to send an error for " + this.a);
    }

    public abstract void d(Object obj);

    public final void e() {
        if (this.c || this.d) {
            df5.r("sendError() called when either sendResult() or sendError() had already been called for: ", this.a);
        } else {
            this.d = true;
            c();
        }
    }

    public final void f(Object obj) {
        if (this.c || this.d) {
            df5.r("sendResult() called when either sendResult() or sendError() had already been called for: ", this.a);
        } else {
            this.c = true;
            d(obj);
        }
    }
}
