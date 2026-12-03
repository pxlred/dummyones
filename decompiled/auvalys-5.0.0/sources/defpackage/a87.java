package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class a87 extends uy8 {
    public final /* synthetic */ byte e = 0;
    public final /* synthetic */ b87 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a87(b87 b87Var) {
        super(u06.s(new StringBuilder(), b87Var.l, " writer"), true);
        this.f = b87Var;
    }

    @Override // defpackage.uy8
    public final long a() {
        byte b = this.e;
        b87 b87Var = this.f;
        switch (b) {
            case 0:
                try {
                    if (b87Var.g()) {
                    }
                } catch (IOException e) {
                    b87Var.c(e, null);
                    return -1L;
                }
                break;
            default:
                e77 e77Var = b87Var.g;
                e77Var.getClass();
                e77Var.c();
                break;
        }
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a87(String str, b87 b87Var) {
        super(str, true);
        this.f = b87Var;
    }
}
