package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zf3 extends uy8 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ fg3 f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zf3(String str, fg3 fg3Var, int i, int i2, byte b) {
        super(str, true);
        this.e = b;
        this.f = fg3Var;
        this.g = i;
        this.h = i2;
    }

    @Override // defpackage.uy8
    public final long a() throws IOException {
        int i;
        int i2;
        switch (this.e) {
            case 0:
                fg3 fg3Var = this.f;
                try {
                    fg3Var.B0.w(this.g, this.h, true);
                } catch (IOException e) {
                    fg3Var.d(2, 2, e);
                }
                return -1L;
            case 1:
                js5 js5Var = this.f.o0;
                int i3 = this.h;
                js5Var.getClass();
                if (i3 == 0) {
                    throw null;
                }
                synchronized (this.f) {
                    this.f.D0.remove(Integer.valueOf(this.g));
                }
                return -1L;
            default:
                fg3 fg3Var2 = this.f;
                try {
                    i = this.g;
                    i2 = this.h;
                } catch (IOException e2) {
                    fg3Var2.d(2, 2, e2);
                }
                if (i2 == 0) {
                    throw null;
                }
                fg3Var2.B0.y(i, i2);
                return -1L;
        }
    }
}
