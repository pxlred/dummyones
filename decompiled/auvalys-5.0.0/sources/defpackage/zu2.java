package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zu2 implements xu2 {
    public final rg a;
    public final rg b;
    public final tu2 d;
    public fq5 f;
    public sv2 h;
    public final sv2 c = new sv2(2, null, 14);
    public final yu2 e = new yu2(this);
    public final lq5 g = new lq5(1);

    public zu2(rg rgVar, rg rgVar2) {
        this.a = rgVar;
        this.b = rgVar2;
        this.d = new tu2(this, rgVar2);
    }

    public final boolean b(boolean z) {
        go0 go0Var;
        if (g() != null) {
            sv2 sv2VarG = g();
            j(null);
            if (sv2VarG != null) {
                ov2 ov2Var = ov2.X;
                ov2 ov2Var2 = ov2.Z;
                sv2VarG.s1(ov2Var, ov2Var2);
                if (!sv2VarG.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var = sv2VarG.X.i0;
                p74 p74VarA0 = eh9.A0(sv2VarG);
                while (p74VarA0 != null) {
                    if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                        while (kl5Var != null) {
                            if ((kl5Var.Z & 1024) != 0) {
                                kl5 kl5VarT0 = kl5Var;
                                dr5 dr5Var = null;
                                while (kl5VarT0 != null) {
                                    if (kl5VarT0 instanceof sv2) {
                                        ((sv2) kl5VarT0).s1(ov2.Y, ov2Var2);
                                    } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                        int i = 0;
                                        for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                            if ((kl5Var2.Z & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    kl5VarT0 = kl5Var2;
                                                } else {
                                                    if (dr5Var == null) {
                                                        dr5Var = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT0 != null) {
                                                        dr5Var.b(kl5VarT0);
                                                        kl5VarT0 = null;
                                                    }
                                                    dr5Var.b(kl5Var2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    kl5VarT0 = eh9.t0(dr5Var);
                                }
                            }
                            kl5Var = kl5Var.i0;
                        }
                    }
                    p74VarA0 = p74VarA0.u();
                    kl5Var = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
                }
            }
        }
        return true;
    }

    public final boolean c(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = q42.L(this.c, i).ordinal()) == 0) {
            b(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                k91.d();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            d();
        }
        return z3;
    }

    public final void d() {
        rg rgVar = this.a;
        if (rgVar.isFocused() || rgVar.hasFocus()) {
            rgVar.clearFocus();
        } else if (rgVar.hasFocus()) {
            View viewFindFocus = rgVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            rgVar.clearFocus();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Type inference failed for: r0v20, types: [dr5] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [dr5] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [kl5] */
    /* JADX WARN: Type inference failed for: r12v25, types: [kl5] */
    /* JADX WARN: Type inference failed for: r12v29, types: [kl5] */
    /* JADX WARN: Type inference failed for: r12v30, types: [kl5] */
    /* JADX WARN: Type inference failed for: r12v34, types: [kl5] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43, types: [kl5] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [dr5] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [dr5] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(KeyEvent keyEvent, f13 f13Var) {
        b02 b02Var;
        kl5 kl5Var;
        go0 go0Var;
        b02 b02Var2;
        go0 go0Var2;
        int size;
        go0 go0Var3;
        boolean z;
        sv2 sv2Var = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                return false;
            }
            if (!k(keyEvent)) {
                return false;
            }
            sv2 sv2VarA = a52.A(sv2Var);
            if (sv2VarA != null) {
                if (!sv2VarA.X.r0) {
                    gq3.b("visitLocalDescendants called on an unattached node");
                }
                kl5 kl5Var2 = sv2VarA.X;
                if ((kl5Var2.h0 & 9216) != 0) {
                    kl5Var = null;
                    for (kl5 kl5Var3 = kl5Var2.j0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                        int i = kl5Var3.Z;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            kl5Var = kl5Var3;
                        }
                    }
                } else {
                    kl5Var = null;
                }
                if (kl5Var == null) {
                }
            } else if (sv2VarA == null) {
                if (!sv2Var.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var4 = sv2Var.X.i0;
                p74 p74VarA0 = eh9.A0(sv2Var);
                loop15: while (true) {
                    if (p74VarA0 == null) {
                        b02Var = null;
                        break;
                    }
                    if ((((kl5) p74VarA0.J0.g).h0 & 8192) != 0) {
                        while (kl5Var4 != null) {
                            if ((kl5Var4.Z & 8192) != 0) {
                                kl5 kl5VarT0 = kl5Var4;
                                dr5 dr5Var = null;
                                while (kl5VarT0 != null) {
                                    if (kl5VarT0 instanceof e54) {
                                        b02Var = kl5VarT0;
                                        break loop15;
                                    }
                                    if ((kl5VarT0.Z & 8192) != 0 && (kl5VarT0 instanceof c02)) {
                                        kl5 kl5Var5 = ((c02) kl5VarT0).t0;
                                        int i2 = 0;
                                        kl5VarT0 = kl5VarT0;
                                        dr5Var = dr5Var;
                                        while (kl5Var5 != null) {
                                            if ((kl5Var5.Z & 8192) != 0) {
                                                i2++;
                                                dr5Var = dr5Var;
                                                if (i2 == 1) {
                                                    kl5VarT0 = kl5Var5;
                                                } else {
                                                    if (dr5Var == null) {
                                                        dr5Var = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT0 != null) {
                                                        dr5Var.b(kl5VarT0);
                                                        kl5VarT0 = null;
                                                    }
                                                    dr5Var.b(kl5Var5);
                                                }
                                            }
                                            kl5Var5 = kl5Var5.j0;
                                            kl5VarT0 = kl5VarT0;
                                            dr5Var = dr5Var;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    kl5VarT0 = eh9.t0(dr5Var);
                                }
                            }
                            kl5Var4 = kl5Var4.i0;
                        }
                    }
                    p74VarA0 = p74VarA0.u();
                    kl5Var4 = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
                }
                b02 b02Var3 = (e54) b02Var;
                kl5Var = b02Var3 != null ? ((kl5) b02Var3).X : null;
            } else {
                if (!sv2VarA.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var6 = sv2VarA.X;
                p74 p74VarA02 = eh9.A0(sv2VarA);
                loop11: while (true) {
                    if (p74VarA02 == null) {
                        b02Var2 = null;
                        break;
                    }
                    if ((((kl5) p74VarA02.J0.g).h0 & 8192) != 0) {
                        while (kl5Var6 != null) {
                            if ((kl5Var6.Z & 8192) != 0) {
                                dr5 dr5Var2 = null;
                                kl5 kl5VarT02 = kl5Var6;
                                while (kl5VarT02 != null) {
                                    if (kl5VarT02 instanceof e54) {
                                        b02Var2 = kl5VarT02;
                                        break loop11;
                                    }
                                    if ((kl5VarT02.Z & 8192) != 0 && (kl5VarT02 instanceof c02)) {
                                        kl5 kl5Var7 = ((c02) kl5VarT02).t0;
                                        int i3 = 0;
                                        kl5VarT02 = kl5VarT02;
                                        dr5Var2 = dr5Var2;
                                        while (kl5Var7 != null) {
                                            if ((kl5Var7.Z & 8192) != 0) {
                                                i3++;
                                                dr5Var2 = dr5Var2;
                                                if (i3 == 1) {
                                                    kl5VarT02 = kl5Var7;
                                                } else {
                                                    if (dr5Var2 == null) {
                                                        dr5Var2 = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT02 != null) {
                                                        dr5Var2.b(kl5VarT02);
                                                        kl5VarT02 = null;
                                                    }
                                                    dr5Var2.b(kl5Var7);
                                                }
                                            }
                                            kl5Var7 = kl5Var7.j0;
                                            kl5VarT02 = kl5VarT02;
                                            dr5Var2 = dr5Var2;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    kl5VarT02 = eh9.t0(dr5Var2);
                                }
                            }
                            kl5Var6 = kl5Var6.i0;
                        }
                    }
                    p74VarA02 = p74VarA02.u();
                    kl5Var6 = (p74VarA02 == null || (go0Var2 = p74VarA02.J0) == null) ? null : (wx8) go0Var2.f;
                }
                b02 b02Var4 = (e54) b02Var2;
                if (b02Var4 != null) {
                    kl5Var = ((kl5) b02Var4).X;
                }
            }
            if (kl5Var != null) {
                if (!kl5Var.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var8 = kl5Var.X.i0;
                p74 p74VarA03 = eh9.A0(kl5Var);
                ArrayList arrayList = null;
                while (p74VarA03 != null) {
                    if ((((kl5) p74VarA03.J0.g).h0 & 8192) != 0) {
                        while (kl5Var8 != null) {
                            if ((kl5Var8.Z & 8192) != 0) {
                                kl5 kl5VarT03 = kl5Var8;
                                dr5 dr5Var3 = null;
                                while (kl5VarT03 != null) {
                                    if (kl5VarT03 instanceof e54) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(kl5VarT03);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (kl5VarT03.Z & 8192) != 0 && (kl5VarT03 instanceof c02)) {
                                        int i4 = 0;
                                        for (kl5 kl5Var9 = ((c02) kl5VarT03).t0; kl5Var9 != null; kl5Var9 = kl5Var9.j0) {
                                            if ((kl5Var9.Z & 8192) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    kl5VarT03 = kl5Var9;
                                                } else {
                                                    if (dr5Var3 == null) {
                                                        dr5Var3 = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT03 != null) {
                                                        dr5Var3.b(kl5VarT03);
                                                        kl5VarT03 = null;
                                                    }
                                                    dr5Var3.b(kl5Var9);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    kl5VarT03 = eh9.t0(dr5Var3);
                                }
                            }
                            kl5Var8 = kl5Var8.i0;
                        }
                    }
                    p74VarA03 = p74VarA03.u();
                    kl5Var8 = (p74VarA03 == null || (go0Var3 = p74VarA03.J0) == null) ? null : (wx8) go0Var3.f;
                }
                if (arrayList != null && arrayList.size() - 1 >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (((e54) arrayList.get(size)).z(keyEvent)) {
                            return true;
                        }
                        if (i5 < 0) {
                            break;
                        }
                        size = i5;
                    }
                }
                c02 c02VarT0 = kl5Var.X;
                ?? dr5Var4 = 0;
                while (c02VarT0 != 0) {
                    if (c02VarT0 instanceof e54) {
                        if (((e54) c02VarT0).z(keyEvent)) {
                            return true;
                        }
                    } else if ((c02VarT0.Z & 8192) != 0 && (c02VarT0 instanceof c02)) {
                        kl5 kl5Var10 = c02VarT0.t0;
                        int i6 = 0;
                        dr5Var4 = dr5Var4;
                        c02VarT0 = c02VarT0;
                        while (kl5Var10 != null) {
                            if ((kl5Var10.Z & 8192) != 0) {
                                i6++;
                                dr5Var4 = dr5Var4;
                                if (i6 == 1) {
                                    c02VarT0 = kl5Var10;
                                } else {
                                    if (dr5Var4 == 0) {
                                        dr5Var4 = new dr5(new kl5[16]);
                                    }
                                    if (c02VarT0 != 0) {
                                        dr5Var4.b(c02VarT0);
                                        c02VarT0 = 0;
                                    }
                                    dr5Var4.b(kl5Var10);
                                }
                            }
                            kl5Var10 = kl5Var10.j0;
                            dr5Var4 = dr5Var4;
                            c02VarT0 = c02VarT0;
                        }
                        if (i6 == 1) {
                        }
                    }
                    c02VarT0 = eh9.t0(dr5Var4);
                }
                if (((Boolean) f13Var.a()).booleanValue()) {
                    return true;
                }
                c02 c02VarT02 = kl5Var.X;
                ?? dr5Var5 = 0;
                while (c02VarT02 != 0) {
                    if (c02VarT02 instanceof e54) {
                        if (((e54) c02VarT02).S(keyEvent)) {
                            return true;
                        }
                    } else if ((c02VarT02.Z & 8192) != 0 && (c02VarT02 instanceof c02)) {
                        kl5 kl5Var11 = c02VarT02.t0;
                        int i7 = 0;
                        c02VarT02 = c02VarT02;
                        dr5Var5 = dr5Var5;
                        while (kl5Var11 != null) {
                            if ((kl5Var11.Z & 8192) != 0) {
                                i7++;
                                dr5Var5 = dr5Var5;
                                if (i7 == 1) {
                                    c02VarT02 = kl5Var11;
                                } else {
                                    if (dr5Var5 == 0) {
                                        dr5Var5 = new dr5(new kl5[16]);
                                    }
                                    if (c02VarT02 != 0) {
                                        dr5Var5.b(c02VarT02);
                                        c02VarT02 = 0;
                                    }
                                    dr5Var5.b(kl5Var11);
                                }
                            }
                            kl5Var11 = kl5Var11.j0;
                            c02VarT02 = c02VarT02;
                            dr5Var5 = dr5Var5;
                        }
                        if (i7 == 1) {
                        }
                    }
                    c02VarT02 = eh9.t0(dr5Var5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        if (((e54) arrayList.get(i8)).S(keyEvent)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:231:0x011f, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean f(int i, qc7 qc7Var, h13 h13Var) {
        boolean zI;
        sv2 sv2Var;
        go0 go0Var;
        sv2 sv2Var2 = this.c;
        sv2 sv2VarA = a52.A(sv2Var2);
        int i2 = 4;
        rg rgVar = this.b;
        boolean zBooleanValue = false;
        if (sv2VarA != null) {
            y64 layoutDirection = rgVar.getLayoutDirection();
            gv2 gv2VarT1 = sv2VarA.t1();
            kv2 kv2Var = gv2VarT1.h;
            kv2 kv2Var2 = gv2VarT1.i;
            if (i == 1) {
                kv2Var = gv2VarT1.b;
            } else if (i == 2) {
                kv2Var = gv2VarT1.c;
            } else if (i == 5) {
                kv2Var = gv2VarT1.d;
            } else if (i == 6) {
                kv2Var = gv2VarT1.e;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        k91.d();
                        return null;
                    }
                    kv2Var = kv2Var2;
                }
                if (kv2Var == kv2.b) {
                    kv2Var = null;
                }
                if (kv2Var == null) {
                    kv2Var = gv2VarT1.f;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    kv2Var = kv2Var2;
                } else if (iOrdinal2 != 1) {
                    k91.d();
                    return null;
                }
                if (kv2Var == kv2.b) {
                    kv2Var = null;
                }
                if (kv2Var == null) {
                    kv2Var = gv2VarT1.g;
                }
            } else {
                if (i != 7 && i != 8) {
                    qi0.p("invalid FocusDirection");
                    return null;
                }
                at0 at0Var = new at0(i);
                zu2 zu2Var = (zu2) ((rg) eh9.B0(sv2VarA)).getFocusOwner();
                sv2 sv2VarG = zu2Var.g();
                if (i == 7) {
                    gv2VarT1.j.b(at0Var);
                } else {
                    gv2VarT1.k.b(at0Var);
                }
                kv2Var = at0Var.b ? kv2.c : sv2VarG != zu2Var.g() ? kv2.d : kv2.b;
            }
            kv2 kv2Var3 = kv2.c;
            if (!tt3.o0(kv2Var, kv2Var3)) {
                if (tt3.o0(kv2Var, kv2.d)) {
                    sv2 sv2VarA2 = a52.A(sv2Var2);
                    if (sv2VarA2 != null) {
                        return (Boolean) h13Var.b(sv2VarA2);
                    }
                } else {
                    kv2 kv2Var4 = kv2.b;
                    if (!tt3.o0(kv2Var, kv2Var4)) {
                        if (kv2Var == kv2Var4) {
                            qi0.p("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (kv2Var == kv2Var3) {
                            qi0.p("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        dr5 dr5Var = kv2Var.a;
                        int i3 = dr5Var.Z;
                        if (i3 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = dr5Var.X;
                            boolean z = false;
                            for (int i4 = 0; i4 < i3; i4++) {
                                b02 b02Var = (mv2) objArr[i4];
                                if (!((kl5) b02Var).X.r0) {
                                    gq3.b("visitChildren called on an unattached node");
                                }
                                dr5 dr5Var2 = new dr5(new kl5[16]);
                                kl5 kl5Var = ((kl5) b02Var).X;
                                kl5 kl5Var2 = kl5Var.j0;
                                if (kl5Var2 == null) {
                                    eh9.N(dr5Var2, kl5Var);
                                } else {
                                    dr5Var2.b(kl5Var2);
                                }
                                while (true) {
                                    int i5 = dr5Var2.Z;
                                    if (i5 != 0) {
                                        kl5 kl5VarT0 = (kl5) dr5Var2.k(i5 - 1);
                                        if ((kl5VarT0.h0 & 1024) == 0) {
                                            eh9.N(dr5Var2, kl5VarT0);
                                        } else {
                                            while (true) {
                                                if (kl5VarT0 == null) {
                                                    break;
                                                }
                                                if ((kl5VarT0.Z & 1024) != 0) {
                                                    dr5 dr5Var3 = null;
                                                    while (kl5VarT0 != null) {
                                                        if (kl5VarT0 instanceof sv2) {
                                                            if (((Boolean) h13Var.b((sv2) kl5VarT0)).booleanValue()) {
                                                                z = true;
                                                                break;
                                                            }
                                                        } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                                            int i6 = 0;
                                                            for (kl5 kl5Var3 = ((c02) kl5VarT0).t0; kl5Var3 != null; kl5Var3 = kl5Var3.j0) {
                                                                if ((kl5Var3.Z & 1024) != 0) {
                                                                    i6++;
                                                                    if (i6 == 1) {
                                                                        kl5VarT0 = kl5Var3;
                                                                    } else {
                                                                        if (dr5Var3 == null) {
                                                                            dr5Var3 = new dr5(new kl5[16]);
                                                                        }
                                                                        if (kl5VarT0 != null) {
                                                                            dr5Var3.b(kl5VarT0);
                                                                            kl5VarT0 = null;
                                                                        }
                                                                        dr5Var3.b(kl5Var3);
                                                                    }
                                                                }
                                                            }
                                                            if (i6 == 1) {
                                                            }
                                                        }
                                                        kl5VarT0 = eh9.t0(dr5Var3);
                                                    }
                                                } else {
                                                    kl5VarT0 = kl5VarT0.j0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        sv2VarA = null;
        y64 layoutDirection2 = rgVar.getLayoutDirection();
        s4 s4Var = new s4(sv2VarA, this, h13Var);
        if (i == 1 || i == 2) {
            if (i == 1) {
                zI = w22.s(sv2Var2, s4Var);
            } else {
                if (i != 2) {
                    qi0.p("This function should only be used for 1-D focus search");
                    return null;
                }
                zI = w22.i(sv2Var2, s4Var);
            }
            return Boolean.valueOf(zI);
        }
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return op8.t(i, s4Var, sv2Var2, qc7Var);
        }
        if (i == 7) {
            int iOrdinal3 = layoutDirection2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    k91.d();
                    return null;
                }
                i2 = 3;
            }
            sv2 sv2VarA3 = a52.A(sv2Var2);
            if (sv2VarA3 != null) {
                return op8.t(i2, s4Var, sv2VarA3, qc7Var);
            }
            return null;
        }
        if (i != 8) {
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(du2.a(i)).toString());
        }
        sv2 sv2VarA4 = a52.A(sv2Var2);
        if (sv2VarA4 == null) {
            sv2Var = null;
        } else {
            if (!sv2VarA4.X.r0) {
                gq3.b("visitAncestors called on an unattached node");
            }
            kl5 kl5Var4 = sv2VarA4.X.i0;
            p74 p74VarA0 = eh9.A0(sv2VarA4);
            loop5: while (p74VarA0 != null) {
                if ((((kl5) p74VarA0.J0.g).h0 & 1024) != 0) {
                    while (kl5Var4 != null) {
                        if ((kl5Var4.Z & 1024) != 0) {
                            kl5 kl5VarT02 = kl5Var4;
                            dr5 dr5Var4 = null;
                            while (kl5VarT02 != null) {
                                if (kl5VarT02 instanceof sv2) {
                                    sv2 sv2Var3 = (sv2) kl5VarT02;
                                    if (sv2Var3.t1().a) {
                                        sv2Var = sv2Var3;
                                        break loop5;
                                    }
                                } else if ((kl5VarT02.Z & 1024) != 0 && (kl5VarT02 instanceof c02)) {
                                    int i7 = 0;
                                    for (kl5 kl5Var5 = ((c02) kl5VarT02).t0; kl5Var5 != null; kl5Var5 = kl5Var5.j0) {
                                        if ((kl5Var5.Z & 1024) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                kl5VarT02 = kl5Var5;
                                            } else {
                                                if (dr5Var4 == null) {
                                                    dr5Var4 = new dr5(new kl5[16]);
                                                }
                                                if (kl5VarT02 != null) {
                                                    dr5Var4.b(kl5VarT02);
                                                    kl5VarT02 = null;
                                                }
                                                dr5Var4.b(kl5Var5);
                                            }
                                        }
                                    }
                                    if (i7 != 1) {
                                        kl5VarT02 = eh9.t0(dr5Var4);
                                    }
                                }
                                kl5VarT02 = eh9.t0(dr5Var4);
                            }
                        }
                        kl5Var4 = kl5Var4.i0;
                    }
                }
                p74VarA0 = p74VarA0.u();
                kl5Var4 = (p74VarA0 == null || (go0Var = p74VarA0.J0) == null) ? null : (wx8) go0Var.f;
            }
            sv2Var = null;
        }
        if (sv2Var != null && sv2Var != sv2Var2) {
            zBooleanValue = ((Boolean) s4Var.b(sv2Var)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final sv2 g() {
        sv2 sv2Var = this.h;
        if (sv2Var == null || !sv2Var.r0) {
            return null;
        }
        return sv2Var;
    }

    public final boolean h(int i, boolean z) {
        sv2 sv2VarG = g();
        rg rgVar = this.a;
        if (sv2VarG == null || !sv2VarG.s0 || !rgVar.t(i)) {
            ad7 ad7Var = new ad7();
            ad7Var.X = Boolean.FALSE;
            sv2 sv2VarG2 = g();
            byte b = 5;
            Boolean boolF = f(i, rgVar.getEmbeddedViewFocusRect(), new oc(ad7Var, i, b));
            if (!tt3.o0(boolF, Boolean.TRUE) || sv2VarG2 == g()) {
                if (boolF != null && ad7Var.X != null) {
                    if (!boolF.booleanValue() || !((Boolean) ad7Var.X).booleanValue()) {
                        if ((i == 1 || i == 2) && z && c(i, false, false)) {
                            Boolean boolF2 = f(i, null, new hg(i, b));
                            if (boolF2 != null ? boolF2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean i(int i) {
        if (!c(i, false, false)) {
            return false;
        }
        Boolean boolF = f(i, null, new hg(i, (byte) 4));
        boolean zBooleanValue = boolF != null ? boolF.booleanValue() : false;
        if (!zBooleanValue) {
            d();
        }
        return zBooleanValue;
    }

    public final void j(sv2 sv2Var) {
        sv2 sv2Var2 = this.h;
        this.h = sv2Var;
        lq5 lq5Var = this.g;
        Object[] objArr = lq5Var.a;
        int i = lq5Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((uu2) objArr[i2]).a(sv2Var2, sv2Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0099, code lost:
    
        r33 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a3, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == r33) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a5, code lost:
    
        r0 = r4.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if (r4.e != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bc, code lost:
    
        if (((r4.a[r0 >> 3] >> ((r0 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00be, code lost:
    
        r37 = true;
        r40 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00c4, code lost:
    
        r0 = r4.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c6, code lost:
    
        if (r0 <= 8) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d7, code lost:
    
        if (java.lang.Long.compareUnsigned(r4.d * 32, r0 * 25) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d9, code lost:
    
        r0 = r4.a;
        r6 = r4.c;
        r12 = r4.b;
        r13 = (r6 + 7) >> 3;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e5, code lost:
    
        if (r14 >= r13) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e7, code lost:
    
        r8 = r0[r14] & (-9187201950435737472L);
        r0[r14] = ((~r8) + (r8 >>> 7)) & (-72340172838076674L);
        r14 = r14 + 1;
        r5 = r5;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0102, code lost:
    
        r15 = r5;
        r16 = r6;
        r40 = 128;
        r5 = defpackage.rt.O0(r0);
        r6 = r5 - 1;
        r13 = 72057594037927935L;
        r0[r6] = (r0[r6] & 72057594037927935L) | (-72057594037927936L);
        r0[r5] = r0[0];
        r5 = r16;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0123, code lost:
    
        if (r6 == r5) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0125, code lost:
    
        r8 = r6 >> 3;
        r9 = (r6 & 7) << 3;
        r16 = (r0[r8] >> r9) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0133, code lost:
    
        if (r16 != 128) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0135, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x013a, code lost:
    
        if (r16 == 254) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x013d, code lost:
    
        r16 = java.lang.Long.hashCode(r12[r6]) * r28;
        r17 = r13;
        r13 = (r16 ^ (r16 << 16)) >>> 7;
        r14 = r4.b(r13);
        r13 = r13 & r5;
        r29 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0161, code lost:
    
        if ((((r14 - r13) & r5) / 8) != (((r6 - r13) & r5) / 8)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0163, code lost:
    
        r37 = r7;
        r0[r8] = ((~(255 << r9)) & r0[r8]) | ((r16 & 127) << r9);
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0181, code lost:
    
        r13 = r17;
        r15 = r29;
        r7 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0188, code lost:
    
        r37 = r7;
        r7 = r14 >> 3;
        r26 = r0[r7];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x019a, code lost:
    
        if (((r26 >> r8) & 255) != 128) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019c, code lost:
    
        r15 = r5;
        r35 = r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & 127) << r8);
        r0[r8] = (r0[r8] & (~(255 << r9))) | (128 << r9);
        r12[r14] = r12[r35];
        r12[r35] = r33;
        r6 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c3, code lost:
    
        r15 = r5;
        r35 = r6;
        r0[r7] = (r26 & (~(255 << r8))) | ((r16 & 127) << r8);
        r5 = r12[r14];
        r12[r14] = r12[r35];
        r12[r35] = r5;
        r6 = r35 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01df, code lost:
    
        r0[r0.length - 1] = (r0[0] & r17) | Long.MIN_VALUE;
        r6 = r6 + 1;
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01ee, code lost:
    
        r37 = r7;
        r4.e = defpackage.jp7.a(r4.c) - r4.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01fd, code lost:
    
        r37 = true;
        r40 = 128;
        r0 = defpackage.jp7.b(r4.c);
        r5 = r4.a;
        r6 = r4.b;
        r7 = r4.c;
        r4.c(r0);
        r0 = r4.a;
        r8 = r4.b;
        r9 = r4.c;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0218, code lost:
    
        if (r12 >= r7) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0227, code lost:
    
        if (((r5[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= 128) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0229, code lost:
    
        r13 = r6[r12];
        r15 = java.lang.Long.hashCode(r13) * r28;
        r15 = r15 ^ (r15 << 16);
        r16 = r0;
        r0 = r4.b(r15 >>> 7);
        r17 = r5;
        r18 = r6;
        r5 = r15 & 127;
        r15 = r0 >> 3;
        r19 = (r0 & 7) << 3;
        r5 = (r16[r15] & (~(255 << r19))) | (r5 << r19);
        r16[r15] = r5;
        r16[(((r0 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r0] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0267, code lost:
    
        r16 = r0;
        r17 = r5;
        r18 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x026d, code lost:
    
        r12 = r12 + 1;
        r0 = r16;
        r5 = r17;
        r6 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0276, code lost:
    
        r0 = r4.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x027a, code lost:
    
        r14 = r0;
        r4.d++;
        r0 = r4.e;
        r3 = r4.a;
        r5 = r14 >> 3;
        r6 = r3[r5];
        r8 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0293, code lost:
    
        if (((r6 >> r8) & 255) != r40) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0295, code lost:
    
        r21 = r37 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0297, code lost:
    
        r4.e = r0 - r21;
        r0 = r4.c;
        r6 = (r6 & (~(255 << r8))) | (r10 << r8);
        r3[r5] = r6;
        r3[(((r14 - 7) & r0) + (r0 & 7)) >> 3] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x033f, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0341, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        long j;
        boolean z;
        int iNumberOfTrailingZeros2;
        long jY = i52.y(keyEvent);
        int iD = i52.D(keyEvent);
        int i = -862048943;
        long j2 = 0;
        char c = '\b';
        int i2 = 0;
        boolean z2 = true;
        if (iD == 2) {
            fq5 fq5Var = this.f;
            if (fq5Var == null) {
                fq5Var = new fq5(3);
                this.f = fq5Var;
            }
            fq5 fq5Var2 = fq5Var;
            int iHashCode = Long.hashCode(jY) * (-862048943);
            int i3 = iHashCode ^ (iHashCode << 16);
            int i4 = i3 >>> 7;
            int i5 = i3 & 127;
            int i6 = fq5Var2.c;
            int i7 = i4 & i6;
            int i8 = 0;
            loop0: while (true) {
                long[] jArr = fq5Var2.a;
                int i9 = i7 >> 3;
                int i10 = (i7 & 7) << 3;
                long j3 = (jArr[i9] >>> i10) | ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63));
                int i11 = i;
                long j4 = i5;
                long j5 = j3 ^ (j4 * 72340172838076673L);
                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                while (true) {
                    if (j6 == j2) {
                        break;
                    }
                    iNumberOfTrailingZeros2 = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                    long j7 = j2;
                    if (fq5Var2.b[iNumberOfTrailingZeros2] == jY) {
                        z = true;
                        break loop0;
                    }
                    j6 &= j6 - 1;
                    j2 = j7;
                }
                i8 += 8;
                i7 = (i7 + i8) & i6;
                i = i11;
                j2 = j;
            }
            fq5Var2.b[iNumberOfTrailingZeros2] = jY;
            return z;
        }
        if (iD != 1) {
            return true;
        }
        fq5 fq5Var3 = this.f;
        if (fq5Var3 == null || !fq5Var3.a(jY)) {
            return false;
        }
        fq5 fq5Var4 = this.f;
        if (fq5Var4 != null) {
            int iHashCode2 = Long.hashCode(jY) * (-862048943);
            int i12 = iHashCode2 ^ (iHashCode2 << 16);
            int i13 = i12 & 127;
            int i14 = fq5Var4.c;
            int i15 = i12 >>> 7;
            loop5: while (true) {
                int i16 = i15 & i14;
                long[] jArr2 = fq5Var4.a;
                int i17 = i16 >> 3;
                int i18 = (i16 & 7) << 3;
                long j8 = ((jArr2[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr2[i17] >>> i18);
                long j9 = (i13 * 72340172838076673L) ^ j8;
                long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j10 == 0) {
                        break;
                    }
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i16) & i14;
                    if (fq5Var4.b[iNumberOfTrailingZeros] == jY) {
                        break loop5;
                    }
                    j10 &= j10 - 1;
                }
                i2 += 8;
                i15 = i16 + i2;
            }
            if (iNumberOfTrailingZeros >= 0) {
                fq5Var4.d--;
                long[] jArr3 = fq5Var4.a;
                int i19 = fq5Var4.c;
                int i20 = iNumberOfTrailingZeros >> 3;
                int i21 = (iNumberOfTrailingZeros & 7) << 3;
                long j11 = (jArr3[i20] & (~(255 << i21))) | (254 << i21);
                jArr3[i20] = j11;
                jArr3[(((iNumberOfTrailingZeros - 7) & i19) + (i19 & 7)) >> 3] = j11;
                return true;
            }
        }
        return true;
    }
}
