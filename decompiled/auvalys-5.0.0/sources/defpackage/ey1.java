package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ey1 {
    public static final wo6 a;

    static {
        a = new wo6((30 & 1) == 0, xs7.X, (30 & 8) != 0, 1536);
    }

    public static final void a(h49 h49Var, v39 v39Var, lf1 lf1Var, int i) {
        Context context;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1904307118);
        int i2 = (b33Var.g(h49Var) ? 4 : 2) | i | (b33Var.i(v39Var) ? 32 : 16);
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            if (Build.VERSION.SDK_INT >= 28) {
                b33Var.b0(-1009482584);
                context = (Context) b33Var.k(ch.b);
                b33Var.q(false);
            } else {
                b33Var.b0(-1009433480);
                b33Var.q(false);
                context = null;
            }
            boolean zI = b33Var.i(v39Var) | ((i2 & 14) == 4) | b33Var.i(context);
            Object objP = b33Var.P();
            if (zI || objP == kf1.a) {
                objP = new s4((Object) v39Var, (Object) context, (Object) h49Var, (byte) 17);
                b33Var.k0(objP);
            }
            bk1.b(null, null, (h13) objP, b33Var, 0, 3);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new cy1(h49Var, v39Var, i, (byte) 0);
        }
    }

    public static final void b(final int i, final long j, lf1 lf1Var, final int i2) throws XmlPullParserException, Resources.NotFoundException, IOException {
        final int i3;
        int i4;
        zb7 zb7VarU;
        v13 v13Var;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-1240244237);
        if ((i2 & 6) == 0) {
            i3 = i;
            i4 = i2 | (b33Var.e(i3) ? 4 : 2);
        } else {
            i3 = i;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= b33Var.f(j) ? 32 : 16;
        }
        if (b33Var.S(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) b33Var.k(ch.b);
            boolean zG = ((i4 & 14) == 4) | b33Var.g(context);
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (zG || objP == zh0Var) {
                objP = Integer.valueOf(context.obtainStyledAttributes(new int[]{i3}).getResourceId(0, -1));
                b33Var.k0(objP);
            }
            int iIntValue = ((Number) objP).intValue();
            if (iIntValue == -1) {
                zb7VarU = b33Var.u();
                if (zb7VarU != null) {
                    final byte b = 1;
                    v13Var = new v13() { // from class: ay1
                        @Override // defpackage.v13
                        public final Object l(Object obj, Object obj2) throws XmlPullParserException, Resources.NotFoundException, IOException {
                            byte b2 = b;
                            dj9 dj9Var = dj9.a;
                            int i5 = i2;
                            long j2 = j;
                            int i6 = i3;
                            lf1 lf1Var2 = (lf1) obj;
                            ((Integer) obj2).getClass();
                            switch (b2) {
                                case 0:
                                    ey1.b(i6, j2, lf1Var2, o42.t0(i5 | 1));
                                    break;
                                default:
                                    ey1.b(i6, j2, lf1Var2, o42.t0(i5 | 1));
                                    break;
                            }
                            return dj9Var;
                        }
                    };
                    zb7VarU.d = v13Var;
                }
                return;
            }
            d76 d76VarI0 = o42.i0(iIntValue, b33Var);
            boolean z = (i4 & 112) == 32;
            Object objP2 = b33Var.P();
            if (z || objP2 == zh0Var) {
                objP2 = j == 16 ? null : new ad0(j, 5);
                b33Var.k0(objP2);
            }
            de0.a(y76.P(l68.m(il5.b, xj1.e), d76VarI0, null, kj1.b, 0.0f, (s81) objP2, 22), b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            final byte b2 = 0;
            v13Var = new v13() { // from class: ay1
                @Override // defpackage.v13
                public final Object l(Object obj, Object obj2) throws XmlPullParserException, Resources.NotFoundException, IOException {
                    byte b22 = b2;
                    dj9 dj9Var = dj9.a;
                    int i5 = i2;
                    long j2 = j;
                    int i6 = i;
                    lf1 lf1Var2 = (lf1) obj;
                    ((Integer) obj2).getClass();
                    switch (b22) {
                        case 0:
                            ey1.b(i6, j2, lf1Var2, o42.t0(i5 | 1));
                            break;
                        default:
                            ey1.b(i6, j2, lf1Var2, o42.t0(i5 | 1));
                            break;
                    }
                    return dj9Var;
                }
            };
            zb7VarU.d = v13Var;
        }
    }

    public static final void c(h49 h49Var, w39 w39Var, f13 f13Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-2040393164);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? b33Var.g(h49Var) : b33Var.i(h49Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? b33Var.g(w39Var) : b33Var.i(w39Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= b33Var.i(f13Var) ? 256 : 128;
        }
        boolean z = false;
        if (b33Var.S(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32 || ((i2 & 64) != 0 && b33Var.g(w39Var));
            Object objP = b33Var.P();
            zh0 zh0Var = kf1.a;
            if (z2 || objP == zh0Var) {
                objP = new t55(new vj1(new by1(w39Var, f13Var, (byte) 0)));
                b33Var.k0(objP);
            }
            t55 t55Var = (t55) objP;
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && b33Var.i(h49Var))) {
                z = true;
            }
            Object objP2 = b33Var.P();
            if (z || objP2 == zh0Var) {
                objP2 = new il1(h49Var, (byte) 2);
                b33Var.k0(objP2);
            }
            mk.a(t55Var, (f13) objP2, a, rw.Y(1315155414, new i(w39Var, h49Var, (byte) 29), b33Var), b33Var, 3456, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new rh((Object) h49Var, (Object) w39Var, f13Var, i, (byte) 6);
        }
    }

    public static final void d(ll5 ll5Var, ce1 ce1Var, lf1 lf1Var, int i) {
        int i2;
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(1392105195);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (b33Var.g(ll5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= b33Var.i(ce1Var) ? 32 : 16;
        }
        if (b33Var.S(i2 & 1, (i2 & 19) != 18)) {
            r55.q(ll5Var, f49.a, ce1Var, b33Var, ((i2 << 6) & 7168) | (i2 & 14) | 432);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new nl(ll5Var, ce1Var, i, b);
        }
    }
}
