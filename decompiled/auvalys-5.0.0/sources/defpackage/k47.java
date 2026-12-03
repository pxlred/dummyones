package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class k47 extends vt8 implements v13 {
    public byte i0;
    public final /* synthetic */ boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ boolean l0;
    public final /* synthetic */ z83 m0;
    public final /* synthetic */ Context n0;
    public final /* synthetic */ th6 o0;
    public final /* synthetic */ s27 p0;
    public final /* synthetic */ x13 q0;
    public final /* synthetic */ um r0;
    public final /* synthetic */ boolean s0;
    public final /* synthetic */ float t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k47(boolean z, boolean z2, boolean z3, z83 z83Var, Context context, th6 th6Var, s27 s27Var, x13 x13Var, um umVar, boolean z4, float f, ek1 ek1Var) {
        super(2, ek1Var);
        this.j0 = z;
        this.k0 = z2;
        this.l0 = z3;
        this.m0 = z83Var;
        this.n0 = context;
        this.o0 = th6Var;
        this.p0 = s27Var;
        this.q0 = x13Var;
        this.r0 = umVar;
        this.s0 = z4;
        this.t0 = f;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((k47) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        return new k47(this.j0, this.k0, this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, this.s0, this.t0, ek1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        if (r0 == r7) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b6, code lost:
    
        if (r0 == r7) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        jm1 jm1Var;
        jm1 jm1Var2;
        Object objB2;
        Object objB3;
        Object objB4;
        byte b = this.i0;
        s27 s27Var = this.p0;
        th6 th6Var = this.o0;
        x13 x13Var = this.q0;
        Context context = this.n0;
        jm1 jm1Var3 = jm1.X;
        switch (b) {
            case 0:
                x32.R(obj);
                z83 z83Var = this.m0;
                boolean z = this.l0;
                boolean z2 = this.k0;
                boolean z3 = this.j0;
                if (!z3 || !z2 || z) {
                    if (!z3 || !z2 || !z) {
                        if (!z3 || z2) {
                            Float f = new Float(0.0f);
                            li8 li8VarF0 = rw.f0(0.85f, 400.0f, null, 4);
                            this.i0 = (byte) 6;
                            objB = um.b(this.r0, f, li8VarF0, null, null, this, 12);
                            if (objB == jm1Var3) {
                                return jm1Var3;
                            }
                            return dj9.a;
                        }
                        ((de6) z83Var).a(0);
                        Float f2 = new Float(-this.t0);
                        zg9 zg9VarH0 = rw.h0(150, 0, new iq1(0.2f, 0.0f, 0.0f, 1.0f), 2);
                        this.i0 = (byte) 3;
                        jm1Var = jm1Var3;
                        if (um.b(this.r0, f2, zg9VarH0, null, null, this, 12) == jm1Var) {
                            return jm1Var;
                        }
                        o47.u(context, th6Var, s27Var, x13Var);
                        this.i0 = (byte) 4;
                        if (s38.z0(450L, this) == jm1Var) {
                            return jm1Var;
                        }
                        Float f3 = new Float(0.0f);
                        li8 li8VarF02 = rw.f0(0.85f, 400.0f, null, 4);
                        this.i0 = (byte) 5;
                        objB4 = um.b(this.r0, f3, li8VarF02, null, null, this, 12);
                        if (objB4 == jm1Var) {
                            return jm1Var;
                        }
                        return dj9.a;
                    }
                    String string = context.getString(this.s0 ? R.string.look_queue_playing_now : R.string.look_queue_already_next);
                    string.getClass();
                    x13Var.d(string, null, null);
                    jm1Var2 = jm1Var3;
                    Float f4 = new Float(0.0f);
                    li8 li8VarF03 = rw.f0(0.85f, 400.0f, null, 4);
                    this.i0 = (byte) 2;
                    objB2 = um.b(this.r0, f4, li8VarF03, null, null, this, 12);
                    break;
                } else {
                    ((de6) z83Var).a(0);
                    o47.t(context, th6Var, s27Var, x13Var);
                    Float f5 = new Float(0.0f);
                    li8 li8VarF04 = rw.f0(0.85f, 400.0f, null, 4);
                    this.i0 = (byte) 1;
                    jm1Var2 = jm1Var3;
                    objB3 = um.b(this.r0, f5, li8VarF04, null, null, this, 12);
                    break;
                }
                return jm1Var2;
            case 1:
                x32.R(obj);
                objB3 = obj;
                return dj9.a;
            case 2:
                x32.R(obj);
                objB2 = obj;
                return dj9.a;
            case 3:
                x32.R(obj);
                jm1Var = jm1Var3;
                o47.u(context, th6Var, s27Var, x13Var);
                this.i0 = (byte) 4;
                if (s38.z0(450L, this) == jm1Var) {
                }
                Float f32 = new Float(0.0f);
                li8 li8VarF022 = rw.f0(0.85f, 400.0f, null, 4);
                this.i0 = (byte) 5;
                objB4 = um.b(this.r0, f32, li8VarF022, null, null, this, 12);
                if (objB4 == jm1Var) {
                }
                return dj9.a;
            case 4:
                x32.R(obj);
                jm1Var = jm1Var3;
                Float f322 = new Float(0.0f);
                li8 li8VarF0222 = rw.f0(0.85f, 400.0f, null, 4);
                this.i0 = (byte) 5;
                objB4 = um.b(this.r0, f322, li8VarF0222, null, null, this, 12);
                if (objB4 == jm1Var) {
                }
                return dj9.a;
            case 5:
                x32.R(obj);
                objB4 = obj;
                return dj9.a;
            case 6:
                x32.R(obj);
                objB = obj;
                return dj9.a;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
