package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.util.Log;
import android.util.SparseArray;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class hb2 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public ib2 a() {
        h13 h13Var = (h13) this.f;
        if (h13Var == null && ((h13) this.g) != null) {
            qi0.m(u06.n("Color ", (String) this.b, " has secondBackground defined, but background is not defined."));
            return null;
        }
        if (h13Var == null && ((h13) this.h) != null) {
            qi0.m(u06.n("Color ", (String) this.b, " has contrastCurve defined, but background is not defined."));
            return null;
        }
        if (h13Var != null && ((h13) this.h) == null) {
            qi0.m(u06.n("Color ", (String) this.b, " has background defined, but contrastCurve is not defined."));
            return null;
        }
        h13 o22Var = (h13) this.d;
        if (o22Var == null) {
            o22Var = h13Var == null ? new o22((byte) 18) : new mi0(h13Var, (byte) 1);
        }
        String str = (String) this.b;
        str.getClass();
        h13 h13Var2 = (h13) this.c;
        h13Var2.getClass();
        return new ib2(str, h13Var2, o22Var, this.a, (h13) this.e, (h13) this.f, (h13) this.g, (h13) this.h, (h13) this.i, (h13) this.j);
    }

    public hb2 b(final ib2 ib2Var) {
        String str = (String) this.b;
        String str2 = ib2Var.a;
        boolean zO0 = tt3.o0(str, str2);
        m91 m91Var = m91.h0;
        if (!zO0) {
            df5.q(um2.o("Attempting to extend color ", (String) this.b, " with color ", str2, " of different name for spec version "), m91Var, ".");
            return null;
        }
        boolean z = this.a;
        boolean z2 = ib2Var.d;
        String str3 = (String) this.b;
        if (z != z2) {
            String str4 = z ? "background" : "foreground";
            String str5 = z2 ? "background" : "foreground";
            StringBuilder sbO = um2.o("Attempting to extend color ", str3, " as a ", str4, " with color ");
            um2.v(sbO, str2, " as a ", str5, " for spec version ");
            df5.q(sbO, m91Var, ".");
            return null;
        }
        hb2 hb2Var = new hb2();
        str3.getClass();
        hb2Var.b = str3;
        hb2Var.a = this.a;
        final byte b = 0;
        hb2Var.c = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b2 = b;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b2) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b2 = 1;
        hb2Var.d = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b2;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b3 = 2;
        hb2Var.e = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b3;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b4 = 3;
        hb2Var.f = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b4;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b5 = 4;
        hb2Var.g = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b5;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b6 = 5;
        hb2Var.h = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b6;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b7 = 6;
        hb2Var.i = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b7;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        final byte b8 = 7;
        hb2Var.j = new h13() { // from class: gb2
            @Override // defpackage.h13
            public final Object b(Object obj) {
                wb9 wb9Var;
                byte b22 = b8;
                hb2 hb2Var2 = this;
                ib2 ib2Var2 = ib2Var;
                m91 m91Var2 = m91.h0;
                switch (b22) {
                    case 0:
                        h13 h13Var = ib2Var2.b;
                        zb2 zb2Var = (zb2) obj;
                        zb2Var.getClass();
                        h13 h13Var2 = zb2Var.l == m91Var2 ? h13Var : (h13) hb2Var2.c;
                        return (h13Var2 == null || (wb9Var = (wb9) h13Var2.b(zb2Var)) == null) ? (wb9) h13Var.b(zb2Var) : wb9Var;
                    case 1:
                        h13 h13Var3 = ib2Var2.c;
                        zb2 zb2Var2 = (zb2) obj;
                        zb2Var2.getClass();
                        h13 h13Var4 = zb2Var2.l == m91Var2 ? h13Var3 : (h13) hb2Var2.d;
                        return Double.valueOf(((Number) (h13Var4 != null ? h13Var4.b(zb2Var2) : h13Var3.b(zb2Var2))).doubleValue());
                    case 2:
                        zb2 zb2Var3 = (zb2) obj;
                        zb2Var3.getClass();
                        h13 h13Var5 = zb2Var3.l == m91Var2 ? ib2Var2.e : (h13) hb2Var2.e;
                        return h13Var5 != null ? (Double) h13Var5.b(zb2Var3) : Double.valueOf(1.0d);
                    case 3:
                        zb2 zb2Var4 = (zb2) obj;
                        zb2Var4.getClass();
                        h13 h13Var6 = zb2Var4.l == m91Var2 ? ib2Var2.f : (h13) hb2Var2.f;
                        if (h13Var6 != null) {
                            return (ib2) h13Var6.b(zb2Var4);
                        }
                        return null;
                    case 4:
                        zb2 zb2Var5 = (zb2) obj;
                        zb2Var5.getClass();
                        h13 h13Var7 = zb2Var5.l == m91Var2 ? ib2Var2.g : (h13) hb2Var2.g;
                        if (h13Var7 != null) {
                            return (ib2) h13Var7.b(zb2Var5);
                        }
                        return null;
                    case 5:
                        zb2 zb2Var6 = (zb2) obj;
                        zb2Var6.getClass();
                        h13 h13Var8 = zb2Var6.l == m91Var2 ? ib2Var2.h : (h13) hb2Var2.h;
                        if (h13Var8 != null) {
                            return (hk1) h13Var8.b(zb2Var6);
                        }
                        return null;
                    case 6:
                        zb2 zb2Var7 = (zb2) obj;
                        zb2Var7.getClass();
                        h13 h13Var9 = zb2Var7.l == m91Var2 ? ib2Var2.i : (h13) hb2Var2.i;
                        if (h13Var9 != null) {
                            return (zb9) h13Var9.b(zb2Var7);
                        }
                        return null;
                    default:
                        zb2 zb2Var8 = (zb2) obj;
                        zb2Var8.getClass();
                        h13 h13Var10 = zb2Var8.l == m91Var2 ? ib2Var2.j : (h13) hb2Var2.j;
                        if (h13Var10 != null) {
                            return (Double) h13Var10.b(zb2Var8);
                        }
                        return null;
                }
            }
        };
        return hb2Var;
    }

    public tk4 c() {
        qj0 qj0Var = new qj0();
        qj0Var.c = new zf7();
        tj0 tj0Var = new tj0(qj0Var);
        qj0Var.b = tj0Var;
        qj0Var.a = wl1.class;
        try {
            rr5.Y((ck1) this.g, null, null, new qd6(this, qj0Var, null, (byte) 0), 3);
            qj0Var.a = "FetchData for PipeCameraPresence0";
            return tj0Var;
        } catch (Exception e) {
            tj0Var.b(e);
            return tj0Var;
        }
    }

    public void d() throws vq9 {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            fr3 fr3Var = (fr3) sparseArray.get(sparseArray.keyAt(i));
            if (!fr3Var.d) {
                fr3Var.d = true;
                fr3Var.a.h();
                tx1 tx1Var = fr3Var.b;
                if (tx1Var != null) {
                    tx1Var.a();
                }
            }
        }
    }

    public void e() {
        byte b = 0;
        byte b2 = 1;
        if (!((AtomicBoolean) this.h).compareAndSet(false, true)) {
            Log.i("PipePresenceSrc", "Monitoring is already active. Ignoring redundant start call.");
            return;
        }
        Log.i("PipePresenceSrc", "Starting to collect camera ID flow.");
        yi8 yi8Var = (yi8) this.i;
        ek1 ek1Var = null;
        if (yi8Var != null) {
            yi8Var.j(null);
        }
        vc7 vc7Var = new vc7();
        vc7Var.X = true;
        byte b3 = 5;
        this.i = rr5.Y((ck1) this.g, null, null, new j9(new ss2(new kt2(new p41((js2) this.f, b3), new ys5(this, vc7Var, ek1Var, b3), b), new ls0(this, (ek1) null), b2), ek1Var, (byte) 11), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(int i, my2 my2Var) throws vq9 {
        boolean zH;
        String strGlGetString;
        tx1 tx1VarM;
        boolean z;
        ((g43) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = ao9.a;
        w02.J(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            as0 as0Var = ((fr3) sparseArray.get(sparseArray.keyAt(i2))).c;
            if (as0Var != null) {
                as0Var.X = false;
            }
        }
        fr3 fr3Var = (fr3) sparseArray.get(i);
        v81 v81Var = my2Var.a.E;
        v81Var.getClass();
        int i3 = v81Var.c;
        v81 v81Var2 = (v81) this.c;
        int i4 = v81Var2.a;
        Context context = (Context) this.b;
        if (i == 1) {
            boolean z2 = this.a;
            jd7 jd7Var = tx1.w;
            zH = v81.h(v81Var);
            c43 c43VarL = tx1.l(context, !zH ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, !zH ? R.raw.fragment_shader_transformation_external_yuv_es3 : R.raw.fragment_shader_transformation_sdr_external_es2);
            if (zH) {
                if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                    try {
                        EGLDisplay eGLDisplayS = k75.S();
                        EGLContext eGLContextY = k75.y(EGL14.EGL_NO_CONTEXT, eGLDisplayS, 2, k75.t);
                        k75.A(eGLContextY, eGLDisplayS);
                        strGlGetString = GLES20.glGetString(7939);
                        k75.G(eGLContextY, eGLDisplayS);
                    } catch (k43 unused) {
                    }
                } else {
                    strGlGetString = GLES20.glGetString(7939);
                }
                if (strGlGetString != null && strGlGetString.contains("GL_EXT_YUV_target")) {
                    c43VarL.f("uYuvToRgbColorTransform", v81Var.b == 1 ? tx1.x : tx1.y);
                    c43VarL.g(i3, "uInputColorTransfer");
                    c43VarL.g(i4 != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                throw new vq9("The EXT_YUV_target extension is required for HDR editing input.");
            }
            c43VarL.f = z2;
            xt2 xt2Var = fm3.Y;
            tx1VarM = tx1.m(c43VarL, v81Var, v81Var2, jd7.i0);
        } else if (i == 2 || i == 3) {
            jd7 jd7Var2 = tx1.w;
            w02.L(i3 != 2 || i == 2);
            boolean zH2 = v81.h(v81Var);
            boolean z3 = i == 2 && i4 == 6;
            c43 c43VarL2 = tx1.l(context, (zH2 || z3) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z3 ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : zH2 ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
            if (!z3) {
                w02.A(zH2 || i3 == 2 || i3 == 3);
                c43VarL2.g(i3, "uInputColorTransfer");
            }
            if (zH2) {
                c43VarL2.g(i4 != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            xt2 xt2Var2 = fm3.Y;
            jd7 jd7VarN = jd7.i0;
            if (i == 2) {
                jd7VarN = fm3.n(new sx1());
            }
            tx1VarM = tx1.m(c43VarL2, v81Var, v81Var2, jd7VarN);
        } else {
            if (i != 4) {
                throw new vq9(u06.k(i, "Unsupported input type "));
            }
            boolean z22 = this.a;
            jd7 jd7Var3 = tx1.w;
            zH = v81.h(v81Var);
            c43 c43VarL3 = tx1.l(context, !zH ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, !zH ? R.raw.fragment_shader_transformation_external_yuv_es3 : R.raw.fragment_shader_transformation_sdr_external_es2);
            if (zH) {
            }
            c43VarL3.f = z22;
            xt2 xt2Var3 = fm3.Y;
            tx1VarM = tx1.m(c43VarL3, v81Var, v81Var2, jd7.i0);
        }
        Executor executor = (Executor) this.g;
        bz1 bz1Var = (bz1) this.f;
        tx1VarM.e = executor;
        tx1VarM.d = bz1Var;
        g89 g89Var = fr3Var.a;
        tx1 tx1Var = fr3Var.b;
        if (tx1Var != null) {
            tx1Var.a();
        }
        fr3Var.b = tx1VarM;
        g89Var.n(tx1VarM);
        tx1VarM.h(g89Var);
        z33 z33Var = (z33) this.d;
        tx1 tx1Var2 = fr3Var.b;
        tx1Var2.getClass();
        g43 g43Var = (g43) this.i;
        ar9 ar9Var = (ar9) this.e;
        as0 as0Var2 = new as0();
        as0Var2.Y = new eq(z33Var, tx1Var2, g43Var, ar9Var);
        fr3Var.c = as0Var2;
        tx1 tx1Var3 = fr3Var.b;
        tx1Var3.getClass();
        tx1Var3.c = as0Var2;
        as0 as0Var3 = fr3Var.c;
        if (as0Var3 == null) {
            z = true;
        } else {
            z = true;
            as0Var3.X = true;
        }
        g43 g43Var2 = (g43) this.i;
        as0Var3.getClass();
        g43Var2.h(as0Var3);
        g89 g89Var2 = fr3Var.a;
        this.j = g89Var2;
        g89Var2.k(my2Var, i == 4 ? z : false);
    }

    public void g(List list, Throwable th) {
        byte b;
        List list2;
        boolean z;
        List listUnmodifiableList;
        Throwable th2;
        synchronized (this.b) {
            b = 0;
            try {
                if (th != null) {
                    z = ((Throwable) this.e) == null || !((List) this.d).isEmpty();
                    this.e = th;
                    list2 = Collections.EMPTY_LIST;
                    this.d = list2;
                } else {
                    list.getClass();
                    boolean z2 = (((Throwable) this.e) == null && ((List) this.d).equals(list)) ? false : true;
                    this.e = null;
                    this.d = list;
                    boolean z3 = z2;
                    list2 = list;
                    z = z3;
                }
                listUnmodifiableList = Collections.unmodifiableList(list2);
                th2 = (Throwable) this.e;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder("Data changed. Notifying ");
            sb.append(((CopyOnWriteArrayList) this.c).size());
            sb.append(" observers. Error: ");
            sb.append(th2 != null);
            Log.d("CameraPresenceSrc", sb.toString());
            Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
            while (it.hasNext()) {
                h0 h0Var = (h0) it.next();
                h0Var.a.execute(new g0(th2, h0Var, listUnmodifiableList, b));
            }
        }
    }
}
