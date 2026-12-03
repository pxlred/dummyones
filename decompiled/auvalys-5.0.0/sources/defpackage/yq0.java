package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yq0 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Serializable k0;
    public final /* synthetic */ Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yq0(Object obj, Serializable serializable, Object obj2, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = obj;
        this.k0 = serializable;
        this.l0 = obj2;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.l0;
        Serializable serializable = this.k0;
        Object obj3 = this.j0;
        switch (b) {
            case 0:
                return new yq0((ad7) obj3, (ad7) serializable, (vf) obj2, (ek1) obj, (byte) 0).q(dj9Var);
            default:
                return new yq0((r86) obj3, (String) serializable, (h13) obj2, (ek1) obj, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        Object obj2 = this.l0;
        Serializable serializable = this.k0;
        Object obj3 = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ((ad7) obj3).X = null;
                if (((ad7) serializable).X == null) {
                    return null;
                }
                ((vf) obj2).b();
                return new w06(null, new ao0(13), 1);
            default:
                x32.R(obj);
                rm7 rm7VarZ0 = ((r86) obj3).b.z0((String) serializable);
                try {
                    Object objB = ((h13) obj2).b(rm7VarZ0);
                    r55.D(rm7VarZ0, null);
                    return objB;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        r55.D(rm7VarZ0, th);
                        throw th2;
                    }
                }
        }
    }
}
