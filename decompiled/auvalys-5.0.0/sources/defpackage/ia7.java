package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ia7 extends sg7 implements v13 {
    public final /* synthetic */ List A0;
    public final /* synthetic */ zq5 B0;
    public rn6 Z;
    public vc7 h0;
    public xc7 i0;
    public t14 j0;
    public int k0;
    public int l0;
    public float m0;
    public byte n0;
    public /* synthetic */ Object o0;
    public final /* synthetic */ im1 p0;
    public final /* synthetic */ float q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ zq5 t0;
    public final /* synthetic */ um u0;
    public final /* synthetic */ zq5 v0;
    public final /* synthetic */ um w0;
    public final /* synthetic */ f13 x0;
    public final /* synthetic */ b86 y0;
    public final /* synthetic */ a86 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia7(im1 im1Var, float f, float f2, float f3, zq5 zq5Var, um umVar, zq5 zq5Var2, um umVar2, f13 f13Var, b86 b86Var, a86 a86Var, List list, zq5 zq5Var3, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = im1Var;
        this.q0 = f;
        this.r0 = f2;
        this.s0 = f3;
        this.t0 = zq5Var;
        this.u0 = umVar;
        this.v0 = zq5Var2;
        this.w0 = umVar2;
        this.x0 = f13Var;
        this.y0 = b86Var;
        this.z0 = a86Var;
        this.A0 = list;
        this.B0 = zq5Var3;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((ia7) o((ek1) obj2, (bu8) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        ia7 ia7Var = new ia7(this.p0, this.q0, this.r0, this.s0, this.t0, this.u0, this.v0, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, ek1Var);
        ia7Var.o0 = obj;
        return ia7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        if (r2 == r11) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0082, code lost:
    
        if (r6 == r11) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0084, code lost:
    
        return r11;
     */
    /* JADX WARN: Path cross not found for [B:63:0x018f, B:68:0x01ad], limit reached: 73 */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bf  */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [ek1, lm1, zl1] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0082 -> B:17:0x0085). Please report as a decompilation issue!!! */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        float f;
        Object objB;
        vc7 vc7Var;
        xc7 xc7Var;
        t14 t14VarY;
        float fIntBitsToFloat;
        int i;
        rn6 rn6Var;
        int i2;
        Object objD;
        vc7 vc7Var2;
        byte b;
        Object next;
        ?? r1;
        byte b2;
        char c;
        ia7 ia7Var = this;
        bu8 bu8Var = (bu8) ia7Var.o0;
        byte b3 = ia7Var.n0;
        im1 im1Var = ia7Var.p0;
        byte b4 = 2;
        zq5 zq5Var = ia7Var.t0;
        ek1 ek1Var = null;
        byte b5 = 1;
        jm1 jm1Var = jm1.X;
        if (b3 == 0) {
            f = 0.0f;
            x32.R(obj);
            ia7Var.o0 = bu8Var;
            ia7Var.n0 = (byte) 1;
            objB = ly8.b(bu8Var, ia7Var, 3);
        } else {
            if (b3 != 1) {
                if (b3 != 2) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = ia7Var.l0;
                fIntBitsToFloat = ia7Var.m0;
                i = ia7Var.k0;
                t14VarY = ia7Var.j0;
                xc7Var = ia7Var.i0;
                f = 0.0f;
                vc7Var = ia7Var.h0;
                rn6Var = ia7Var.Z;
                x32.R(obj);
                objD = obj;
                Iterator it = ((jn6) objD).a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        vc7Var2 = vc7Var;
                        b = b5;
                        next = null;
                        break;
                    }
                    next = it.next();
                    b = b5;
                    vc7Var2 = vc7Var;
                    if (qn6.a(((rn6) next).a, rn6Var.a)) {
                        break;
                    }
                    vc7Var = vc7Var2;
                    b5 = b;
                }
                rn6 rn6Var2 = (rn6) next;
                float f2 = ia7Var.q0;
                um umVar = ia7Var.u0;
                if (rn6Var2 != null) {
                    if (rn6Var2.d) {
                        vc7 vc7Var3 = vc7Var2;
                        long jY = s22.Y(rn6Var2, false);
                        bu8 bu8Var2 = bu8Var;
                        xc7Var.X = Float.intBitsToFloat((int) (jY & 4294967295L)) + xc7Var.X;
                        fIntBitsToFloat += Float.intBitsToFloat((int) (jY >> 32));
                        if (i == 0) {
                            float f3 = xc7Var.X;
                            if (f3 > f2 && Math.abs(f3) > Math.abs(fIntBitsToFloat)) {
                                r1 = 0;
                                t14VarY.j(null);
                                zq5Var.setValue(Boolean.TRUE);
                                i = b;
                            }
                            if (i == 0) {
                                rn6Var2.a();
                                b2 = b;
                                c = 3;
                                rr5.Y(im1Var, r1, r1, new ik5(umVar, xc7Var, r1, b2), 3);
                            } else {
                                b2 = b;
                                c = 3;
                            }
                            b5 = b2;
                            vc7Var = vc7Var3;
                            ia7Var = this;
                            bu8Var = bu8Var2;
                            b4 = 2;
                            ia7Var.o0 = bu8Var;
                            ia7Var.Z = rn6Var;
                            ia7Var.h0 = vc7Var;
                            ia7Var.i0 = xc7Var;
                            ia7Var.j0 = t14VarY;
                            ia7Var.k0 = i;
                            ia7Var.m0 = fIntBitsToFloat;
                            ia7Var.l0 = i2;
                            ia7Var.n0 = b4;
                            objD = bu8Var.d(kn6.Y, ia7Var);
                        }
                        r1 = 0;
                        if (i == 0) {
                        }
                        b5 = b2;
                        vc7Var = vc7Var3;
                        ia7Var = this;
                        bu8Var = bu8Var2;
                        b4 = 2;
                        ia7Var.o0 = bu8Var;
                        ia7Var.Z = rn6Var;
                        ia7Var.h0 = vc7Var;
                        ia7Var.i0 = xc7Var;
                        ia7Var.j0 = t14VarY;
                        ia7Var.k0 = i;
                        ia7Var.m0 = fIntBitsToFloat;
                        ia7Var.l0 = i2;
                        ia7Var.n0 = b4;
                        objD = bu8Var.d(kn6.Y, ia7Var);
                    } else {
                        i2 = (rn6Var2.c() && i == 0) ? b : (byte) 0;
                    }
                }
                t14VarY.j(null);
                if (i2 != 0) {
                    zq5Var.setValue(Boolean.FALSE);
                } else if (i != 0) {
                    if (xc7Var.X > ia7Var.r0 * 0.16f) {
                        l6a.l(ia7Var.w0, im1Var, ia7Var.x0, ia7Var.v0);
                    } else {
                        rr5.Y(im1Var, null, null, new q60(umVar, zq5Var, null, (byte) 5), 3);
                    }
                } else if (vc7Var2.X) {
                    zq5Var.setValue(Boolean.FALSE);
                } else {
                    float fAbs = Math.abs(fIntBitsToFloat);
                    zq5 zq5Var2 = ia7Var.B0;
                    List list = ia7Var.A0;
                    a86 a86Var = ia7Var.z0;
                    b86 b86Var = ia7Var.y0;
                    if (fAbs > f2) {
                        zq5Var.setValue(Boolean.FALSE);
                        l6a.m(a86Var, list, b86Var, zq5Var2, fIntBitsToFloat < f ? b86Var.h() + 1 : b86Var.h() - 1);
                    } else {
                        zq5Var.setValue(Boolean.FALSE);
                        l6a.m(a86Var, list, b86Var, zq5Var2, Float.intBitsToFloat((int) (rn6Var.c >> 32)) < ia7Var.s0 * 0.3f ? b86Var.h() - 1 : b86Var.h() + 1);
                    }
                }
                return dj9.a;
            }
            f = 0.0f;
            x32.R(obj);
            objB = obj;
        }
        vc7Var = new vc7();
        xc7Var = new xc7();
        t14VarY = rr5.Y(im1Var, null, null, new vs4(vc7Var, zq5Var, ek1Var, (byte) 27), 3);
        fIntBitsToFloat = f;
        i = 0;
        rn6Var = (rn6) objB;
        i2 = 0;
        ia7Var.o0 = bu8Var;
        ia7Var.Z = rn6Var;
        ia7Var.h0 = vc7Var;
        ia7Var.i0 = xc7Var;
        ia7Var.j0 = t14VarY;
        ia7Var.k0 = i;
        ia7Var.m0 = fIntBitsToFloat;
        ia7Var.l0 = i2;
        ia7Var.n0 = b4;
        objD = bu8Var.d(kn6.Y, ia7Var);
    }
}
