package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class av implements x13 {
    public final /* synthetic */ byte X = 1;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ boolean h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    public /* synthetic */ av(xb8 xb8Var, boolean z, f13 f13Var, wp7 wp7Var, h13 h13Var, boolean z2, oc9 oc9Var, boolean z3) {
        this.i0 = xb8Var;
        this.Y = z;
        this.j0 = f13Var;
        this.k0 = wp7Var;
        this.l0 = h13Var;
        this.Z = z2;
        this.m0 = oc9Var;
        this.h0 = z3;
    }

    @Override // defpackage.x13
    public final Object d(Object obj, Object obj2, Object obj3) {
        uv uvVar;
        boolean z;
        hl3 hl3VarD;
        boolean z2;
        b33 b33Var;
        boolean z3;
        boolean z4;
        Object py3Var;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        Object obj4 = kf1.a;
        Object obj5 = this.m0;
        boolean z5 = this.Z;
        Object obj6 = this.l0;
        Object obj7 = this.k0;
        Object obj8 = this.j0;
        boolean z6 = this.Y;
        Object obj9 = this.i0;
        switch (b) {
            case 0:
                uv uvVar2 = (uv) obj9;
                Context context = (Context) obj8;
                b66 b66Var = (b66) obj7;
                bj1 bj1Var = (bj1) obj6;
                List list = (List) obj5;
                lf1 lf1Var = (lf1) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var2 = (b33) lf1Var;
                if (b33Var2.S(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean z7 = this.h0;
                    if (z6) {
                        b33Var2.b0(65717203);
                        hl3 hl3Var = tq1.g;
                        e86 e86Var = di3.a;
                        hl3 hl3VarF = wl1.f(hl3Var, "play");
                        String strI = un9.i(R.string.pages_play_all, b33Var2);
                        boolean z8 = !z5;
                        boolean zI = b33Var2.i(uvVar2) | b33Var2.i(context) | b33Var2.i(b66Var) | b33Var2.i(bj1Var) | b33Var2.i(list) | b33Var2.h(z7);
                        Object objP = b33Var2.P();
                        if (zI || objP == obj4) {
                            uvVar = uvVar2;
                            pu puVar = new pu((byte) 0, uvVar, context, b66Var, bj1Var, list, z7);
                            z = z7;
                            b33Var2.k0(puVar);
                            objP = puVar;
                        } else {
                            uvVar = uvVar2;
                            z = z7;
                        }
                        gf8.g(hl3VarF, strI, z8, (f13) objP, b33Var2, 0);
                        b33Var2.q(false);
                    } else {
                        uvVar = uvVar2;
                        z = z7;
                        b33Var2.b0(65922857);
                        b33Var2.q(false);
                    }
                    if (z5) {
                        b33Var2.b0(65961173);
                        if (z) {
                            e86 e86Var2 = di3.a;
                            hl3VarD = wl1.f(null, "globe");
                        } else {
                            hl3 hl3VarD2 = v62.e;
                            if (hl3VarD2 == null) {
                                gl3 gl3Var = new gl3("Rounded.LibraryMusic", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                nb8 nb8Var = new nb8(-72057594037927936L);
                                w86 w86VarG = u06.g(20.0f, 2.0f, 8.0f, 2.0f);
                                w86VarG.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                                w86VarG.n(12.0f);
                                w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                w86VarG.g(12.0f);
                                w86VarG.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                w86VarG.h(22.0f, 4.0f);
                                w86VarG.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                w86VarG.c();
                                w86VarG.j(17.0f, 7.0f);
                                w86VarG.g(-2.0f);
                                w86VarG.n(5.37f);
                                w86VarG.e(0.0f, 1.27f, -0.9f, 2.44f, -2.16f, 2.6f);
                                w86VarG.e(-1.69f, 0.23f, -3.11f, -1.25f, -2.8f, -2.95f);
                                w86VarG.e(0.2f, -1.1f, 1.18f, -1.95f, 2.3f, -2.02f);
                                w86VarG.e(0.63f, -0.04f, 1.2f, 0.16f, 1.66f, 0.51f);
                                w86VarG.h(14.0f, 6.0f);
                                w86VarG.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                                w86VarG.g(2.0f);
                                w86VarG.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                                w86VarG.l(-0.45f, 1.0f, -1.0f, 1.0f);
                                w86VarG.c();
                                w86VarG.j(3.0f, 6.0f);
                                w86VarG.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                                w86VarG.n(13.0f);
                                w86VarG.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                w86VarG.g(13.0f);
                                w86VarG.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                                w86VarG.l(-0.45f, -1.0f, -1.0f, -1.0f);
                                w86VarG.h(5.0f, 20.0f);
                                w86VarG.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                                w86VarG.h(4.0f, 7.0f);
                                w86VarG.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                                w86VarG.c();
                                gl3.c(gl3Var, w86VarG.a, 0, nb8Var, null, 1.0f, 0, 2, 1.0f, 14336);
                                hl3VarD2 = gl3Var.d();
                                v62.e = hl3VarD2;
                            }
                            e86 e86Var3 = di3.a;
                            hl3VarD = um2.d(hl3VarD2, "library_music");
                        }
                        hl3 hl3Var2 = hl3VarD;
                        String strI2 = un9.i(z ? R.string.pages_view_online : R.string.pages_view_library, b33Var2);
                        boolean zI2 = b33Var2.i(uvVar);
                        Object objP2 = b33Var2.P();
                        if (zI2 || objP2 == obj4) {
                            z2 = false;
                            objP2 = new qu(uvVar, (byte) 0);
                            b33Var2.k0(objP2);
                        } else {
                            z2 = false;
                        }
                        gf8.g(hl3Var2, strI2, true, (f13) objP2, b33Var2, 384);
                        b33Var2.q(z2);
                        break;
                    } else {
                        b33Var2.b0(66380169);
                        b33Var2.q(false);
                        break;
                    }
                } else {
                    b33Var2.V();
                    break;
                }
            default:
                xb8 xb8Var = (xb8) obj9;
                final f13 f13Var = (f13) obj8;
                final wp7 wp7Var = (wp7) obj7;
                h13 h13Var = (h13) obj6;
                oc9 oc9Var = (oc9) obj5;
                lf1 lf1Var2 = (lf1) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((la1) obj).getClass();
                b33 b33Var3 = (b33) lf1Var2;
                if (b33Var3.S(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    List list2 = n72.d0(xb8Var).c;
                    list2.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj10 : list2) {
                        String str = ((fv) obj10).b;
                        if (str != null && !rp8.e0(str)) {
                            arrayList.add(obj10);
                        }
                    }
                    if (z6 || arrayList.isEmpty()) {
                        b33Var = b33Var3;
                        z3 = false;
                        b33Var.b0(1580736131);
                        b33Var.q(false);
                    } else {
                        b33Var3.b0(1580327706);
                        hl3 hl3Var3 = cd4.a;
                        hl3 hl3VarA = di3.a("user", new do3((byte) 23));
                        String strI3 = un9.i(R.string.menus_view_artist, b33Var3);
                        Object objP3 = b33Var3.P();
                        if (objP3 == obj4) {
                            objP3 = new ov3((byte) 11);
                            b33Var3.k0(objP3);
                        }
                        String strQ0 = i81.Q0(arrayList, ", ", null, null, (h13) objP3, 30);
                        boolean zI3 = b33Var3.i(arrayList) | b33Var3.g(f13Var) | b33Var3.i(wp7Var) | b33Var3.g(h13Var);
                        Object objP4 = b33Var3.P();
                        if (zI3 || objP4 == obj4) {
                            b33Var = b33Var3;
                            py3Var = new py3(arrayList, f13Var, wp7Var, h13Var, (byte) 0);
                            b33Var.k0(py3Var);
                        } else {
                            py3Var = objP4;
                            b33Var = b33Var3;
                        }
                        kz7.p(hl3VarA, strI3, strQ0, false, 0L, null, null, false, (f13) py3Var, b33Var, 0, 504);
                        z3 = false;
                        b33Var.q(false);
                    }
                    final String str2 = xb8Var.e;
                    if (str2 != null) {
                        b33Var.b0(1580828635);
                        if (z6 || zp8.N(str2, "MPSP", z3)) {
                            b33Var.b0(1580878948);
                            hl3 hl3Var4 = cd4.a;
                            hl3 hl3VarA2 = di3.a("mic", new do3((byte) 25));
                            String strI4 = un9.i(R.string.menus_view_podcast, b33Var);
                            String str3 = xb8Var.f;
                            boolean zG = b33Var.g(f13Var) | b33Var.i(wp7Var) | b33Var.g(str2);
                            Object objP5 = b33Var.P();
                            if (zG || objP5 == obj4) {
                                final byte b2 = 0;
                                objP5 = new f13() { // from class: qy3
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        Object nk7Var;
                                        Object ik7Var;
                                        byte b3 = b2;
                                        dj9 dj9Var2 = dj9.a;
                                        String str4 = str2;
                                        wp7 wp7Var2 = wp7Var;
                                        f13 f13Var2 = f13Var;
                                        switch (b3) {
                                            case 0:
                                                f13Var2.a();
                                                l0 l0Var = wp7Var2.e;
                                                str4.getClass();
                                                if (eo2.d("podcast") != null) {
                                                    Map mapSingletonMap = Collections.singletonMap("id", str4);
                                                    mapSingletonMap.getClass();
                                                    nk7Var = new kk7("podcast", mapSingletonMap);
                                                } else {
                                                    nk7Var = new nk7(rp8.m0(str4, "MPSP"));
                                                }
                                                l0Var.b(nk7Var);
                                                break;
                                            default:
                                                f13Var2.a();
                                                l0 l0Var2 = wp7Var2.e;
                                                str4.getClass();
                                                if (zp8.N(str4, "local:", false)) {
                                                    Map mapSingletonMap2 = Collections.singletonMap("id", str4);
                                                    mapSingletonMap2.getClass();
                                                    ik7Var = new kk7("local_album", mapSingletonMap2);
                                                } else {
                                                    ik7Var = new ik7(str4);
                                                }
                                                l0Var2.b(ik7Var);
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var.k0(objP5);
                            }
                            kz7.p(hl3VarA2, strI4, str3, false, 0L, null, null, false, (f13) objP5, b33Var, 0, 504);
                            kz7.x(wp7Var, str2, xb8Var.f, b33Var, 8);
                            z4 = false;
                            b33Var.q(false);
                        } else {
                            b33Var.b0(1581199147);
                            hl3 hl3Var5 = cd4.n;
                            String strI5 = un9.i(R.string.menus_view_album, b33Var);
                            String str4 = xb8Var.f;
                            boolean zG2 = b33Var.g(f13Var) | b33Var.i(wp7Var) | b33Var.g(str2);
                            Object objP6 = b33Var.P();
                            if (zG2 || objP6 == obj4) {
                                final byte b3 = 1;
                                objP6 = new f13() { // from class: qy3
                                    @Override // defpackage.f13
                                    public final Object a() {
                                        Object nk7Var;
                                        Object ik7Var;
                                        byte b32 = b3;
                                        dj9 dj9Var2 = dj9.a;
                                        String str42 = str2;
                                        wp7 wp7Var2 = wp7Var;
                                        f13 f13Var2 = f13Var;
                                        switch (b32) {
                                            case 0:
                                                f13Var2.a();
                                                l0 l0Var = wp7Var2.e;
                                                str42.getClass();
                                                if (eo2.d("podcast") != null) {
                                                    Map mapSingletonMap = Collections.singletonMap("id", str42);
                                                    mapSingletonMap.getClass();
                                                    nk7Var = new kk7("podcast", mapSingletonMap);
                                                } else {
                                                    nk7Var = new nk7(rp8.m0(str42, "MPSP"));
                                                }
                                                l0Var.b(nk7Var);
                                                break;
                                            default:
                                                f13Var2.a();
                                                l0 l0Var2 = wp7Var2.e;
                                                str42.getClass();
                                                if (zp8.N(str42, "local:", false)) {
                                                    Map mapSingletonMap2 = Collections.singletonMap("id", str42);
                                                    mapSingletonMap2.getClass();
                                                    ik7Var = new kk7("local_album", mapSingletonMap2);
                                                } else {
                                                    ik7Var = new ik7(str42);
                                                }
                                                l0Var2.b(ik7Var);
                                                break;
                                        }
                                        return dj9Var2;
                                    }
                                };
                                b33Var.k0(objP6);
                            }
                            kz7.p(hl3Var5, strI5, str4, false, 0L, null, null, false, (f13) objP6, b33Var, 0, 504);
                            z4 = false;
                            b33Var.q(false);
                        }
                        b33Var.q(z4);
                    } else {
                        b33Var.b0(1581451363);
                        b33Var.q(z3);
                    }
                    if (z5) {
                        b33Var.b0(1581656707);
                        b33Var.q(false);
                        break;
                    } else {
                        b33Var.b0(1581483727);
                        kz7.z(wp7Var, oc9Var, this.h0, b33Var, 8);
                        hl3 hl3Var6 = cd4.a;
                        e86 e86Var4 = di3.a;
                        hl3 hl3VarA3 = di3.a("info", new do3((byte) 21));
                        String strI6 = un9.i(R.string.menus_details, b33Var);
                        boolean zG3 = b33Var.g(h13Var) | b33Var.i(xb8Var);
                        Object objP7 = b33Var.P();
                        if (zG3 || objP7 == obj4) {
                            objP7 = new ry3(h13Var, xb8Var, (byte) 0);
                            b33Var.k0(objP7);
                        }
                        kz7.p(hl3VarA3, strI6, null, false, 0L, null, null, false, (f13) objP7, b33Var, 0, 508);
                        b33Var.q(false);
                        break;
                    }
                } else {
                    b33Var3.V();
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ av(boolean z, boolean z2, uv uvVar, Context context, b66 b66Var, bj1 bj1Var, List list, boolean z3) {
        this.Y = z;
        this.Z = z2;
        this.i0 = uvVar;
        this.j0 = context;
        this.k0 = b66Var;
        this.l0 = bj1Var;
        this.m0 = list;
        this.h0 = z3;
    }
}
