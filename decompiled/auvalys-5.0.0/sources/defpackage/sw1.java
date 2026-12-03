package defpackage;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class sw1 implements zh4 {
    public final /* synthetic */ byte X;
    public final Object Y;
    public final Object Z;

    public sw1(ai4 ai4Var) {
        this.X = (byte) 3;
        this.Y = ai4Var;
        o21 o21Var = o21.c;
        Class<?> cls = ai4Var.getClass();
        m21 m21Var = (m21) o21Var.a.get(cls);
        this.Z = m21Var == null ? o21Var.a(cls, null) : m21Var;
    }

    @Override // defpackage.zh4
    public final void j(bi4 bi4Var, nh4 nh4Var) {
        byte b = this.X;
        Object obj = this.Y;
        Object obj2 = this.Z;
        switch (b) {
            case 0:
                qw1 qw1Var = (qw1) obj;
                switch (rw1.a[nh4Var.ordinal()]) {
                    case 1:
                        qw1Var.onCreate(bi4Var);
                        break;
                    case 2:
                        qw1Var.onStart(bi4Var);
                        break;
                    case 3:
                        qw1Var.onResume(bi4Var);
                        break;
                    case 4:
                        qw1Var.onPause(bi4Var);
                        break;
                    case 5:
                        qw1Var.onStop(bi4Var);
                        break;
                    case 6:
                        qw1Var.onDestroy(bi4Var);
                        break;
                    case 7:
                        qi0.n("ON_ANY must not been send by anybody");
                        break;
                    default:
                        k91.d();
                        break;
                }
                zh4 zh4Var = (zh4) obj2;
                if (zh4Var != null) {
                    zh4Var.j(bi4Var, nh4Var);
                    break;
                }
                break;
            case 1:
                if (nh4Var == nh4.ON_START) {
                    ((ei4) obj).f(this);
                    ((ya4) obj2).P();
                    break;
                }
                break;
            case 2:
                nz5 nz5Var = (nz5) obj;
                int i = rz5.a[nh4Var.ordinal()];
                if (i == 1) {
                    nz5Var.g(true);
                    break;
                } else if (i == 2) {
                    nz5Var.g(false);
                    break;
                } else if (i == 3) {
                    nz5Var.e();
                    ((ei4) obj2).f(this);
                    break;
                }
                break;
            default:
                ai4 ai4Var = (ai4) obj;
                HashMap map = ((m21) obj2).a;
                m21.a((List) map.get(nh4Var), bi4Var, nh4Var, ai4Var);
                m21.a((List) map.get(nh4.ON_ANY), bi4Var, nh4Var, ai4Var);
                break;
        }
    }

    public /* synthetic */ sw1(Object obj, Object obj2, byte b) {
        this.X = b;
        this.Y = obj;
        this.Z = obj2;
    }

    public sw1(nz5 nz5Var, sz5 sz5Var, ei4 ei4Var) {
        this.X = (byte) 2;
        this.Y = nz5Var;
        this.Z = ei4Var;
    }
}
