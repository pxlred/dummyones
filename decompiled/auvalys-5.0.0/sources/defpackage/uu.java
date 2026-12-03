package defpackage;

import ai.onnxruntime.R;
import android.content.Context;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class uu implements x13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ uv Z;
    public final /* synthetic */ String h0;
    public final /* synthetic */ boolean i0;
    public final /* synthetic */ iv j0;
    public final /* synthetic */ Context k0;
    public final /* synthetic */ b66 l0;

    public /* synthetic */ uu(boolean z, uv uvVar, String str, boolean z2, iv ivVar, Context context, b66 b66Var, byte b) {
        this.X = b;
        this.Y = z;
        this.Z = uvVar;
        this.h0 = str;
        this.i0 = z2;
        this.j0 = ivVar;
        this.k0 = context;
        this.l0 = b66Var;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        zh0 zh0Var;
        Context context;
        b66 b66Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var = (b33) lf1Var;
                if (!b33Var.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    b33Var.V();
                    break;
                } else {
                    a66.f(rw.Y(-2056710491, new uu(this.Y, this.Z, this.h0, this.i0, this.j0, this.k0, this.l0, (byte) 1), b33Var), b33Var, 6);
                    break;
                }
            default:
                fl7 fl7Var = (fl7) obj;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                fl7Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((b33) lf1Var2).g(fl7Var) ? 4 : 2;
                }
                b33 b33Var2 = (b33) lf1Var2;
                if (!b33Var2.S(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    b33Var2.V();
                    break;
                } else {
                    boolean z = this.Y;
                    String strI = un9.i(z ? R.string.pages_subscribed : R.string.pages_subscribe, b33Var2);
                    final uv uvVar = this.Z;
                    boolean zI = b33Var2.i(uvVar) | b33Var2.h(z);
                    String str = this.h0;
                    boolean zG = zI | b33Var2.g(str);
                    Object objP = b33Var2.P();
                    zh0 zh0Var2 = kf1.a;
                    if (zG || objP == zh0Var2) {
                        objP = new xu(uvVar, z, str, (byte) 0);
                        b33Var2.k0(objP);
                    }
                    a66.i(fl7Var, strI, null, z, (f13) objP, b33Var2, (iIntValue2 & 14) | 384, 0);
                    if (!this.i0) {
                        b33Var2.b0(541585557);
                        iv ivVar = this.j0;
                        kj4 kj4Var = ivVar != null ? ivVar.e : null;
                        final Context context2 = this.k0;
                        final b66 b66Var2 = this.l0;
                        if (kj4Var == null) {
                            b33Var2.b0(541624120);
                            b33Var2.q(false);
                            b66Var = b66Var2;
                            context = context2;
                            zh0Var = zh0Var2;
                        } else {
                            b33Var2.b0(541624121);
                            hl3 hl3Var = tq1.o;
                            e86 e86Var = di3.a;
                            hl3 hl3VarF = wl1.f(hl3Var, "radio");
                            String strI2 = un9.i(R.string.pages_radio, b33Var2);
                            boolean zI2 = b33Var2.i(uvVar) | b33Var2.i(context2) | b33Var2.i(kj4Var) | b33Var2.i(b66Var2);
                            Object objP2 = b33Var2.P();
                            if (zI2 || objP2 == zh0Var2) {
                                zh0Var = zh0Var2;
                                final byte b2 = 0;
                                final kj4 kj4Var2 = kj4Var;
                                f13 f13Var = new f13() { // from class: yu
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b3 = b2;
                                        dj9 dj9Var2 = dj9.a;
                                        b66 b66Var3 = b66Var2;
                                        kj4 kj4Var3 = kj4Var2;
                                        Context context3 = context2;
                                        uv uvVar2 = uvVar;
                                        switch (b3) {
                                            case 0:
                                                uvVar2.d(context3, kj4Var3, b66Var3, false);
                                                break;
                                            default:
                                                uvVar2.d(context3, kj4Var3, b66Var3, true);
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                context = context2;
                                b66Var = b66Var2;
                                b33Var2.k0(f13Var);
                                objP2 = f13Var;
                            } else {
                                b66Var = b66Var2;
                                context = context2;
                                zh0Var = zh0Var2;
                            }
                            a66.d(hl3VarF, strI2, 0L, (f13) objP2, b33Var2, 0);
                            b33Var2.q(false);
                        }
                        kj4 kj4Var3 = ivVar != null ? ivVar.d : null;
                        if (kj4Var3 == null) {
                            b33Var2.b0(541802773);
                        } else {
                            b33Var2.b0(541802774);
                            hl3 hl3Var2 = tq1.k;
                            e86 e86Var2 = di3.a;
                            hl3 hl3VarF2 = wl1.f(hl3Var2, "shuffle");
                            String strI3 = un9.i(R.string.pages_shuffle, b33Var2);
                            boolean zI3 = b33Var2.i(uvVar) | b33Var2.i(context) | b33Var2.i(kj4Var3) | b33Var2.i(b66Var);
                            Object objP3 = b33Var2.P();
                            if (zI3 || objP3 == zh0Var) {
                                final byte b3 = 1;
                                final Context context3 = context;
                                final kj4 kj4Var4 = kj4Var3;
                                final b66 b66Var3 = b66Var;
                                f13 f13Var2 = new f13() { // from class: yu
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        byte b32 = b3;
                                        dj9 dj9Var2 = dj9.a;
                                        b66 b66Var32 = b66Var3;
                                        kj4 kj4Var32 = kj4Var4;
                                        Context context32 = context3;
                                        uv uvVar2 = uvVar;
                                        switch (b32) {
                                            case 0:
                                                uvVar2.d(context32, kj4Var32, b66Var32, false);
                                                break;
                                            default:
                                                uvVar2.d(context32, kj4Var32, b66Var32, true);
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var2.k0(f13Var2);
                                objP3 = f13Var2;
                            }
                            a66.d(hl3VarF2, strI3, 0L, (f13) objP3, b33Var2, 0);
                        }
                        b33Var2.q(false);
                        b33Var2.q(false);
                        break;
                    } else {
                        b33Var2.b0(541962269);
                        b33Var2.q(false);
                        break;
                    }
                }
        }
        return dj9Var;
    }
}
