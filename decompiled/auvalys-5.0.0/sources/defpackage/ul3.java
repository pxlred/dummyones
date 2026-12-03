package defpackage;

import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ul3 extends oz1 {
    public final /* synthetic */ byte n = 0;
    public final Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul3(nt8 nt8Var, Size size) {
        super(34, size);
        this.o = nt8Var;
    }

    @Override // defpackage.oz1
    public final tk4 f() {
        byte b = this.n;
        Object obj = this.o;
        switch (b) {
            case 0:
                return r55.W((Surface) obj);
            default:
                return ((nt8) obj).f;
        }
    }

    public ul3(Surface surface, Size size, int i) {
        super(i, size);
        this.o = surface;
    }
}
