package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class vp7 implements rj3 {
    public final rj3 a;
    public final Object b = new Object();
    public boolean c;

    public vp7(rj3 rj3Var) {
        this.a = rj3Var;
    }

    public final void a() {
        synchronized (this.b) {
            try {
                if (this.c) {
                    rj3 rj3Var = this.a;
                    if (rj3Var != null) {
                        rj3Var.clear();
                    } else {
                        o32.D("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    o32.e0("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.b) {
        }
    }

    @Override // defpackage.rj3
    public final void clear() {
        a();
    }
}
