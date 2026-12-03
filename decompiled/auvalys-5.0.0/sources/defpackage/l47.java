package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class l47 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zq5 b;
    public final /* synthetic */ r02 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ float e;
    public final /* synthetic */ x13 f;
    public final /* synthetic */ Context g;
    public final /* synthetic */ f13 h;
    public final /* synthetic */ im1 i;
    public final /* synthetic */ float j;
    public final /* synthetic */ zq5 k;
    public final /* synthetic */ um l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ z83 n;
    public final /* synthetic */ th6 o;
    public final /* synthetic */ s27 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ float r;

    public l47(boolean z, zq5 zq5Var, r02 r02Var, boolean z2, float f, x13 x13Var, Context context, f13 f13Var, im1 im1Var, float f2, zq5 zq5Var2, um umVar, boolean z3, z83 z83Var, th6 th6Var, s27 s27Var, boolean z4, float f3) {
        this.a = z;
        this.b = zq5Var;
        this.c = r02Var;
        this.d = z2;
        this.e = f;
        this.f = x13Var;
        this.g = context;
        this.h = f13Var;
        this.i = im1Var;
        this.j = f2;
        this.k = zq5Var2;
        this.l = umVar;
        this.m = z3;
        this.n = z83Var;
        this.o = th6Var;
        this.p = s27Var;
        this.q = z4;
        this.r = f3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(vn6 vn6Var, ek1 ek1Var) {
        if (!this.a) {
            final xc7 xc7Var = new xc7();
            final vc7 vc7Var = new vc7();
            final jp9 jp9Var = new jp9();
            final zq5 zq5Var = this.b;
            kb kbVar = new kb((Object) xc7Var, (Object) vc7Var, (Object) jp9Var, zq5Var, (byte) 25);
            final r02 r02Var = this.c;
            final boolean z = this.d;
            final float f = this.e;
            final x13 x13Var = this.f;
            final Context context = this.g;
            final f13 f13Var = this.h;
            final im1 im1Var = this.i;
            final float f2 = this.j;
            final zq5 zq5Var2 = this.k;
            final um umVar = this.l;
            final boolean z2 = this.m;
            final z83 z83Var = this.n;
            final th6 th6Var = this.o;
            final s27 s27Var = this.p;
            final boolean z3 = this.q;
            f13 f13Var2 = new f13() { // from class: h47
                /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
                @Override // defpackage.f13
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object a() {
                    im1 im1Var2;
                    boolean z4;
                    float fB = gp9.b(jp9Var.b());
                    float fD0 = r02Var.D0(700.0f);
                    xc7 xc7Var2 = xc7Var;
                    float fAbs = Math.abs(xc7Var2.X);
                    boolean z5 = z;
                    float f3 = f;
                    x13 x13Var2 = x13Var;
                    Context context2 = context;
                    im1 im1Var3 = im1Var;
                    um umVar2 = umVar;
                    dj9 dj9Var = dj9.a;
                    boolean z6 = false;
                    if (z5) {
                        if (fAbs >= f3 * 0.2f) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            rb2 rb2Var = o47.a;
                            zq5 zq5Var3 = zq5Var2;
                            if (jCurrentTimeMillis - ((Number) zq5Var3.getValue()).longValue() > 3000) {
                                zq5Var3.setValue(Long.valueOf(jCurrentTimeMillis));
                                String string = context2.getString(R.string.look_queue_locked);
                                string.getClass();
                                x13Var2.d(string, context2.getString(R.string.look_unlock), f13Var);
                            }
                        }
                        rr5.Y(im1Var3, null, null, new j47(umVar2, null, (byte) 0), 3);
                        return dj9Var;
                    }
                    if (xc7Var2.X > 0.0f) {
                        im1Var2 = im1Var3;
                        z4 = true;
                    } else {
                        im1Var2 = im1Var3;
                        z4 = false;
                    }
                    if (fAbs >= f2) {
                        z6 = true;
                    } else if (fAbs >= 0.2f * f3 && Math.abs(fB) >= fD0) {
                        if ((fB > 0.0f) == z4) {
                        }
                    }
                    rr5.Y(im1Var2, null, null, new k47(z6, z4, z2, z83Var, context2, th6Var, s27Var, x13Var2, umVar2, z3, f3, null), 3);
                    rb2 rb2Var2 = o47.a;
                    zq5Var.setValue(Boolean.FALSE);
                    return dj9Var;
                }
            };
            kc1 kc1Var = new kc1(im1Var, umVar, (byte) 2);
            final float f3 = this.r;
            Object objU = kz7.U(vn6Var, kbVar, f13Var2, kc1Var, new v13() { // from class: i47
                /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
                @Override // defpackage.v13
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object l(Object obj, Object obj2) {
                    float fB;
                    float fAbs;
                    rn6 rn6Var = (rn6) obj;
                    float fFloatValue = ((Float) obj2).floatValue();
                    rn6Var.getClass();
                    jp9Var.a(rn6Var.b, rn6Var.c);
                    rn6Var.a();
                    xc7 xc7Var2 = xc7Var;
                    float f4 = xc7Var2.X + fFloatValue;
                    xc7Var2.X = f4;
                    float f5 = f4 >= 0.0f ? 1.0f : -1.0f;
                    float fAbs2 = Math.abs(f4);
                    boolean z4 = z;
                    boolean z5 = z2;
                    float f6 = f2;
                    float f7 = f;
                    float f8 = f3;
                    if (!z4) {
                        float f9 = xc7Var2.X;
                        if (f9 > 0.0f && z5) {
                            rb2 rb2Var = o47.a;
                            fAbs = (1.0f - (1.0f / (((Math.abs(fAbs2) * 0.55f) / f8) + 1.0f))) * f8;
                        } else if (fAbs2 <= f6) {
                            fAbs = f9;
                        } else {
                            fB = wl1.b(fAbs2, f6, 0.35f, f6);
                            float f10 = 0.7f * f7;
                            if (fB > f10) {
                                fB = f10;
                            }
                        }
                        rr5.Y(im1Var, null, null, new da0(umVar, fAbs, null, (byte) 7), 3);
                        z83 z83Var2 = z83Var;
                        boolean z6 = true;
                        if (z4) {
                            if (fAbs2 < f6 || (xc7Var2.X > 0.0f && z5)) {
                                z6 = false;
                            }
                            zq5 zq5Var3 = zq5Var;
                            if (z6) {
                                rb2 rb2Var2 = o47.a;
                                if (!((Boolean) zq5Var3.getValue()).booleanValue()) {
                                    ((de6) z83Var2).a(26);
                                }
                            }
                            rb2 rb2Var3 = o47.a;
                            zq5Var3.setValue(Boolean.valueOf(z6));
                        } else {
                            vc7 vc7Var2 = vc7Var;
                            if (!vc7Var2.X && fAbs2 >= f7 * 0.2f) {
                                vc7Var2.X = true;
                                ((de6) z83Var2).a(26);
                            }
                        }
                        return dj9.a;
                    }
                    rb2 rb2Var4 = o47.a;
                    fB = (1.0f - (1.0f / (((Math.abs(fAbs2) * 0.55f) / f8) + 1.0f))) * f8;
                    fAbs = fB * f5;
                    rr5.Y(im1Var, null, null, new da0(umVar, fAbs, null, (byte) 7), 3);
                    z83 z83Var22 = z83Var;
                    boolean z62 = true;
                    if (z4) {
                    }
                    return dj9.a;
                }
            }, ek1Var);
            if (objU == jm1.X) {
                return objU;
            }
        }
        return dj9.a;
    }
}
