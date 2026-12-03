package defpackage;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bg3 extends uy8 {
    public final /* synthetic */ byte e = 1;
    public final /* synthetic */ fg3 f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg3(String str, fg3 fg3Var, int i, List list, boolean z) {
        super(str, true);
        this.f = fg3Var;
        this.g = i;
    }

    @Override // defpackage.uy8
    public final long a() {
        switch (this.e) {
            case 0:
                this.f.o0.getClass();
                try {
                    this.f.B0.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.D0.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused) {
                }
                return -1L;
            default:
                this.f.o0.getClass();
                try {
                    this.f.B0.y(this.g, 9);
                    synchronized (this.f) {
                        this.f.D0.remove(Integer.valueOf(this.g));
                    }
                } catch (IOException unused2) {
                }
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg3(String str, fg3 fg3Var, int i, List list) {
        super(str, true);
        this.f = fg3Var;
        this.g = i;
    }
}
