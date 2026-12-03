package defpackage;

import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class qp8 {
    public static final pi2 a(yk3 yk3Var, Throwable th) {
        ti3 ti3Var;
        if (th instanceof dx5) {
            h13 h13Var = yk3Var.n;
            wk3 wk3Var = yk3Var.t;
            ti3Var = (ti3) h13Var.b(yk3Var);
            if (ti3Var == null) {
                ti3Var = (ti3) wk3Var.j.b(yk3Var);
            }
            if (ti3Var == null && (ti3Var = (ti3) yk3Var.m.b(yk3Var)) == null) {
                ti3Var = (ti3) wk3Var.i.b(yk3Var);
            }
        } else {
            ti3Var = (ti3) yk3Var.m.b(yk3Var);
            if (ti3Var == null) {
                ti3Var = (ti3) yk3Var.t.i.b(yk3Var);
            }
        }
        return new pi2(ti3Var, yk3Var, th);
    }

    public static final tb9 b(boolean z) {
        return z ? tb9.X : tb9.Y;
    }

    public static final void c(ll5 ll5Var, boolean z, h13 h13Var, lf1 lf1Var, int i) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1843357976);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 = i2 | 176;
        }
        int i5 = i4 | 3072;
        if ((i & 24576) == 0) {
            i5 |= b33Var.i(h13Var) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && b33Var.E()) {
            b33Var.V();
            z3 = z;
        } else {
            b33Var.X();
            byte b2 = 1;
            if ((i & 1) == 0 || b33Var.B()) {
                i3 = i5 & (-897);
                z2 = true;
            } else {
                b33Var.V();
                i3 = i5 & (-897);
                z2 = z;
            }
            b33Var.r();
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (objP == zh0Var) {
                kg1 kg1Var = new kg1(mj7.s0(b33Var));
                b33Var.k0(kg1Var);
                objP = kg1Var;
            }
            im1 im1Var = ((kg1) objP).X;
            Object objP2 = b33Var.P();
            Object obj = objP2;
            if (objP2 == zh0Var) {
                cv9 cv9Var = new cv9(im1Var);
                cv9Var.d = -1;
                cv9Var.e = -1;
                b33Var.k0(cv9Var);
                obj = cv9Var;
            }
            cv9 cv9Var2 = (cv9) obj;
            Object objP3 = b33Var.P();
            if (objP3 == zh0Var) {
                objP3 = new xu9(b2);
                b33Var.k0(objP3);
            }
            h13 h13Var2 = (h13) objP3;
            Object objP4 = b33Var.P();
            if (objP4 == zh0Var) {
                objP4 = new xu9(b);
                b33Var.k0(objP4);
            }
            h13 h13Var3 = (h13) objP4;
            boolean zI = b33Var.i(cv9Var2) | ((57344 & i3) == 16384) | b33Var.f(0L) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048);
            Object objP5 = b33Var.P();
            if (zI || objP5 == zh0Var) {
                objP5 = new yo1((Object) cv9Var2, (Object) h13Var, z2, (byte) 13);
                b33Var.k0(objP5);
            }
            yd5.b(h13Var2, ll5Var, h13Var3, null, (h13) objP5, b33Var, ((i3 << 3) & 112) | 390, 8);
            z3 = z2;
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new qq((Object) ll5Var, z3, (w13) h13Var, i, (byte) 5);
        }
    }

    public static final Double d(qz8 qz8Var) {
        double dB;
        qz8Var.getClass();
        if (qz8Var.i != null) {
            dB = v62.B(r0.intValue(), 0, 100) / 100.0d;
        } else {
            ArrayList arrayList = g71.a;
            bm5 bm5VarA = g71.a(qz8Var.h);
            if (bm5VarA == null) {
                return null;
            }
            dB = bm5VarA.X;
        }
        return Double.valueOf(dB);
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static boolean f(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static String g(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    string = "<" + str2 + " threw " + e.getClass().getName() + ">";
                }
            }
            objArr[i2] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i3 = 0;
        while (i < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i3)) != -1) {
            sb.append((CharSequence) strValueOf, i3, iIndexOf);
            sb.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sb.append((CharSequence) strValueOf, i3, strValueOf.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final l79 h(int i, int i2, int i3, lf1 lf1Var) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 8;
        }
        b33 b33Var = (b33) lf1Var;
        zv2 zv2Var = (zv2) b33Var.k(jg1.l);
        r02 r02Var = (r02) b33Var.k(jg1.i);
        y64 y64Var = (y64) b33Var.k(jg1.o);
        boolean zG = b33Var.g(zv2Var) | b33Var.g(r02Var) | b33Var.e(y64Var.ordinal());
        if ((((i2 & 14) ^ 6) <= 4 || !b33Var.e(i)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z2 = zG | z;
        Object objP = b33Var.P();
        if (z2 || objP == kf1.a) {
            objP = new l79(zv2Var, r02Var, y64Var, i);
            b33Var.k0(objP);
        }
        return (l79) objP;
    }
}
