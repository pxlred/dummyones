package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rl9 {
    public final nl9 a;
    public final rm9 b;
    public final ul9 c;
    public final a07 d;
    public final a07 e;
    public final a07 f;
    public final int g;
    public final ky h;
    public final sw8 i;
    public final sw8 j;

    public rl9(nl9 nl9Var, rm9 rm9Var, ul9 ul9Var, a07 a07Var, a07 a07Var2, a07 a07Var3) {
        nl9Var.getClass();
        rm9Var.getClass();
        ul9Var.getClass();
        a07Var.getClass();
        a07Var2.getClass();
        a07Var3.getClass();
        this.a = nl9Var;
        this.b = rm9Var;
        this.c = ul9Var;
        this.d = a07Var;
        this.e = a07Var2;
        this.f = a07Var3;
        my myVar = sl9.a;
        myVar.getClass();
        this.g = my.b.incrementAndGet(myVar);
        final byte b = 0;
        this.h = rw.t(false);
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Configured " + this);
        }
        this.i = new sw8(new f13(this) { // from class: pl9
            public final /* synthetic */ rl9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                rl9 rl9Var = this.Y;
                switch (b2) {
                    case 0:
                        return (qm9) rl9Var.d.get();
                    case 1:
                        return (ny7) rl9Var.e.get();
                    default:
                        return (au0) rl9Var.f.get();
                }
            }
        });
        final byte b2 = 1;
        this.j = new sw8(new f13(this) { // from class: pl9
            public final /* synthetic */ rl9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                rl9 rl9Var = this.Y;
                switch (b22) {
                    case 0:
                        return (qm9) rl9Var.d.get();
                    case 1:
                        return (ny7) rl9Var.e.get();
                    default:
                        return (au0) rl9Var.f.get();
                }
            }
        });
        final byte b3 = 2;
        new sw8(new f13(this) { // from class: pl9
            public final /* synthetic */ rl9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b3;
                rl9 rl9Var = this.Y;
                switch (b22) {
                    case 0:
                        return (qm9) rl9Var.d.get();
                    case 1:
                        return (ny7) rl9Var.e.get();
                    default:
                        return (au0) rl9Var.f.get();
                }
            }
        });
    }

    public final String toString() {
        return u06.k(this.g, "UseCaseCamera-");
    }
}
