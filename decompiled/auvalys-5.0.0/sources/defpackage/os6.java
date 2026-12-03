package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class os6 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ long j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Comparable l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ os6(Object obj, Comparable comparable, long j, Object obj2, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.k0 = obj;
        this.l0 = comparable;
        this.j0 = j;
        this.m0 = obj2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((os6) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Comparable comparable = this.l0;
        Object obj3 = this.k0;
        switch (b) {
            case 0:
                return new os6((it6) obj3, (Uri) comparable, this.j0, (lt9) obj2, ek1Var, (byte) 0);
            default:
                return new os6((jz) obj3, (String) comparable, this.j0, (ap8) obj2, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        Object obj2 = this.m0;
        Comparable comparable = this.l0;
        Object obj3 = this.k0;
        switch (b) {
            case 0:
                x32.R(obj);
                it6 it6Var = (it6) obj3;
                return nl8.l(it6Var.b, (Uri) comparable, this.j0, it6Var.x() ? 1600 : 2048, (lt9) obj2);
            default:
                x32.R(obj);
                r81 r81Var = new r81((byte) 14);
                r81Var.P(((jz) obj3).d);
                r81Var.z("User-Agent", (String) comparable);
                long j = this.j0 - 1;
                StringBuilder sbM = um2.m(j, "bytes=", "-");
                sbM.append(j);
                r81Var.z("Range", sbM.toString());
                r81Var.t();
                df7 df7VarM = r81Var.m();
                boolean z = true;
                try {
                    Set set = ap8.p;
                    sy5 sy5Var = (sy5) ((ap8) obj2).m.getValue();
                    sy5Var.getClass();
                    kg7 kg7VarE = new e77(sy5Var, df7VarM, false).e();
                    try {
                        int i = kg7VarE.h0;
                        boolean z2 = i == 206 || i == 200;
                        kg7VarE.close();
                        z = z2;
                    } finally {
                    }
                } catch (IOException unused) {
                }
                return Boolean.valueOf(z);
        }
    }
}
