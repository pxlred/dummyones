package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ag3 extends uy8 {
    public final /* synthetic */ fg3 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ tf0 g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag3(String str, fg3 fg3Var, int i, tf0 tf0Var, int i2, boolean z) {
        super(str, true);
        this.e = fg3Var;
        this.f = i;
        this.g = tf0Var;
        this.h = i2;
    }

    @Override // defpackage.uy8
    public final long a() {
        try {
            js5 js5Var = this.e.o0;
            tf0 tf0Var = this.g;
            int i = this.h;
            js5Var.getClass();
            tf0Var.skip(i);
            this.e.B0.y(this.f, 9);
            synchronized (this.e) {
                this.e.D0.remove(Integer.valueOf(this.f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
