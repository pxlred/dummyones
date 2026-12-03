package defpackage;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class r24 implements b93, w95, hm9, fn2, xv5, gy5, yl1, pe6 {
    public final /* synthetic */ byte X;

    public /* synthetic */ r24(byte b) {
        this.X = b;
    }

    public static boolean A() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static ArrayList o(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((wz6) obj) != wz6.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((wz6) obj2).X);
        }
        return arrayList2;
    }

    public static byte[] p(List list) {
        tf0 tf0Var = new tf0();
        ArrayList arrayListO = o(list);
        int size = arrayListO.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListO.get(i);
            i++;
            String str = (String) obj;
            tf0Var.n0(str.length());
            tf0Var.E0(str);
        }
        return tf0Var.E(tf0Var.Y);
    }

    public static Typeface s(String str, ax2 ax2Var, int i) {
        if (i == 0 && tt3.o0(ax2Var, ax2.i0) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && tt3.o0(ax2Var, ax2.l0) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), ax2Var.X, i == 1);
    }

    public static Typeface u(String str, ax2 ax2Var, int i) {
        if (i == 0 && tt3.o0(ax2Var, ax2.i0) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iP = st3.p(i, ax2Var);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iP) : Typeface.create(str, iP);
    }

    public static v86 x(String str) {
        str.getClass();
        ci0 ci0Var = c.a;
        tf0 tf0Var = new tf0();
        tf0Var.E0(str);
        return c.d(tf0Var, false);
    }

    public static v86 y(File file) {
        String str = v86.Y;
        String string = file.toString();
        string.getClass();
        return x(string);
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0273, code lost:
    
        if (defpackage.q42.u(r22.getKeyCode() << 32, 231928233984L) != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x03c1, code lost:
    
        if (defpackage.q42.u(r11, -4294967334654705664L) == false) goto L315;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c0, code lost:
    
        if (r10 == 10) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a54 B(KeyEvent keyEvent) {
        a54 a54Var;
        int i;
        byte b = this.X;
        a54 a54Var2 = a54.X0;
        a54 a54Var3 = a54.z0;
        switch (b) {
            case 1:
                int iD = n62.D(keyEvent);
                a54 a54Var4 = a54.a1;
                if (iD != 10) {
                    a54 a54Var5 = a54.w0;
                    a54 a54Var6 = a54.y0;
                    a54 a54Var7 = a54.x0;
                    if (iD == 2) {
                        long keyCode = keyEvent.getKeyCode() << 32;
                        if (!q42.u(keyCode, 133143986176L) && !q42.u(keyCode, 532575944704L) && !q42.u(keyCode, -4294967334654705664L)) {
                            if (!q42.u(keyCode, 214748364800L)) {
                                if (!q42.u(keyCode, 223338299392L)) {
                                    if (q42.u(keyCode, 124554051584L)) {
                                        return a54.F0;
                                    }
                                    if (!q42.u(keyCode, 227633266688L)) {
                                        if (q42.u(keyCode, 231928233984L)) {
                                            return a54.Z0;
                                        }
                                        return null;
                                    }
                                    return a54Var4;
                                }
                                return a54Var6;
                            }
                            return a54Var7;
                        }
                        return a54Var5;
                    }
                    if (iD == 8) {
                        long keyCode2 = keyEvent.getKeyCode() << 32;
                        if (q42.u(keyCode2, 90194313216L) || q42.u(keyCode2, -4294967308884901888L)) {
                            return a54.G0;
                        }
                        if (q42.u(keyCode2, 94489280512L) || q42.u(keyCode2, -4294967313179869184L)) {
                            return a54.H0;
                        }
                        if (q42.u(keyCode2, 81604378624L) || q42.u(keyCode2, -4294967300294967296L)) {
                            return a54.I0;
                        }
                        if (q42.u(keyCode2, 85899345920L) || q42.u(keyCode2, -4294967304589934592L)) {
                            return a54.J0;
                        }
                        if (q42.u(keyCode2, 395136991232L) || q42.u(keyCode2, -4294967326064771072L)) {
                            return a54.K0;
                        }
                        if (q42.u(keyCode2, 399431958528L) || q42.u(keyCode2, -4294967330359738368L)) {
                            return a54.L0;
                        }
                        if (q42.u(keyCode2, 523986010112L) || q42.u(keyCode2, -4294967317474836480L)) {
                            return a54.S0;
                        }
                        if (q42.u(keyCode2, 528280977408L) || q42.u(keyCode2, -4294967321769803776L)) {
                            return a54.T0;
                        }
                        if (!q42.u(keyCode2, 532575944704L)) {
                            break;
                        }
                        return a54Var7;
                    }
                    if (iD == 0) {
                        long keyCode3 = keyEvent.getKeyCode() << 32;
                        if (q42.u(keyCode3, 90194313216L) || q42.u(keyCode3, -4294967308884901888L)) {
                            return a54.Y;
                        }
                        if (q42.u(keyCode3, 94489280512L) || q42.u(keyCode3, -4294967313179869184L)) {
                            return a54.Z;
                        }
                        if (q42.u(keyCode3, 81604378624L) || q42.u(keyCode3, -4294967300294967296L)) {
                            return a54.p0;
                        }
                        if (q42.u(keyCode3, 85899345920L) || q42.u(keyCode3, -4294967304589934592L)) {
                            return a54.q0;
                        }
                        if (q42.u(keyCode3, 98784247808L)) {
                            return a54.r0;
                        }
                        if (q42.u(keyCode3, 395136991232L) || q42.u(keyCode3, -4294967326064771072L)) {
                            return a54.s0;
                        }
                        if (q42.u(keyCode3, 399431958528L) || q42.u(keyCode3, -4294967330359738368L)) {
                            return a54.t0;
                        }
                        if (q42.u(keyCode3, 523986010112L) || q42.u(keyCode3, -4294967317474836480L)) {
                            return a54.l0;
                        }
                        if (q42.u(keyCode3, 528280977408L) || q42.u(keyCode3, -4294967321769803776L)) {
                            return a54.m0;
                        }
                        if (q42.u(keyCode3, 283467841536L) || q42.u(keyCode3, 687194767360L)) {
                            return a54Var2;
                        }
                        if (q42.u(keyCode3, 287762808832L)) {
                            return a54Var3;
                        }
                        if (q42.u(keyCode3, 481036337152L)) {
                            return a54.A0;
                        }
                        if (!q42.u(keyCode3, 1198295875584L)) {
                            if (!q42.u(keyCode3, 1189705940992L)) {
                                if (!q42.u(keyCode3, 1194000908288L)) {
                                    if (q42.u(keyCode3, 261993005056L)) {
                                        return a54.Y0;
                                    }
                                }
                                return a54Var5;
                            }
                            return a54Var6;
                        }
                        return a54Var7;
                    }
                    return null;
                }
                break;
                break;
            default:
                int iD2 = n62.D(keyEvent);
                if (iD2 == 9) {
                    long keyCode4 = keyEvent.getKeyCode() << 32;
                    a54Var = q42.u(keyCode4, 90194313216L) ? a54.U0 : q42.u(keyCode4, 94489280512L) ? a54.V0 : q42.u(keyCode4, 81604378624L) ? a54.M0 : q42.u(keyCode4, 85899345920L) ? a54.N0 : null;
                } else if (iD2 == 1) {
                    long keyCode5 = keyEvent.getKeyCode() << 32;
                    if (q42.u(keyCode5, 90194313216L)) {
                        a54Var = a54.n0;
                    } else if (q42.u(keyCode5, 94489280512L)) {
                        a54Var = a54.o0;
                    } else if (q42.u(keyCode5, 81604378624L)) {
                        a54Var = a54.u0;
                    } else if (q42.u(keyCode5, 85899345920L)) {
                        a54Var = a54.v0;
                    } else if (q42.u(keyCode5, 287762808832L)) {
                        a54Var = a54.D0;
                    }
                }
                if (a54Var != null) {
                    return a54Var;
                }
                or1 or1Var = r55.m;
                int iD3 = n62.D(keyEvent);
                long keyCode6 = keyEvent.getKeyCode() << 32;
                if (q42.u(keyCode6, 287762808832L)) {
                    if (iD3 == 0 || iD3 == 8 || iD3 == 12) {
                        a54Var2 = a54Var3;
                    } else {
                        if (iD3 != 2) {
                            i = 10;
                            break;
                        }
                        a54Var2 = a54.B0;
                    }
                    i = 10;
                } else {
                    if (!q42.u(keyCode6, 283467841536L) && !q42.u(keyCode6, 687194767360L)) {
                        a54Var2 = null;
                    } else if (iD3 != 0 && iD3 != 8 && iD3 != 2) {
                        i = 10;
                        if (iD3 != 10) {
                            a54Var2 = null;
                        }
                    }
                    i = 10;
                }
                if (a54Var2 != null) {
                    return a54Var2;
                }
                int iD4 = n62.D(keyEvent);
                if (iD4 == i) {
                    long keyCode7 = keyEvent.getKeyCode() << 32;
                    a54Var3 = (q42.u(keyCode7, 90194313216L) || q42.u(keyCode7, -4294967308884901888L)) ? a54.O0 : (q42.u(keyCode7, 94489280512L) || q42.u(keyCode7, -4294967313179869184L)) ? a54.P0 : (q42.u(keyCode7, 81604378624L) || q42.u(keyCode7, -4294967300294967296L)) ? a54.R0 : (q42.u(keyCode7, 85899345920L) || q42.u(keyCode7, -4294967304589934592L)) ? a54.Q0 : null;
                } else if (iD4 == 2) {
                    long keyCode8 = keyEvent.getKeyCode() << 32;
                    if (q42.u(keyCode8, 90194313216L) || q42.u(keyCode8, -4294967308884901888L)) {
                        a54Var3 = a54.i0;
                    } else if (q42.u(keyCode8, 94489280512L) || q42.u(keyCode8, -4294967313179869184L)) {
                        a54Var3 = a54.h0;
                    } else if (q42.u(keyCode8, 81604378624L) || q42.u(keyCode8, -4294967300294967296L)) {
                        a54Var3 = a54.k0;
                    } else if (q42.u(keyCode8, 85899345920L) || q42.u(keyCode8, -4294967304589934592L)) {
                        a54Var3 = a54.j0;
                    } else if (!q42.u(keyCode8, 154618822656L)) {
                        if (q42.u(keyCode8, 481036337152L)) {
                            a54Var3 = a54.C0;
                        } else if (q42.u(keyCode8, 313532612608L)) {
                            a54Var3 = a54.W0;
                        }
                    }
                } else if (iD4 == 8) {
                    long keyCode9 = keyEvent.getKeyCode() << 32;
                    if (q42.u(keyCode9, 523986010112L) || q42.u(keyCode9, -4294967317474836480L)) {
                        a54Var3 = a54.S0;
                    } else if (q42.u(keyCode9, 528280977408L) || q42.u(keyCode9, -4294967321769803776L)) {
                        a54Var3 = a54.T0;
                    }
                } else if (iD4 == 1 && q42.u(keyEvent.getKeyCode() << 32, 481036337152L)) {
                    a54Var3 = a54.E0;
                }
                return a54Var3 == null ? ((r24) or1Var.Y).B(keyEvent) : a54Var3;
        }
    }

    @Override // defpackage.fn2
    public vc9 E(int i, int i2) {
        return new g32();
    }

    @Override // defpackage.b93
    public boolean a(e68 e68Var) {
        v22 v22Var = e68Var.a;
        if ((v22Var instanceof t22 ? ((t22) v22Var).a : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        v22 v22Var2 = e68Var.b;
        return (v22Var2 instanceof t22 ? ((t22) v22Var2).a : Integer.MAX_VALUE) > 100;
    }

    @Override // defpackage.xv5
    public boolean c(kl5 kl5Var) {
        return false;
    }

    @Override // defpackage.xv5
    public int d() {
        return 8;
    }

    @Override // defpackage.xv5
    public boolean e(kl5 kl5Var) {
        return rr5.W(o42.D(eh9.A0(kl5Var), false));
    }

    @Override // defpackage.xv5
    public void f(p74 p74Var, long j, rb3 rb3Var, int i, boolean z) {
        go0 go0Var = p74Var.J0;
        yv5 yv5Var = (yv5) go0Var.e;
        lj5 lj5Var = yv5.Z0;
        ((yv5) go0Var.e).G1(yv5.f1, yv5Var.x1(j), rb3Var, 1, z);
    }

    @Override // defpackage.nm2
    public mq5 g() {
        return mq5.v();
    }

    @Override // defpackage.xv5
    public boolean j(rb3 rb3Var, p74 p74Var) {
        return false;
    }

    @Override // defpackage.hm9
    public im9 k() {
        return new vi5();
    }

    @Override // defpackage.xv5
    public boolean l(p74 p74Var) {
        lw7 lw7VarW = p74Var.w();
        boolean z = false;
        if (lw7VarW != null && lw7VarW.h0) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.b93
    public boolean m() {
        boolean z;
        synchronized (oo2.a) {
            try {
                int i = oo2.c;
                oo2.c = i + 1;
                if (i >= 30 || SystemClock.uptimeMillis() > oo2.d + 30000) {
                    oo2.c = 0;
                    oo2.d = SystemClock.uptimeMillis();
                    String[] list = oo2.b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    oo2.e = list.length < 800;
                }
                z = oo2.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public k35 w(bq bqVar) {
        k35 k35Var;
        bqVar.getClass();
        k35 k35Var2 = k35.j;
        if (k35Var2 != null) {
            return k35Var2;
        }
        synchronized (this) {
            k35Var = k35.j;
            if (k35Var == null) {
                k35Var = new k35(bqVar);
                k35.j = k35Var;
            }
        }
        return k35Var;
    }

    public void z(View view, Rect rect) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @Override // defpackage.fn2
    public void r() {
    }

    @Override // defpackage.fn2
    public void H(ht7 ht7Var) {
    }

    @Override // defpackage.gy5
    public int i(int i) {
        return i;
    }

    @Override // defpackage.gy5
    public int n(int i) {
        return i;
    }

    public void C(so6 so6Var, int i, int i2) {
    }
}
