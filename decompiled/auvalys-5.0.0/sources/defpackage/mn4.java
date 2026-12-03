package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class mn4 {
    public final rx5 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ bq5 d;

    public mn4(bq5 bq5Var, rx5 rx5Var) {
        this.d = bq5Var;
        this.a = rx5Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        bq5 bq5Var = this.d;
        int i2 = bq5Var.c;
        bq5Var.c = i + i2;
        if (!bq5Var.d) {
            bq5Var.d = true;
            while (true) {
                try {
                    int i3 = bq5Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        bq5Var.e();
                    } else if (z3) {
                        bq5Var.f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    bq5Var.d = false;
                    throw th;
                }
            }
            bq5Var.d = false;
        }
        if (this.b) {
            bq5Var.b(this);
        }
    }
}
