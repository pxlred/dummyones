package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class qz9 extends yz9 {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public lr3[] d;
    public lr3 e;
    public b0a f;
    public lr3 g;
    public int h;
    public d42 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public qz9(b0a b0aVar, WindowInsets windowInsets) {
        super(b0aVar);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private d42 D(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return d42.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        ek7 ek7VarV = x32.v(display, 0);
        ek7 ek7VarV2 = x32.v(display, 1);
        ek7 ek7VarV3 = x32.v(display, 2);
        ek7 ek7VarV4 = x32.v(display, 3);
        return d42.a(point.x, point.y, false, ek7VarV != null ? ek7VarV.b : 0, ek7VarV2 != null ? ek7VarV2.b : 0, ek7VarV3 != null ? ek7VarV3.b : 0, ek7VarV4 != null ? ek7VarV4.b : 0);
    }

    private static List<Rect> E(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[jp8.j(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] F(lr3 lr3Var) {
        ArrayList arrayList = new ArrayList();
        int i = lr3Var.a;
        int i2 = lr3Var.d;
        int i3 = lr3Var.c;
        int i4 = lr3Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, lr3Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private lr3 G(int i, boolean z) {
        lr3 lr3VarA = lr3.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                lr3VarA = lr3.a(lr3VarA, H(i2, z));
            }
        }
        return lr3VarA;
    }

    private lr3 I() {
        b0a b0aVar = this.f;
        return b0aVar != null ? b0aVar.a.l() : lr3.e;
    }

    private lr3 J(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            w57.p("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!n) {
            L();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) q.get(r.get(objInvoke));
                if (rect != null) {
                    return lr3.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void L() throws ClassNotFoundException, SecurityException {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        n = true;
    }

    public static boolean M(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.yz9
    public void A(int i) {
        this.h = i;
    }

    @Override // defpackage.yz9
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.yz9
    public void C(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public lr3 H(int i, boolean z) {
        lr3 lr3VarL;
        int i2;
        lr3 lr3Var = lr3.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    lr3[] lr3VarArr = this.d;
                    lr3VarL = lr3VarArr != null ? lr3VarArr[jp8.j(8)] : null;
                    if (lr3VarL != null) {
                        return lr3VarL;
                    }
                    lr3 lr3VarN = n();
                    lr3 lr3VarI = I();
                    int i3 = lr3VarN.d;
                    if (i3 > lr3VarI.d) {
                        return lr3.c(0, 0, 0, i3);
                    }
                    lr3 lr3Var2 = this.g;
                    if (lr3Var2 != null && !lr3Var2.equals(lr3Var) && (i2 = this.g.d) > lr3VarI.d) {
                        return lr3.c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        b0a b0aVar = this.f;
                        z32 z32VarH = b0aVar != null ? b0aVar.a.h() : h();
                        if (z32VarH != null) {
                            int i4 = Build.VERSION.SDK_INT;
                            return lr3.c(i4 >= 28 ? tj1.i(z32VarH.a) : 0, i4 >= 28 ? tj1.k(z32VarH.a) : 0, i4 >= 28 ? tj1.j(z32VarH.a) : 0, i4 >= 28 ? tj1.h(z32VarH.a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    lr3 lr3VarI2 = I();
                    lr3 lr3VarL2 = l();
                    return lr3.c(Math.max(lr3VarI2.a, lr3VarL2.a), 0, Math.max(lr3VarI2.c, lr3VarL2.c), Math.max(lr3VarI2.d, lr3VarL2.d));
                }
                if ((this.h & 2) == 0) {
                    lr3 lr3VarN2 = n();
                    b0a b0aVar2 = this.f;
                    lr3VarL = b0aVar2 != null ? b0aVar2.a.l() : null;
                    int iMin = lr3VarN2.d;
                    if (lr3VarL != null) {
                        iMin = Math.min(iMin, lr3VarL.d);
                    }
                    return lr3.c(lr3VarN2.a, 0, lr3VarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return lr3.c(0, Math.max(I().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return lr3.c(0, n().b, 0, 0);
            }
        }
        return lr3Var;
    }

    public boolean K(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !H(i, false).equals(lr3.e);
    }

    @Override // defpackage.yz9
    public void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.k = view.getWidth();
        this.j = view.getHeight();
        lr3 lr3VarJ = J(view);
        if (lr3VarJ == null) {
            lr3VarJ = lr3.e;
        }
        x(lr3VarJ);
    }

    @Override // defpackage.yz9
    public void e(b0a b0aVar) {
        b0aVar.a.y(this.f);
        lr3 lr3Var = this.g;
        yz9 yz9Var = b0aVar.a;
        yz9Var.x(lr3Var);
        yz9Var.A(this.h);
        yz9Var.v(this.i);
        yz9Var.B(this.l);
        yz9Var.C(this.m);
    }

    @Override // defpackage.yz9
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        qz9 qz9Var = (qz9) obj;
        return Objects.equals(this.g, qz9Var.g) && M(this.h, qz9Var.h);
    }

    @Override // defpackage.yz9
    public List<Rect> f(int i) {
        return E(this.l, i);
    }

    @Override // defpackage.yz9
    public List<Rect> g(int i) {
        return E(this.m, i);
    }

    @Override // defpackage.yz9
    public lr3 i(int i) {
        return G(i, false);
    }

    @Override // defpackage.yz9
    public lr3 j(int i) {
        return G(i, true);
    }

    @Override // defpackage.yz9
    public final lr3 n() {
        lr3 lr3Var = this.e;
        if (lr3Var != null) {
            return lr3Var;
        }
        WindowInsets windowInsets = this.c;
        lr3 lr3VarC = lr3.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = lr3VarC;
        return lr3VarC;
    }

    @Override // defpackage.yz9
    public void p(View view) {
        this.i = D(view);
    }

    @Override // defpackage.yz9
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iJ = jp8.j(i);
            this.l[iJ] = F(i(i));
            if (i != 8) {
                this.m[iJ] = F(j(i));
            }
        }
    }

    @Override // defpackage.yz9
    public b0a r(int i, int i2, int i3, int i4) {
        b0a b0aVarC = b0a.c(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        pz9 oz9Var = i5 >= 36 ? new oz9(b0aVarC) : i5 >= 35 ? new nz9(b0aVarC) : i5 >= 34 ? new mz9(b0aVarC) : i5 >= 31 ? new lz9(b0aVarC) : i5 >= 30 ? new kz9(b0aVarC) : i5 >= 29 ? new jz9(b0aVarC) : new iz9(b0aVarC);
        oz9Var.h(b0a.a(n(), i, i2, i3, i4));
        oz9Var.f(b0a.a(l(), i, i2, i3, i4));
        return oz9Var.b();
    }

    @Override // defpackage.yz9
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.yz9
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !K(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.yz9
    public void v(d42 d42Var) {
        this.i = d42Var;
    }

    @Override // defpackage.yz9
    public void w(lr3[] lr3VarArr) {
        this.d = lr3VarArr;
    }

    @Override // defpackage.yz9
    public void x(lr3 lr3Var) {
        this.g = lr3Var;
    }

    @Override // defpackage.yz9
    public void y(b0a b0aVar) {
        this.f = b0aVar;
    }

    public qz9(b0a b0aVar, qz9 qz9Var) {
        this(b0aVar, new WindowInsets(qz9Var.c));
    }
}
