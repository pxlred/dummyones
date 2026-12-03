package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fw9 extends sg7 implements v13 {
    public yc7 Z;
    public float h0;
    public float i0;
    public byte j0;
    public /* synthetic */ Object k0;
    public final /* synthetic */ im1 l0;
    public final /* synthetic */ um m0;
    public final /* synthetic */ z83 n0;
    public final /* synthetic */ zq5 o0;
    public final /* synthetic */ th6 p0;
    public final /* synthetic */ Context q0;
    public final /* synthetic */ um r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw9(im1 im1Var, um umVar, z83 z83Var, zq5 zq5Var, th6 th6Var, Context context, um umVar2, ek1 ek1Var) {
        super(2, ek1Var);
        this.l0 = im1Var;
        this.m0 = umVar;
        this.n0 = z83Var;
        this.o0 = zq5Var;
        this.p0 = th6Var;
        this.q0 = context;
        this.r0 = umVar2;
    }

    public static final float s(float f, float f2, yc7 yc7Var, z83 z83Var, float f3) {
        float fA = um2.a(f3, f, f2, 0.0f, 1.0f);
        g76 g76Var = fA < 0.015f ? new g76(Float.valueOf(0.0f), 0) : Math.abs(fA - 0.5f) < 0.015f ? new g76(Float.valueOf(0.5f), 1) : fA > 0.985f ? new g76(Float.valueOf(1.0f), 2) : new g76(Float.valueOf(fA), -1);
        float fFloatValue = ((Number) g76Var.X).floatValue();
        int iIntValue = ((Number) g76Var.Y).intValue();
        if (iIntValue >= 0 && iIntValue != yc7Var.X) {
            ((de6) z83Var).a(26);
        }
        yc7Var.X = iIntValue;
        return fFloatValue;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((fw9) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        fw9 fw9Var = new fw9(this.l0, this.m0, this.n0, this.o0, this.p0, this.q0, this.r0, ek1Var);
        fw9Var.k0 = obj;
        return fw9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0123  */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [ek1, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object objB;
        char c;
        zq5 zq5Var;
        jm1 jm1Var;
        Object objJ;
        final float f;
        final float f2;
        yc7 yc7Var;
        rn6 rn6Var;
        final zq5 zq5Var2;
        ?? r9;
        bu8 bu8Var = (bu8) this.k0;
        byte b = this.j0;
        im1 im1Var = this.l0;
        Context context = this.q0;
        th6 th6Var = this.p0;
        z83 z83Var = this.n0;
        um umVar = this.m0;
        zq5 zq5Var3 = this.o0;
        jm1 jm1Var2 = jm1.X;
        if (b == 0) {
            x32.R(obj);
            this.k0 = bu8Var;
            this.j0 = (byte) 1;
            objB = ly8.b(bu8Var, this, 2);
            if (objB == jm1Var2) {
                return jm1Var2;
            }
        } else {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                    zq5Var2 = zq5Var3;
                    r9 = 0;
                    Float f3 = (Float) zq5Var2.getValue();
                    rr5.Y(im1Var, r9, r9, new j47(umVar, r9, (byte) 6), 3);
                    rr5.Y(im1Var, r9, r9, new re((Object) f3, (Object) this.r0, (Object) this.p0, zq5Var2, (ek1) null, (byte) 22), 3);
                    return dj9.a;
                }
                float f4 = this.i0;
                float f5 = this.h0;
                yc7Var = this.Z;
                x32.R(obj);
                f = f5;
                zq5Var = zq5Var3;
                jm1Var = jm1Var2;
                c = ' ';
                f2 = f4;
                objJ = obj;
                rn6Var = (rn6) objJ;
                if (rn6Var == null) {
                    zq5Var.setValue(new Float(s(f, f2, yc7Var, z83Var, Float.intBitsToFloat((int) (rn6Var.c >> c)))));
                    Float f6 = (Float) zq5Var.getValue();
                    f6.getClass();
                    o32.d0(th6Var, context, f6.floatValue());
                    long j = rn6Var.a;
                    final z83 z83Var2 = this.n0;
                    final th6 th6Var2 = this.p0;
                    final Context context2 = this.q0;
                    zq5Var2 = zq5Var;
                    jm1 jm1Var3 = jm1Var;
                    r9 = 0;
                    final yc7 yc7Var2 = yc7Var;
                    h13 h13Var = new h13() { // from class: ew9
                        @Override // defpackage.h13
                        public final Object b(Object obj2) {
                            rn6 rn6Var2 = (rn6) obj2;
                            rn6Var2.a();
                            Float fValueOf = Float.valueOf(fw9.s(f, f2, yc7Var2, z83Var2, Float.intBitsToFloat((int) (rn6Var2.c >> 32))));
                            zq5 zq5Var4 = zq5Var2;
                            zq5Var4.setValue(fValueOf);
                            Float f7 = (Float) zq5Var4.getValue();
                            f7.getClass();
                            o32.d0(th6Var2, context2, f7.floatValue());
                            return dj9.a;
                        }
                    };
                    this.k0 = null;
                    this.Z = null;
                    this.h0 = f;
                    this.i0 = f2;
                    this.j0 = (byte) 3;
                    if (kz7.X(bu8Var, j, h13Var, this) == jm1Var3) {
                        return jm1Var3;
                    }
                } else {
                    zq5Var2 = zq5Var;
                    r9 = 0;
                }
                Float f32 = (Float) zq5Var2.getValue();
                rr5.Y(im1Var, r9, r9, new j47(umVar, r9, (byte) 6), 3);
                rr5.Y(im1Var, r9, r9, new re((Object) f32, (Object) this.r0, (Object) this.p0, zq5Var2, (ek1) null, (byte) 22), 3);
                return dj9.a;
            }
            x32.R(obj);
            objB = obj;
        }
        rn6 rn6Var2 = (rn6) objB;
        float fD0 = bu8Var.D0(9.0f);
        c = ' ';
        float f7 = ((int) (bu8Var.i0.C0 >> 32)) - (2.0f * fD0);
        if (f7 < 1.0f) {
            f7 = 1.0f;
        }
        yc7 yc7Var3 = new yc7();
        yc7Var3.X = -1;
        rr5.Y(im1Var, null, null, new j47(umVar, null, (byte) 5), 3);
        zq5Var = zq5Var3;
        zq5Var.setValue(new Float(s(fD0, f7, yc7Var3, z83Var, Float.intBitsToFloat((int) (rn6Var2.c >> 32)))));
        Float f8 = (Float) zq5Var.getValue();
        f8.getClass();
        o32.d0(th6Var, context, f8.floatValue());
        jm1Var = jm1Var2;
        long j2 = rn6Var2.a;
        mh8 mh8Var = new mh8((byte) 17);
        this.k0 = bu8Var;
        this.Z = yc7Var3;
        this.h0 = fD0;
        this.i0 = f7;
        this.j0 = (byte) 2;
        objJ = kz7.J(bu8Var, j2, mh8Var, this);
        if (objJ == jm1Var) {
            return jm1Var;
        }
        f = fD0;
        f2 = f7;
        yc7Var = yc7Var3;
        rn6Var = (rn6) objJ;
        if (rn6Var == null) {
        }
        Float f322 = (Float) zq5Var2.getValue();
        rr5.Y(im1Var, r9, r9, new j47(umVar, r9, (byte) 6), 3);
        rr5.Y(im1Var, r9, r9, new re((Object) f322, (Object) this.r0, (Object) this.p0, zq5Var2, (ek1) null, (byte) 22), 3);
        return dj9.a;
    }
}
