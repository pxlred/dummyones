package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.FocusFinder;
import android.view.GestureDetector;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class rg extends ViewGroup implements p46, xj7, qw1, s26, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, uu2 {
    public static Class N1;
    public static Method O1;
    public static Method P1;
    public static final lq5 Q1 = new lq5();
    public static kg R1;
    public static Method S1;
    public static Method T1;
    public final p74 A0;
    public final og A1;
    public final yp5 B0;
    public final ig B1;
    public final sc7 C0;
    public boolean C1;
    public final sw7 D0;
    public v13 D1;
    public final zg E0;
    public final ke0 E1;
    public gh F0;
    public final dg F1;
    public final oi G0;
    public final dg G1;
    public final l40 H0;
    public boolean H1;
    public final lq5 I0;
    public boolean I1;
    public lq5 J0;
    public boolean J1;
    public boolean K0;
    public final aq7 K1;
    public boolean L0;
    public View L1;
    public final pm5 M0;
    public final ng M1;
    public final fl N0;
    public final e86 O0;
    public final j12 P0;
    public final lf Q0;
    public final mf R0;
    public boolean S0;
    public final s46 T0;
    public boolean U0;
    public pm V0;
    public qi1 W0;
    public boolean X0;
    public final ro2 Y0;
    public long Z0;
    public final int[] a1;
    public final float[] b1;
    public final Matrix c1;
    public final float[] d1;
    public final float[] e1;
    public long f1;
    public boolean g1;
    public final e86 h0;
    public long h1;
    public long i0;
    public h13 i1;
    public final boolean j0;
    public s69 j1;
    public ip3 k0;
    public q69 k1;
    public hi4 l0;
    public final AtomicReference l1;
    public ii4 m0;
    public e02 m1;
    public n42 n0;
    public final zq5 n1;
    public nh7 o0;
    public final e86 o1;
    public final et p0;
    public cr3 p1;
    public final ig q0;
    public final ml5 q1;
    public uu9 r0;
    public ql r1;
    public final e86 s0;
    public MotionEvent s1;
    public final View t0;
    public long t1;
    public final zu2 u0;
    public final ya4 u1;
    public zl1 v0;
    public final lq5 v1;
    public final wh w0;
    public float w1;
    public final e86 x0;
    public float x1;
    public final j12 y0;
    public float y1;
    public final or3 z0;
    public float z1;

    public rg(Context context, if1 if1Var) {
        super(context);
        this.h0 = n62.N(if1Var);
        this.i0 = 9205357640488583168L;
        byte b = 1;
        this.j0 = true;
        this.o0 = u02.o0;
        this.p0 = new et();
        byte b2 = 0;
        this.q0 = new ig(this, b2);
        this.s0 = new e86(sg0.m(context), s57.i0);
        this.u0 = new zu2(this, this);
        this.v0 = if1Var.c().j();
        this.w0 = new wh();
        this.x0 = n62.N(Boolean.FALSE);
        byte b3 = 2;
        this.y0 = o98.b(new dg(this, b3));
        this.z0 = new or3(this);
        p74 p74Var = new p74(3);
        p74Var.d0(yj7.c);
        p74Var.a0(getDensity());
        p74Var.f0(getViewConfiguration());
        p74Var.e0(new pg(this).c(((zu2) getFocusOwner()).e).c(getDragAndDropManager().c));
        this.A0 = p74Var;
        yp5 yp5Var = ls3.a;
        this.B0 = new yp5();
        this.C0 = new sc7(getLayoutNodes(), this);
        this.D0 = new sw7(getRoot(), new je2(), getLayoutNodes());
        zg zgVar = new zg(this);
        this.E0 = zgVar;
        this.F0 = new gh(this, new de(0, this, ah.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 1));
        this.G0 = new oi(this);
        this.H0 = new l40();
        this.I0 = new lq5();
        this.M0 = new pm5();
        p74 root = getRoot();
        fl flVar = new fl();
        flVar.Y = root;
        flVar.Z = new ob3((lq3) root.J0.d);
        flVar.h0 = new cj4((byte) 24);
        flVar.i0 = new rb3();
        this.N0 = flVar;
        this.O0 = n62.N(new Configuration(context.getResources().getConfiguration()));
        this.P0 = o98.b(new dg(this, (byte) 3));
        this.Q0 = new lf(this, getAutofillTree());
        this.R0 = new mf(new ya4(context), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.T0 = new s46(new cg(this, b));
        this.Y0 = new ro2(getRoot());
        this.Z0 = 9223372034707292159L;
        this.a1 = new int[]{0, 0};
        this.b1 = l75.a();
        this.c1 = new Matrix();
        this.d1 = l75.a();
        this.e1 = l75.a();
        this.f1 = -1L;
        this.h1 = 9187343241974906880L;
        this.l1 = new AtomicReference(null);
        this.n1 = if1Var.s;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = su2.a;
        y64 y64Var = y64.X;
        y64 y64Var2 = layoutDirection != 0 ? layoutDirection != 1 ? null : y64.Y : y64Var;
        this.o1 = n62.N(y64Var2 != null ? y64Var2 : y64Var);
        this.q1 = new ml5();
        this.u1 = new ya4((byte) 28);
        this.v1 = new lq5();
        this.w1 = Float.NaN;
        this.x1 = Float.NaN;
        this.y1 = Float.NaN;
        this.z1 = Float.NaN;
        this.A1 = new og(this, b2);
        this.B1 = new ig(this, b);
        this.E1 = new ke0(context, new cg(this, b3));
        this.F1 = new dg(this, (byte) 4);
        this.G1 = new dg(this, b2);
        addOnAttachStateChangeListener(this.F0);
        setWillNotDraw(false);
        setFocusable(true);
        kp.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        au9.b(this, zgVar);
        setOnDragListener(getDragAndDropManager());
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            mp.b(this);
        }
        if (l()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.t0 = view;
            addView(view, -1);
        }
        this.K1 = i >= 31 ? new aq7() : null;
        this.M1 = new ng(this);
    }

    public static void c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof rg) {
                ((rg) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                c((ViewGroup) childAt);
            }
        }
    }

    public static long d(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode == 1073741824) {
            long j = size;
            return j | (j << 32);
        }
        w57.m();
        return 0L;
    }

    public static final boolean f(rg rgVar, KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    private final qt0 getCanvasHolder() {
        return getComposeViewContext().x;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.y0.getValue()).booleanValue();
    }

    private final s69 getLegacyTextInputServiceAndroid() {
        s69 s69Var = this.j1;
        if (s69Var != null) {
            return s69Var;
        }
        s69 s69Var2 = new s69(getView(), this, new fg(this, (byte) 0));
        this.j1 = s69Var2;
        return s69Var2;
    }

    private final if1 get_composeViewContext() {
        return (if1) this.h0.getValue();
    }

    public static void i(p74 p74Var) {
        p74Var.D();
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            i((p74) objArr[i2]);
        }
    }

    public static boolean l() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean m(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !mp.c(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.x0.setValue(Boolean.valueOf(z));
    }

    private void setDensity(r02 r02Var) {
        this.s0.setValue(r02Var);
    }

    private void setLayoutDirection(y64 y64Var) {
        this.o1.setValue(y64Var);
    }

    private final void set_composeViewContext(if1 if1Var) {
        this.h0.setValue(if1Var);
    }

    public final void A() {
        if (this.g1) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f1) {
            this.f1 = jCurrentAnimationTimeMillis;
            int i = Build.VERSION.SDK_INT;
            int[] iArr = this.a1;
            float[] fArr = this.d1;
            if (i >= 29) {
                mp.a(this, fArr, this.c1, iArr);
            } else {
                hp.a(this, fArr, this.b1, iArr);
            }
            m52.D(fArr, this.e1);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            float f3 = iArr[0];
            float f4 = f2 - iArr[1];
            this.h1 = (Float.floatToRawIntBits(f - f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        }
    }

    public final void B(MotionEvent motionEvent) {
        this.f1 = AnimationUtils.currentAnimationTimeMillis();
        int i = Build.VERSION.SDK_INT;
        float[] fArr = this.d1;
        int[] iArr = this.a1;
        if (i >= 29) {
            mp.a(this, fArr, this.c1, iArr);
        } else {
            hp.a(this, fArr, this.b1, iArr);
        }
        m52.D(fArr, this.e1);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jB = l75.b((Float.floatToRawIntBits(y) & 4294967295L) | (Float.floatToRawIntBits(x) << 32), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.h1 = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    public final boolean C() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void D(f13 f13Var) {
        et etVar = this.p0;
        boolean zIsEmpty = etVar.isEmpty();
        etVar.addLast(f13Var);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.q0);
            } else {
                qi0.n("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void E(p74 p74Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (p74Var != null) {
            while (p74Var != null && p74Var.r() == n74.X) {
                if (!this.X0) {
                    p74 p74VarU = p74Var.u();
                    if (p74VarU == null) {
                        break;
                    }
                    long j = ((lq3) p74VarU.J0.d).h0;
                    if (qi1.f(j) && qi1.e(j)) {
                        break;
                    }
                }
                p74Var = p74Var.u();
            }
            if (p74Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long F(long j) {
        A();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.h1 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.h1 & 4294967295L));
        return l75.b((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.e1);
    }

    public final int G(MotionEvent motionEvent) {
        Object obj;
        if (this.H1) {
            this.H1 = false;
            hc4 hc4Var = getComposeViewContext().w;
            yy9.a.setValue(new zn6(motionEvent.getMetaState()));
        }
        pm5 pm5Var = this.M0;
        z44 z44VarC = pm5Var.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        fl flVar = this.N0;
        if (z44VarC == null) {
            if (!flVar.X) {
                sy4 sy4Var = (sy4) ((cj4) flVar.h0).X;
                int i = sy4Var.h0;
                Object[] objArr = sy4Var.Z;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                sy4Var.h0 = 0;
                sy4Var.X = false;
                ((ob3) flVar.Z).c();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) z44VarC.Y;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i3 = size - 1;
                obj = arrayList.get(size);
                if (((tn6) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                    break;
                }
                if (i3 < 0) {
                    break;
                }
                size = i3;
            }
            obj = null;
        } else {
            obj = null;
        }
        tn6 tn6Var = (tn6) obj;
        if (tn6Var != null) {
            this.i0 = tn6Var.d;
        }
        int iD = flVar.d(z44VarC, this, n(motionEvent, (in6) z44VarC.h0));
        z44VarC.Z = null;
        if ((actionMasked != 0 && actionMasked != 5) || (iD & 1) != 0) {
            return iD;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        pm5Var.c.delete(pointerId);
        pm5Var.b.delete(pointerId);
        return iD;
    }

    public final void H(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        int i2 = 0;
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        int i4 = 1;
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i5 = 0; i5 < pointerCount; i5++) {
            pointerCoordsArr[i5] = new MotionEvent.PointerCoords();
        }
        int i6 = 0;
        while (i6 < pointerCount) {
            int i7 = ((actionIndex < 0 || actionIndex > i6) ? i2 : i4) + i6;
            motionEvent.getPointerProperties(i7, pointerPropertiesArr[i6]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i6];
            motionEvent.getPointerCoords(i7, pointerCoords);
            long jQ = q((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(pointerCoords.x) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jQ >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jQ & 4294967295L));
            i6++;
            i2 = 0;
            i4 = 1;
        }
        int buttonState = z ? 0 : motionEvent.getButtonState();
        long downTime = motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime();
        MotionEvent motionEventA = Build.VERSION.SDK_INT >= 34 ? sp.a(downTime, j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), buttonState, motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags(), (i == 9 || i == 7 || i == 10 || Build.VERSION.SDK_INT < 29) ? 0 : motionEvent.getClassification()) : MotionEvent.obtain(downTime, j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), buttonState, motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        z44 z44VarC = this.M0.c(motionEventA, this);
        z44VarC.getClass();
        this.N0.d(z44VarC, this, true);
        motionEventA.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(v13 v13Var, fk1 fk1Var) {
        qg qgVar;
        if (fk1Var instanceof qg) {
            qgVar = (qg) fk1Var;
            int i = qgVar.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                qgVar.j0 = i - Integer.MIN_VALUE;
            } else {
                qgVar = new qg(this, fk1Var);
            }
        }
        Object obj = qgVar.h0;
        int i2 = qgVar.j0;
        if (i2 == 0) {
            x32.R(obj);
            cg cgVar = new cg(this, (byte) 0);
            qgVar.j0 = 1;
            if (r55.G(new re((Object) cgVar, (Object) this.l1, (Object) v13Var, (ek1) null, (byte) 19), qgVar) == jm1.X) {
                return;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            x32.R(obj);
        }
        ju1.j();
    }

    public final void J(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (tt3.o0(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale == configuration.fontScale && configuration2.densityDpi == configuration.densityDpi) {
            return;
        }
        setDensity(sg0.m(getContext().createConfigurationContext(configuration)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K() {
        boolean z;
        int i;
        int[] iArr = this.a1;
        getLocationOnScreen(iArr);
        long j = this.Z0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 != i4 || i3 != iArr[1] || this.f1 < 0) {
            this.Z0 = (4294967295L & iArr[1]) | (i4 << 32);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                dr5 dr5VarZ = getRoot().z();
                Object[] objArr = dr5VarZ.X;
                int i5 = dr5VarZ.Z;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((p74) objArr[i6]).K0.p.g1();
                }
                z = true;
            }
        }
        A();
        View rootView = this.L1;
        if (rootView == null) {
            rootView = getRootView();
            this.L1 = rootView;
        }
        sc7 rectManager = getRectManager();
        long j2 = this.Z0;
        long jI = t32.I(this.h1);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.d1;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = ((((((((((fArr[0] == 1.0f ? 1 : 0) & (fArr[1] == 0.0f ? 1 : 0)) & (fArr[2] == 0.0f ? 1 : 0)) & (fArr[4] == 0.0f ? 1 : 0)) & (fArr[5] == 1.0f ? 1 : 0)) & (fArr[6] == 0.0f ? 1 : 0)) & (fArr[8] == 0.0f ? 1 : 0)) & (fArr[9] == 0.0f ? 1 : 0)) & (fArr[10] == 1.0f ? 1 : 0)) << 1) | ((fArr[15] == 1.0f ? 1 : 0) & (fArr[12] == 0.0f ? 1 : 0) & (fArr[13] == 0.0f ? 1 : 0) & (fArr[14] == 0.0f ? 1 : 0));
        }
        z89 z89Var = rectManager.d;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.g = z89Var.b(j2, jI, fArr, width, height) || rectManager.g;
        this.Y0.c(z);
        getRectManager().a();
    }

    public final void L(float f) {
        if (l()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.w1) || f > this.w1) {
                    this.w1 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.x1) || f < this.x1) {
                    this.x1 = f;
                }
            }
        }
    }

    @Override // defpackage.uu2
    public final void a(sv2 sv2Var, sv2 sv2Var2) {
        go0 go0Var;
        boolean z;
        go0 go0Var2;
        boolean z2;
        if (sv2Var != null) {
            sv2 sv2Var3 = sv2Var;
            if (!sv2Var3.X.r0) {
                gq3.b("visitAncestors called on an unattached node");
            }
            kl5 kl5Var = sv2Var3.X;
            p74 p74VarA0 = eh9.A0(sv2Var);
            uq5 uq5Var = null;
            ArrayList arrayList = null;
            while (p74VarA0 != null) {
                if ((((kl5) p74VarA0.J0.g).h0 & 2097152) != 0) {
                    while (kl5Var != null) {
                        if ((kl5Var.Z & 2097152) != 0) {
                            kl5 kl5VarT0 = kl5Var;
                            dr5 dr5Var = null;
                            while (kl5VarT0 != null) {
                                if (kl5VarT0 instanceof rp3) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(kl5VarT0);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (kl5VarT0.Z & 2097152) != 0 && (kl5VarT0 instanceof c02)) {
                                    int i = 0;
                                    for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                        if ((kl5Var2.Z & 2097152) != 0) {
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
                kl5Var = (p74VarA0 == null || (go0Var2 = p74VarA0.J0) == null) ? null : (wx8) go0Var2.f;
            }
            if (arrayList == null) {
                return;
            }
            if (sv2Var2 != null) {
                if (!sv2Var2.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var3 = sv2Var2.X;
                p74 p74VarA02 = eh9.A0(sv2Var2);
                uq5 uq5Var2 = null;
                while (p74VarA02 != null) {
                    if ((((kl5) p74VarA02.J0.g).h0 & 2097152) != 0) {
                        while (kl5Var3 != null) {
                            if ((kl5Var3.Z & 2097152) != 0) {
                                kl5 kl5VarT02 = kl5Var3;
                                dr5 dr5Var2 = null;
                                while (kl5VarT02 != null) {
                                    if (kl5VarT02 instanceof rp3) {
                                        if (uq5Var2 == null) {
                                            uq5 uq5Var3 = lp7.a;
                                            uq5Var2 = new uq5();
                                        }
                                        uq5Var2.a(kl5VarT02);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (kl5VarT02.Z & 2097152) != 0 && (kl5VarT02 instanceof c02)) {
                                        int i2 = 0;
                                        for (kl5 kl5Var4 = ((c02) kl5VarT02).t0; kl5Var4 != null; kl5Var4 = kl5Var4.j0) {
                                            if ((kl5Var4.Z & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    kl5VarT02 = kl5Var4;
                                                } else {
                                                    if (dr5Var2 == null) {
                                                        dr5Var2 = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT02 != null) {
                                                        dr5Var2.b(kl5VarT02);
                                                        kl5VarT02 = null;
                                                    }
                                                    dr5Var2.b(kl5Var4);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    kl5VarT02 = eh9.t0(dr5Var2);
                                }
                            }
                            kl5Var3 = kl5Var3.i0;
                        }
                    }
                    p74VarA02 = p74VarA02.u();
                    kl5Var3 = (p74VarA02 == null || (go0Var = p74VarA02.J0) == null) ? null : (wx8) go0Var.f;
                }
                uq5Var = uq5Var2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                rp3 rp3Var = (rp3) arrayList.get(i3);
                if (!(uq5Var != null ? uq5Var.c(rp3Var) : false)) {
                    rp3Var.F0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        sv2 sv2Var = ((zu2) getFocusOwner()).c;
        if (!sv2Var.r0) {
            return;
        }
        if (!sv2Var.X.r0) {
            gq3.b("visitSubtreeIf called on an unattached node");
        }
        dr5 dr5Var = new dr5(new kl5[16]);
        kl5 kl5Var = sv2Var.X;
        kl5 kl5Var2 = kl5Var.j0;
        if (kl5Var2 == null) {
            eh9.N(dr5Var, kl5Var);
        } else {
            dr5Var.b(kl5Var2);
        }
        while (true) {
            int i3 = dr5Var.Z;
            if (i3 == 0) {
                return;
            }
            kl5 kl5Var3 = (kl5) dr5Var.k(i3 - 1);
            if ((kl5Var3.h0 & 1024) != 0) {
                for (kl5 kl5Var4 = kl5Var3; kl5Var4 != null && kl5Var4.r0; kl5Var4 = kl5Var4.j0) {
                    if ((kl5Var4.Z & 1024) != 0) {
                        kl5 kl5VarT0 = kl5Var4;
                        dr5 dr5Var2 = null;
                        while (kl5VarT0 != null) {
                            int i4 = 0;
                            if (kl5VarT0 instanceof sv2) {
                                sv2 sv2Var2 = (sv2) kl5VarT0;
                                if (sv2Var2.r0 && sv2Var2.t1().a) {
                                    super.addFocusables(arrayList, i, i2);
                                    sv2 sv2Var3 = ((zu2) getFocusOwner()).c;
                                    if (sv2Var3.r0) {
                                        if (!sv2Var3.X.r0) {
                                            gq3.b("visitSubtreeIf called on an unattached node");
                                        }
                                        dr5 dr5Var3 = new dr5(new kl5[16]);
                                        kl5 kl5Var5 = sv2Var3.X;
                                        kl5 kl5Var6 = kl5Var5.j0;
                                        if (kl5Var6 == null) {
                                            eh9.N(dr5Var3, kl5Var5);
                                        } else {
                                            dr5Var3.b(kl5Var6);
                                        }
                                        while (true) {
                                            int i5 = dr5Var3.Z;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            kl5 kl5Var7 = (kl5) dr5Var3.k(i5 - 1);
                                            if ((kl5Var7.h0 & 1024) != 0) {
                                                for (kl5 kl5Var8 = kl5Var7; kl5Var8 != null && kl5Var8.r0; kl5Var8 = kl5Var8.j0) {
                                                    if ((kl5Var8.Z & 1024) != 0) {
                                                        kl5 kl5VarT02 = kl5Var8;
                                                        dr5 dr5Var4 = null;
                                                        while (kl5VarT02 != null) {
                                                            if (kl5VarT02 instanceof sv2) {
                                                                sv2 sv2Var4 = (sv2) kl5VarT02;
                                                                if (sv2Var4.r0) {
                                                                    gv2 gv2VarT1 = sv2Var4.t1();
                                                                    if (sv2Var4.r0 && !sv2Var4.s0 && gv2VarT1.a) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((kl5VarT02.Z & 1024) != 0 && (kl5VarT02 instanceof c02)) {
                                                                int i6 = 0;
                                                                for (kl5 kl5Var9 = ((c02) kl5VarT02).t0; kl5Var9 != null; kl5Var9 = kl5Var9.j0) {
                                                                    if ((kl5Var9.Z & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            kl5VarT02 = kl5Var9;
                                                                        } else {
                                                                            if (dr5Var4 == null) {
                                                                                dr5Var4 = new dr5(new kl5[16]);
                                                                            }
                                                                            if (kl5VarT02 != null) {
                                                                                dr5Var4.b(kl5VarT02);
                                                                                kl5VarT02 = null;
                                                                            }
                                                                            dr5Var4.b(kl5Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            kl5VarT02 = eh9.t0(dr5Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            eh9.N(dr5Var3, kl5Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((kl5VarT0.Z & 1024) != 0 && (kl5VarT0 instanceof c02)) {
                                for (kl5 kl5Var10 = ((c02) kl5VarT0).t0; kl5Var10 != null; kl5Var10 = kl5Var10.j0) {
                                    if ((kl5Var10.Z & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            kl5VarT0 = kl5Var10;
                                        } else {
                                            if (dr5Var2 == null) {
                                                dr5Var2 = new dr5(new kl5[16]);
                                            }
                                            if (kl5VarT0 != null) {
                                                dr5Var2.b(kl5VarT0);
                                                kl5VarT0 = null;
                                            }
                                            dr5Var2.b(kl5Var10);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            kl5VarT0 = eh9.t0(dr5Var2);
                        }
                    }
                }
            }
            eh9.N(dr5Var, kl5Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        lw7 lw7VarW;
        h13 h13Var;
        h13 h13Var2;
        mf autofillManager = getAutofillManager();
        if (autofillManager != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                p74 p74Var = (p74) autofillManager.Y.c.b(iKeyAt);
                if (p74Var != null && (lw7VarW = p74Var.w()) != null) {
                    tq5 tq5Var = lw7VarW.X;
                    Object objG = tq5Var.g(kw7.g);
                    if (objG == null) {
                        objG = null;
                    }
                    u3 u3Var = (u3) objG;
                    if (u3Var != null && (h13Var2 = (h13) u3Var.b) != null) {
                    }
                    Object objG2 = tq5Var.g(kw7.h);
                    u3 u3Var2 = (u3) (objG2 != null ? objG2 : null);
                    if (u3Var2 != null && (h13Var = (h13) u3Var2.b) != null) {
                    }
                }
            }
        }
        lf autofill = getAutofill();
        if (autofill != null) {
            l40 l40Var = autofill.b;
            if (l40Var.a.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (l40Var.a.get(Integer.valueOf(iKeyAt2)) != null) {
                        df5.b();
                        return;
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new ow5("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new ow5("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new ow5("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    public final void b(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        zg zgVar = this.E0;
        if (tt3.o0(str, zgVar.F0)) {
            int iD2 = zgVar.D0.d(i, -1);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!tt3.o0(str, zgVar.G0) || (iD = zgVar.E0.d(i, -1)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.E0.g(i, this.i0, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.E0.g(i, this.i0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lq5 lq5Var = this.I0;
        if (!isAttachedToWindow()) {
            i(getRoot());
        }
        r(true);
        g98.h().m();
        this.K0 = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            qt0 canvasHolder = getCanvasHolder();
            wf wfVar = canvasHolder.a;
            Canvas canvas2 = wfVar.a;
            wfVar.a = canvas;
            getRoot().i(wfVar, null);
            canvasHolder.a.a = canvas2;
            if (lq5Var.j()) {
                int i = lq5Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((y63) ((o46) lq5Var.g(i2))).g();
                }
            }
            int i3 = fu9.h0;
            lq5Var.d();
            this.K0 = false;
            Trace.endSection();
            lq5 lq5Var2 = this.J0;
            if (lq5Var2 != null) {
                lq5Var.b(lq5Var2);
                lq5Var2.d();
            }
            if (l()) {
                if (Float.compare(this.w1, this.y1) != 0) {
                    float f = this.w1;
                    this.y1 = f;
                    vp.b(this, f);
                }
                View view = this.t0;
                if (view != null) {
                    if (Float.compare(this.x1, this.z1) != 0) {
                        float f2 = this.x1;
                        this.z1 = f2;
                        vp.b(view, f2);
                    }
                    if (!Float.isNaN(this.x1)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.w1 = Float.NaN;
                this.x1 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04ea A[PHI: r5
      0x04ea: PHI (r5v52 dr5) = (r5v73 dr5), (r5v74 dr5), (r5v75 dr5) binds: [B:303:0x04ac, B:305:0x04b0, B:320:0x04e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:459:0x06c8 A[PHI: r4
      0x06c8: PHI (r4v28 dr5) = (r4v67 dr5), (r4v68 dr5), (r4v69 dr5) binds: [B:440:0x068e, B:442:0x0692, B:457:0x06c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47, types: [kl5] */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50, types: [kl5] */
    /* JADX WARN: Type inference failed for: r4v59 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        String str;
        int i2;
        yy2 yy2Var;
        String str2;
        long jValueAt;
        ip3 ip3Var;
        long j;
        int i3;
        long j2;
        long j3;
        long jFloatToRawIntBits;
        jp3 jp3Var;
        rp3 rp3Var;
        go0 go0Var;
        boolean z;
        c02 c02Var;
        go0 go0Var2;
        kl5 kl5VarT0;
        rp3 rp3Var2;
        boolean z2;
        int size;
        int size2;
        go0 go0Var3;
        boolean z3;
        c02 c02Var2;
        go0 go0Var4;
        kl5 kl5VarT02;
        boolean z4;
        lg lgVar;
        int size3;
        go0 go0Var5;
        boolean z5;
        kl5 kl5VarT03;
        go0 go0Var6;
        if (this.C1) {
            ig igVar = this.B1;
            removeCallbacks(igVar);
            if (motionEvent.getActionMasked() == 8) {
                this.C1 = false;
            } else {
                igVar.run();
            }
        }
        if (m(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        String str3 = "visitAncestors called on an unattached node";
        int actionIndex = -1;
        int i4 = 1;
        if (motionEvent.getActionMasked() == 8) {
            if (!motionEvent.isFromSource(4194304)) {
                return (h(motionEvent) & 4) != 0;
            }
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            motionEvent.getAxisValue(26);
            getContext();
            viewConfiguration.getScaledVerticalScrollFactor();
            getContext();
            viewConfiguration.getScaledHorizontalScrollFactor();
            motionEvent.getEventTime();
            motionEvent.getDeviceId();
            zu2 zu2Var = (zu2) getFocusOwner();
            if (zu2Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
                return false;
            }
            sv2 sv2VarA = a52.A(zu2Var.c);
            if (sv2VarA != null) {
                if (!sv2VarA.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var = sv2VarA.X;
                p74 p74VarA0 = eh9.A0(sv2VarA);
                loop0: while (true) {
                    if (p74VarA0 == null) {
                        kl5VarT03 = null;
                        break;
                    }
                    if ((((kl5) p74VarA0.J0.g).h0 & 16384) != 0) {
                        while (kl5Var != null) {
                            if ((kl5Var.Z & 16384) != 0) {
                                kl5VarT03 = kl5Var;
                                dr5 dr5Var = null;
                                while (kl5VarT03 != null) {
                                    if (kl5VarT03 instanceof lg) {
                                        break loop0;
                                    }
                                    if ((kl5VarT03.Z & 16384) != 0 && (kl5VarT03 instanceof c02)) {
                                        int i5 = 0;
                                        for (kl5 kl5Var2 = ((c02) kl5VarT03).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                            if ((kl5Var2.Z & 16384) != 0) {
                                                i5++;
                                                if (i5 == 1) {
                                                    kl5VarT03 = kl5Var2;
                                                } else {
                                                    if (dr5Var == null) {
                                                        dr5Var = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT03 != null) {
                                                        dr5Var.b(kl5VarT03);
                                                        kl5VarT03 = null;
                                                    }
                                                    dr5Var.b(kl5Var2);
                                                }
                                            }
                                        }
                                        if (i5 == 1) {
                                        }
                                    }
                                    kl5VarT03 = eh9.t0(dr5Var);
                                }
                            }
                            kl5Var = kl5Var.i0;
                        }
                    }
                    p74VarA0 = p74VarA0.u();
                    kl5Var = (p74VarA0 == null || (go0Var6 = p74VarA0.J0) == null) ? null : (wx8) go0Var6.f;
                }
                lgVar = (lg) kl5VarT03;
            } else {
                lgVar = null;
            }
            if (lgVar != null) {
                if (!lgVar.X.r0) {
                    gq3.b("visitAncestors called on an unattached node");
                }
                kl5 kl5Var3 = lgVar.X.i0;
                p74 p74VarA02 = eh9.A0(lgVar);
                ArrayList arrayList = null;
                while (p74VarA02 != null) {
                    if ((((kl5) p74VarA02.J0.g).h0 & 16384) != 0) {
                        while (kl5Var3 != null) {
                            if ((kl5Var3.Z & 16384) != 0) {
                                kl5 kl5VarT04 = kl5Var3;
                                dr5 dr5Var2 = null;
                                while (kl5VarT04 != null) {
                                    if (kl5VarT04 instanceof lg) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(kl5VarT04);
                                        z5 = false;
                                    } else {
                                        z5 = true;
                                    }
                                    if (z5 && (kl5VarT04.Z & 16384) != 0 && (kl5VarT04 instanceof c02)) {
                                        int i6 = 0;
                                        for (kl5 kl5Var4 = ((c02) kl5VarT04).t0; kl5Var4 != null; kl5Var4 = kl5Var4.j0) {
                                            if ((kl5Var4.Z & 16384) != 0) {
                                                i6++;
                                                if (i6 == 1) {
                                                    kl5VarT04 = kl5Var4;
                                                } else {
                                                    if (dr5Var2 == null) {
                                                        dr5Var2 = new dr5(new kl5[16]);
                                                    }
                                                    if (kl5VarT04 != null) {
                                                        dr5Var2.b(kl5VarT04);
                                                        kl5VarT04 = null;
                                                    }
                                                    dr5Var2.b(kl5Var4);
                                                }
                                            }
                                        }
                                        if (i6 == 1) {
                                        }
                                    }
                                    kl5VarT04 = eh9.t0(dr5Var2);
                                }
                            }
                            kl5Var3 = kl5Var3.i0;
                        }
                    }
                    p74VarA02 = p74VarA02.u();
                    kl5Var3 = (p74VarA02 == null || (go0Var5 = p74VarA02.J0) == null) ? null : (wx8) go0Var5.f;
                }
                if (arrayList != null && arrayList.size() - 1 >= 0) {
                    while (true) {
                        int i7 = size3 - 1;
                        ((lg) arrayList.get(size3)).getClass();
                        if (i7 < 0) {
                            break;
                        }
                        size3 = i7;
                    }
                }
                kl5 kl5VarT05 = lgVar.X;
                dr5 dr5Var3 = null;
                while (kl5VarT05 != null) {
                    if (!(kl5VarT05 instanceof lg) && (kl5VarT05.Z & 16384) != 0 && (kl5VarT05 instanceof c02)) {
                        int i8 = 0;
                        for (kl5 kl5Var5 = ((c02) kl5VarT05).t0; kl5Var5 != null; kl5Var5 = kl5Var5.j0) {
                            if ((kl5Var5.Z & 16384) != 0) {
                                i8++;
                                if (i8 == 1) {
                                    kl5VarT05 = kl5Var5;
                                } else {
                                    if (dr5Var3 == null) {
                                        dr5Var3 = new dr5(new kl5[16]);
                                    }
                                    if (kl5VarT05 != null) {
                                        dr5Var3.b(kl5VarT05);
                                        kl5VarT05 = null;
                                    }
                                    dr5Var3.b(kl5Var5);
                                }
                            }
                        }
                        if (i8 == 1) {
                        }
                    }
                    kl5VarT05 = eh9.t0(dr5Var3);
                }
                if (!super.dispatchGenericMotionEvent(motionEvent)) {
                    kl5 kl5VarT06 = lgVar.X;
                    dr5 dr5Var4 = null;
                    while (kl5VarT06 != null) {
                        if (!(kl5VarT06 instanceof lg) && (kl5VarT06.Z & 16384) != 0 && (kl5VarT06 instanceof c02)) {
                            int i9 = 0;
                            for (kl5 kl5Var6 = ((c02) kl5VarT06).t0; kl5Var6 != null; kl5Var6 = kl5Var6.j0) {
                                if ((kl5Var6.Z & 16384) != 0) {
                                    i9++;
                                    if (i9 == 1) {
                                        kl5VarT06 = kl5Var6;
                                    } else {
                                        if (dr5Var4 == null) {
                                            dr5Var4 = new dr5(new kl5[16]);
                                        }
                                        if (kl5VarT06 != null) {
                                            dr5Var4.b(kl5VarT06);
                                            kl5VarT06 = null;
                                        }
                                        dr5Var4.b(kl5Var6);
                                    }
                                }
                            }
                            if (i9 == 1) {
                            }
                        }
                        kl5VarT06 = eh9.t0(dr5Var4);
                    }
                    if (arrayList != null) {
                        int size4 = arrayList.size();
                        for (int i10 = 0; i10 < size4; i10++) {
                            ((lg) arrayList.get(i10)).getClass();
                        }
                    }
                }
            }
        }
        if (!motionEvent.isFromSource(2097152)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        ip3 ip3Var2 = this.k0;
        pm5 pm5Var = this.M0;
        sy4 sy4Var = pm5Var.e;
        SparseLongArray sparseLongArray = pm5Var.b;
        int actionMasked = motionEvent.getActionMasked();
        pm5Var.b(motionEvent);
        if (actionMasked == 3) {
            sparseLongArray.clear();
            pm5Var.c.clear();
            str = "visitAncestors called on an unattached node";
            i = 16;
            yy2Var = null;
        } else {
            pm5Var.a(motionEvent);
            if (actionMasked == 1) {
                actionIndex = 0;
            } else if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
            boolean z6 = actionMasked == 0 || actionMasked == 2 || actionMasked == 5;
            i = 16;
            int pointerCount = motionEvent.getPointerCount();
            ArrayList arrayList2 = new ArrayList(pointerCount);
            int i11 = 0;
            while (i11 < pointerCount) {
                int pointerId = motionEvent.getPointerId(i11);
                int i12 = i4;
                int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
                if (iIndexOfKey >= 0) {
                    str2 = str3;
                    jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                    ip3Var = ip3Var2;
                } else {
                    str2 = str3;
                    jValueAt = pm5Var.a;
                    ip3Var = ip3Var2;
                    pm5Var.a = jValueAt + 1;
                    sparseLongArray.put(pointerId, jValueAt);
                }
                pm5 pm5Var2 = pm5Var;
                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(motionEvent.getX(i11)) << 32) | (Float.floatToRawIntBits(motionEvent.getY(i11)) & 4294967295L);
                ?? r32 = i11 != actionIndex ? i12 : 0;
                om5 om5Var = (om5) sy4Var.a(jValueAt);
                if (i11 == actionIndex) {
                    sy4Var.d(jValueAt);
                } else {
                    if (z6) {
                        j = 2147483647L;
                        i3 = 65535;
                        j2 = jValueAt;
                        sy4Var.c(j2, new om5(1 | ((motionEvent.getEventTime() & 2147483647L) << i12) | (((((short) Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L))) & 65535) | (((short) Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32))) << 16)) << 32)));
                    }
                    long eventTime = motionEvent.getEventTime();
                    long j4 = j;
                    float pressure = motionEvent.getPressure(i11);
                    int i13 = i3;
                    int i14 = actionIndex;
                    long eventTime2 = om5Var == null ? (om5Var.a >> i12) & j4 : motionEvent.getEventTime();
                    if (om5Var == null) {
                        int i15 = (int) (om5Var.a >>> 32);
                        j3 = j2;
                        jFloatToRawIntBits = (Float.floatToRawIntBits((short) (i15 >>> 16)) << 32) | (Float.floatToRawIntBits((short) (i15 & i13)) & 4294967295L);
                    } else {
                        j3 = j2;
                        jFloatToRawIntBits = jFloatToRawIntBits2;
                    }
                    ?? r38 = om5Var == null ? (om5Var.a & 1) != 0 ? i12 : 0 : 0;
                    if (motionEvent.getHistorySize() <= 0) {
                        n94 n94Var = new n94(motionEvent, i11);
                        jp3Var = new jp3(j3, eventTime, jFloatToRawIntBits2, r32, pressure, eventTime2, jFloatToRawIntBits, r38);
                        jp3Var.i = n94Var;
                    } else {
                        jp3Var = new jp3(j3, eventTime, jFloatToRawIntBits2, r32, pressure, eventTime2, jFloatToRawIntBits, r38);
                    }
                    arrayList2.add(jp3Var);
                    i11++;
                    pm5Var = pm5Var2;
                    i4 = i12;
                    str3 = str2;
                    ip3Var2 = ip3Var;
                    actionIndex = i14;
                }
                j2 = jValueAt;
                j = 2147483647L;
                i3 = 65535;
                long eventTime3 = motionEvent.getEventTime();
                long j42 = j;
                float pressure2 = motionEvent.getPressure(i11);
                int i132 = i3;
                int i142 = actionIndex;
                if (om5Var == null) {
                }
                if (om5Var == null) {
                }
                if (om5Var == null) {
                }
                if (motionEvent.getHistorySize() <= 0) {
                }
                arrayList2.add(jp3Var);
                i11++;
                pm5Var = pm5Var2;
                i4 = i12;
                str3 = str2;
                ip3Var2 = ip3Var;
                actionIndex = i142;
            }
            ip3 ip3Var3 = ip3Var2;
            str = str3;
            int i16 = i4;
            pm5Var.e(motionEvent);
            if (ip3Var3 != null) {
                i2 = ip3Var3.a;
            } else {
                if (!motionEvent.isFromSource(2097152)) {
                    qi0.n("MotionEvent must be a touch navigation source");
                    return false;
                }
                InputDevice device = motionEvent.getDevice();
                if (device != null) {
                    InputDevice.MotionRange motionRange = device.getMotionRange(0);
                    InputDevice.MotionRange motionRange2 = device.getMotionRange(i16);
                    if (motionRange == null || motionRange2 != null) {
                        if (motionRange2 == null || motionRange != null) {
                            if (motionRange != null && motionRange2 != null) {
                                float range = motionRange.getRange();
                                float range2 = motionRange2.getRange();
                                if (range <= range2 || (range2 != 0.0f && range / range2 < 5.0f)) {
                                    if (range2 <= range || (range != 0.0f && range2 / range < 5.0f)) {
                                    }
                                }
                                i2 = 1;
                            }
                            i2 = 0;
                        }
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                } else {
                    i2 = 0;
                }
            }
            if (actionMasked == 0 || actionMasked == 1 || actionMasked == 2 || actionMasked != 5) {
            }
            yy2Var = new yy2(arrayList2, i2, motionEvent);
        }
        ke0 ke0Var = this.E1;
        if (yy2Var == null) {
            sv2 sv2VarG = ((zu2) getFocusOwner()).g();
            if (sv2VarG != null) {
                if (!sv2VarG.X.r0) {
                    gq3.b(str);
                }
                kl5 kl5Var7 = sv2VarG.X;
                p74 p74VarA03 = eh9.A0(sv2VarG);
                loop26: while (true) {
                    if (p74VarA03 == null) {
                        c02Var = 0;
                        break;
                    }
                    int i17 = 2097152;
                    if ((((kl5) p74VarA03.J0.g).h0 & 2097152) != 0) {
                        while (kl5Var7 != null) {
                            if ((kl5Var7.Z & i17) != 0) {
                                c02Var = kl5Var7;
                                dr5 dr5Var5 = null;
                                while (c02Var != 0) {
                                    if (c02Var instanceof rp3) {
                                        break loop26;
                                    }
                                    dr5 dr5Var6 = dr5Var5;
                                    if ((c02Var.Z & i17) != 0) {
                                        dr5Var6 = dr5Var5;
                                        if (c02Var instanceof c02) {
                                            kl5 kl5Var8 = c02Var.t0;
                                            int i18 = 0;
                                            kl5VarT0 = c02Var;
                                            dr5Var6 = dr5Var5;
                                            while (kl5Var8 != null) {
                                                if ((kl5Var8.Z & i17) != 0) {
                                                    i18++;
                                                    dr5Var6 = dr5Var6;
                                                    if (i18 == 1) {
                                                        kl5VarT0 = kl5Var8;
                                                    } else {
                                                        if (dr5Var6 == null) {
                                                            dr5Var6 = new dr5(new kl5[16]);
                                                        }
                                                        if (kl5VarT0 != null) {
                                                            dr5Var6.b(kl5VarT0);
                                                            kl5VarT0 = null;
                                                        }
                                                        dr5Var6.b(kl5Var8);
                                                    }
                                                }
                                                kl5Var8 = kl5Var8.j0;
                                                i17 = 2097152;
                                                kl5VarT0 = kl5VarT0;
                                                dr5Var6 = dr5Var6;
                                            }
                                            dr5Var6 = dr5Var6;
                                            if (i18 != 1) {
                                                kl5VarT0 = eh9.t0(dr5Var6);
                                            }
                                        }
                                    }
                                    i17 = 2097152;
                                    c02Var = kl5VarT0;
                                    dr5Var5 = dr5Var6;
                                }
                            }
                            kl5Var7 = kl5Var7.i0;
                            i17 = 2097152;
                        }
                    }
                    p74VarA03 = p74VarA03.u();
                    kl5Var7 = (p74VarA03 == null || (go0Var2 = p74VarA03.J0) == null) ? null : (wx8) go0Var2.f;
                }
                rp3Var = (rp3) c02Var;
            } else {
                rp3Var = null;
            }
            if (rp3Var != null) {
                kl5 kl5Var9 = (kl5) rp3Var;
                if (!kl5Var9.X.r0) {
                    gq3.b(str);
                }
                kl5 kl5Var10 = kl5Var9.X.i0;
                p74 p74VarA04 = eh9.A0(rp3Var);
                ArrayList arrayList3 = null;
                while (p74VarA04 != null) {
                    int i19 = 2097152;
                    if ((((kl5) p74VarA04.J0.g).h0 & 2097152) != 0) {
                        while (kl5Var10 != null) {
                            if ((kl5Var10.Z & i19) != 0) {
                                kl5 kl5VarT07 = kl5Var10;
                                dr5 dr5Var7 = null;
                                while (kl5VarT07 != null) {
                                    if (kl5VarT07 instanceof rp3) {
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                        }
                                        arrayList3.add(kl5VarT07);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        if ((kl5VarT07.Z & 2097152) != 0 && (kl5VarT07 instanceof c02)) {
                                            int i20 = 0;
                                            for (kl5 kl5Var11 = ((c02) kl5VarT07).t0; kl5Var11 != null; kl5Var11 = kl5Var11.j0) {
                                                if ((kl5Var11.Z & 2097152) != 0) {
                                                    i20++;
                                                    if (i20 == 1) {
                                                        kl5VarT07 = kl5Var11;
                                                    } else {
                                                        if (dr5Var7 == null) {
                                                            dr5Var7 = new dr5(new kl5[16]);
                                                        }
                                                        if (kl5VarT07 != null) {
                                                            dr5Var7.b(kl5VarT07);
                                                            kl5VarT07 = null;
                                                        }
                                                        dr5Var7.b(kl5Var11);
                                                    }
                                                }
                                            }
                                            if (i20 == 1) {
                                            }
                                        }
                                    }
                                    kl5VarT07 = eh9.t0(dr5Var7);
                                }
                            }
                            i19 = 2097152;
                            kl5Var10 = kl5Var10.i0;
                        }
                    }
                    p74VarA04 = p74VarA04.u();
                    kl5Var10 = (p74VarA04 == null || (go0Var = p74VarA04.J0) == null) ? null : (wx8) go0Var.f;
                }
                rp3Var.F0();
                if (arrayList3 != null) {
                    int size5 = arrayList3.size();
                    for (int i21 = 0; i21 < size5; i21++) {
                        ((rp3) arrayList3.get(i21)).F0();
                    }
                }
            }
            ke0Var.a = 0;
            ke0Var.b = true;
            return true;
        }
        zu2 zu2Var2 = (zu2) getFocusOwner();
        if (zu2Var2.d.e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
        } else {
            sv2 sv2VarG2 = zu2Var2.g();
            if (sv2VarG2 != null) {
                if (!sv2VarG2.X.r0) {
                    gq3.b(str);
                }
                kl5 kl5Var12 = sv2VarG2.X;
                p74 p74VarA05 = eh9.A0(sv2VarG2);
                loop14: while (true) {
                    if (p74VarA05 == null) {
                        c02Var2 = 0;
                        break;
                    }
                    int i22 = 2097152;
                    if ((((kl5) p74VarA05.J0.g).h0 & 2097152) != 0) {
                        while (kl5Var12 != null) {
                            if ((kl5Var12.Z & i22) != 0) {
                                c02Var2 = kl5Var12;
                                dr5 dr5Var8 = null;
                                while (c02Var2 != 0) {
                                    if (c02Var2 instanceof rp3) {
                                        break loop14;
                                    }
                                    dr5 dr5Var9 = dr5Var8;
                                    if ((c02Var2.Z & i22) != 0) {
                                        dr5Var9 = dr5Var8;
                                        if (c02Var2 instanceof c02) {
                                            kl5 kl5Var13 = c02Var2.t0;
                                            int i23 = 0;
                                            kl5VarT02 = c02Var2;
                                            dr5Var9 = dr5Var8;
                                            while (kl5Var13 != null) {
                                                if ((kl5Var13.Z & i22) != 0) {
                                                    i23++;
                                                    dr5Var9 = dr5Var9;
                                                    if (i23 == 1) {
                                                        kl5VarT02 = kl5Var13;
                                                    } else {
                                                        if (dr5Var9 == null) {
                                                            dr5Var9 = new dr5(new kl5[i]);
                                                        }
                                                        if (kl5VarT02 != null) {
                                                            dr5Var9.b(kl5VarT02);
                                                            kl5VarT02 = null;
                                                        }
                                                        dr5Var9.b(kl5Var13);
                                                    }
                                                }
                                                kl5Var13 = kl5Var13.j0;
                                                i = 16;
                                                i22 = 2097152;
                                                kl5VarT02 = kl5VarT02;
                                                dr5Var9 = dr5Var9;
                                            }
                                            dr5Var9 = dr5Var9;
                                            if (i23 != 1) {
                                                kl5VarT02 = eh9.t0(dr5Var9);
                                            }
                                        }
                                    }
                                    i = 16;
                                    i22 = 2097152;
                                    c02Var2 = kl5VarT02;
                                    dr5Var8 = dr5Var9;
                                }
                            }
                            kl5Var12 = kl5Var12.i0;
                            i = 16;
                            i22 = 2097152;
                        }
                    }
                    p74VarA05 = p74VarA05.u();
                    kl5Var12 = (p74VarA05 == null || (go0Var4 = p74VarA05.J0) == null) ? null : (wx8) go0Var4.f;
                    i = 16;
                }
                rp3Var2 = (rp3) c02Var2;
            } else {
                rp3Var2 = null;
            }
            if (rp3Var2 != null) {
                kl5 kl5Var14 = (kl5) rp3Var2;
                if (!kl5Var14.X.r0) {
                    gq3.b(str);
                }
                kl5 kl5Var15 = kl5Var14.X.i0;
                p74 p74VarA06 = eh9.A0(rp3Var2);
                ArrayList arrayList4 = null;
                while (p74VarA06 != null) {
                    int i24 = 2097152;
                    if ((((kl5) p74VarA06.J0.g).h0 & 2097152) != 0) {
                        while (kl5Var15 != null) {
                            if ((kl5Var15.Z & i24) != 0) {
                                kl5 kl5VarT08 = kl5Var15;
                                dr5 dr5Var10 = null;
                                while (kl5VarT08 != null) {
                                    if (kl5VarT08 instanceof rp3) {
                                        if (arrayList4 == null) {
                                            arrayList4 = new ArrayList();
                                        }
                                        arrayList4.add(kl5VarT08);
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3) {
                                        int i25 = 2097152;
                                        if ((kl5VarT08.Z & 2097152) != 0 && (kl5VarT08 instanceof c02)) {
                                            kl5 kl5Var16 = ((c02) kl5VarT08).t0;
                                            int i26 = 0;
                                            while (kl5Var16 != null) {
                                                if ((kl5Var16.Z & i25) != 0) {
                                                    i26++;
                                                    if (i26 == 1) {
                                                        kl5VarT08 = kl5Var16;
                                                    } else {
                                                        if (dr5Var10 == null) {
                                                            dr5Var10 = new dr5(new kl5[16]);
                                                        }
                                                        if (kl5VarT08 != null) {
                                                            dr5Var10.b(kl5VarT08);
                                                            kl5VarT08 = null;
                                                        }
                                                        dr5Var10.b(kl5Var16);
                                                    }
                                                }
                                                kl5Var16 = kl5Var16.j0;
                                                i25 = 2097152;
                                            }
                                            if (i26 == 1) {
                                            }
                                        }
                                    }
                                    kl5VarT08 = eh9.t0(dr5Var10);
                                }
                            }
                            kl5Var15 = kl5Var15.i0;
                            i24 = 2097152;
                        }
                    }
                    p74VarA06 = p74VarA06.u();
                    kl5Var15 = (p74VarA06 == null || (go0Var3 = p74VarA06.J0) == null) ? null : (wx8) go0Var3.f;
                }
                kn6 kn6Var = kn6.X;
                if (arrayList4 != null && arrayList4.size() - 1 >= 0) {
                    while (true) {
                        int i27 = size2 - 1;
                        ((rp3) arrayList4.get(size2)).u0(yy2Var, kn6Var);
                        if (i27 < 0) {
                            break;
                        }
                        size2 = i27;
                    }
                }
                rp3Var2.u0(yy2Var, kn6Var);
                kn6 kn6Var2 = kn6.Y;
                rp3Var2.u0(yy2Var, kn6Var2);
                if (arrayList4 != null) {
                    int size6 = arrayList4.size();
                    for (int i28 = 0; i28 < size6; i28++) {
                        ((rp3) arrayList4.get(i28)).u0(yy2Var, kn6Var2);
                    }
                }
                kn6 kn6Var3 = kn6.Z;
                if (arrayList4 != null && arrayList4.size() - 1 >= 0) {
                    while (true) {
                        int i29 = size - 1;
                        ((rp3) arrayList4.get(size)).u0(yy2Var, kn6Var3);
                        if (i29 < 0) {
                            break;
                        }
                        size = i29;
                    }
                }
                rp3Var2.u0(yy2Var, kn6Var3);
            }
            ArrayList arrayList5 = (ArrayList) yy2Var.Z;
            int size7 = arrayList5.size();
            for (int i30 = 0; i30 < size7; i30++) {
                if (((jp3) arrayList5.get(i30)).j) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        ke0Var.getClass();
        MotionEvent motionEvent2 = (MotionEvent) yy2Var.h0;
        int action = motionEvent2.getAction();
        if (action != 0) {
            z4 = true;
            if ((action == 1 || action == 2) && z2) {
                ke0Var.a = 0;
                ke0Var.b = true;
            }
        } else {
            z4 = true;
            ke0Var.a = yy2Var.Y;
            ke0Var.b = false;
        }
        ((GestureDetector) ke0Var.d).onTouchEvent(motionEvent2);
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0174, code lost:
    
        if (o(r24) == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        int actionMasked;
        int iV;
        sa saVar;
        boolean z = this.C1;
        ig igVar = this.B1;
        if (z) {
            removeCallbacks(igVar);
            igVar.run();
        }
        if (!m(motionEvent) && isAttachedToWindow()) {
            zg zgVar = this.E0;
            rg rgVar = zgVar.h0;
            if (zgVar.p() && zgVar.h0.getComposeViewContext().m) {
                int action = motionEvent.getAction();
                if (action == 7 || action == 9) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    rgVar.r(true);
                    rb3 rb3Var = new rb3();
                    long jFloatToRawIntBits = (Float.floatToRawIntBits(y) & 4294967295L) | (Float.floatToRawIntBits(x) << 32);
                    go0 go0Var = rgVar.getRoot().J0;
                    yv5 yv5Var = (yv5) go0Var.e;
                    lj5 lj5Var = yv5.Z0;
                    ((yv5) go0Var.e).G1(yv5.f1, yv5Var.x1(jFloatToRawIntBits), rb3Var, 1, true);
                    lq5 lq5Var = rb3Var.X;
                    for (int i = lq5Var.b - 1; -1 < i; i--) {
                        Object objG = lq5Var.g(i);
                        objG.getClass();
                        p74 p74VarA0 = eh9.A0((kl5) objG);
                        pm androidViewsHandler$ui = rgVar.getAndroidViewsHandler$ui();
                        if ((androidViewsHandler$ui != null ? androidViewsHandler$ui.getLayoutNodeToHolder().get(p74VarA0) : null) != null) {
                            break;
                        }
                        if (p74VarA0.J0.g(8)) {
                            iV = zgVar.v(p74VarA0.Y);
                            qw7 qw7VarD = o42.D(p74VarA0, false);
                            if (rr5.W(qw7VarD) && (((saVar = (sa) zgVar.m().b(iV)) == null || !saVar.c) && !q42.D(qw7VarD))) {
                                break;
                            }
                        }
                    }
                    iV = Integer.MIN_VALUE;
                    pm androidViewsHandler$ui2 = rgVar.getAndroidViewsHandler$ui();
                    boolean zDispatchGenericMotionEvent2 = androidViewsHandler$ui2 != null ? androidViewsHandler$ui2.dispatchGenericMotionEvent(motionEvent) : false;
                    int i2 = zgVar.i0;
                    if (i2 != iV) {
                        zgVar.i0 = iV;
                        zg.z(zgVar, iV, 128, null, 12);
                        zg.z(zgVar, i2, 256, null, 12);
                    }
                    zDispatchGenericMotionEvent = iV == Integer.MIN_VALUE ? zDispatchGenericMotionEvent2 : true;
                    actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 7) {
                    }
                } else if (action == 10) {
                    int i3 = zgVar.i0;
                    if (i3 != Integer.MIN_VALUE) {
                        if (i3 != Integer.MIN_VALUE) {
                            zgVar.i0 = Integer.MIN_VALUE;
                            zg.z(zgVar, Integer.MIN_VALUE, 128, null, 12);
                            zg.z(zgVar, i3, 256, null, 12);
                        }
                        actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 7) {
                        }
                    } else {
                        pm androidViewsHandler$ui3 = rgVar.getAndroidViewsHandler$ui();
                        if (androidViewsHandler$ui3 != null) {
                            zDispatchGenericMotionEvent = androidViewsHandler$ui3.dispatchGenericMotionEvent(motionEvent);
                        }
                        actionMasked = motionEvent.getActionMasked();
                        if (actionMasked == 7) {
                        }
                    }
                }
            } else {
                zDispatchGenericMotionEvent = false;
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7) {
                    if (actionMasked == 10 && n(motionEvent, in6.X)) {
                        if (motionEvent.getToolType(0) != 3 || motionEvent.getButtonState() == 0) {
                            MotionEvent motionEvent2 = this.s1;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                            }
                            this.s1 = MotionEvent.obtainNoHistory(motionEvent);
                            this.C1 = true;
                            postDelayed(igVar, 8L);
                            return zDispatchGenericMotionEvent;
                        }
                        return zDispatchGenericMotionEvent;
                    }
                    if ((h(motionEvent) & 1) != 0 || zDispatchGenericMotionEvent) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((zu2) getFocusOwner()).e(keyEvent, new r4(this, keyEvent, (byte) 6));
        }
        hc4 hc4Var = getComposeViewContext().w;
        yy9.a.setValue(new zn6(keyEvent.getMetaState()));
        return ((zu2) getFocusOwner()).e(keyEvent, new bv4((byte) 20)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        go0 go0Var;
        if (isFocused()) {
            zu2 zu2Var = (zu2) getFocusOwner();
            if (zu2Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                sv2 sv2VarA = a52.A(zu2Var.c);
                if (sv2VarA != null) {
                    if (!sv2VarA.X.r0) {
                        gq3.b("visitAncestors called on an unattached node");
                    }
                    kl5 kl5Var = sv2VarA.X;
                    p74 p74VarA0 = eh9.A0(sv2VarA);
                    while (p74VarA0 != null) {
                        if ((((kl5) p74VarA0.J0.g).h0 & 131072) != 0) {
                            while (kl5Var != null) {
                                if ((kl5Var.Z & 131072) != 0) {
                                    kl5 kl5VarT0 = kl5Var;
                                    dr5 dr5Var = null;
                                    while (kl5VarT0 != null) {
                                        if ((kl5VarT0.Z & 131072) != 0 && (kl5VarT0 instanceof c02)) {
                                            int i = 0;
                                            for (kl5 kl5Var2 = ((c02) kl5VarT0).t0; kl5Var2 != null; kl5Var2 = kl5Var2.j0) {
                                                if ((kl5Var2.Z & 131072) != 0) {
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
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        this.J1 = true;
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            this.J1 = false;
            z(viewStructure);
        } catch (Throwable th) {
            this.J1 = false;
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            ip.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws Throwable {
        Object q20Var;
        sv2 sv2VarG;
        if (this.C1) {
            ig igVar = this.B1;
            removeCallbacks(igVar);
            MotionEvent motionEvent2 = this.s1;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.C1 = false;
            } else {
                igVar.run();
            }
        }
        if (!m(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || o(motionEvent))) {
            int iH = h(motionEvent);
            int i = 1;
            if ((iH & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (q20Var = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    q20Var = new q20(i);
                }
                if (q20Var.equals(new q20(i)) && (sv2VarG = ((zu2) getFocusOwner()).g()) != null) {
                    yv5 yv5VarZ0 = eh9.z0(sv2VarG);
                    if (!w02.T(yv5VarZ0).k0(yv5VarZ0, true).a((Float.floatToRawIntBits(motionEvent.getX()) << 32) | (Float.floatToRawIntBits(motionEvent.getY()) & 4294967295L))) {
                        xu2.a(getFocusOwner());
                    }
                }
            }
            if ((iH & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final o46 e(v13 v13Var, vv5 vv5Var, v63 v63Var) {
        dr5 dr5Var;
        Reference referencePoll;
        Object obj;
        if (v63Var != null) {
            return new y63(v63Var, null, this, v13Var, vv5Var);
        }
        do {
            ya4 ya4Var = this.u1;
            ReferenceQueue referenceQueue = (ReferenceQueue) ya4Var.Y;
            dr5Var = (dr5) ya4Var.X;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                dr5Var.j(referencePoll);
            }
        } while (referencePoll != null);
        while (true) {
            int i = dr5Var.Z;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) dr5Var.k(i - 1)).get();
            if (obj != null) {
                break;
            }
        }
        o46 o46Var = (o46) obj;
        if (o46Var == null) {
            return new y63(getGraphicsContext().b(), getGraphicsContext(), this, v13Var, vv5Var);
        }
        y63 y63Var = (y63) o46Var;
        t63 t63Var = y63Var.Y;
        if (t63Var == null) {
            throw wl1.e("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!y63Var.X.s) {
            gq3.a("layer should have been released before reuse");
        }
        y63Var.X = t63Var.b();
        y63Var.k0 = false;
        y63Var.h0 = v13Var;
        y63Var.i0 = vv5Var;
        y63Var.u0 = false;
        y63Var.v0 = false;
        y63Var.w0 = true;
        l75.d(y63Var.l0);
        float[] fArr = y63Var.m0;
        if (fArr != null) {
            l75.d(fArr);
        }
        y63Var.s0 = ut8.a(0.5f, 0.5f);
        y63Var.x0 = false;
        y63Var.j0 = 9223372034707292159L;
        y63Var.t0 = null;
        y63Var.r0 = 0;
        return o46Var;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return ah.A(this, i);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        qc7 qc7VarA;
        if (view == null || this.Y0.b) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !ah.x(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            sv2 sv2VarA = a52.A(((zu2) getFocusOwner()).c);
            qc7VarA = sv2VarA != null ? a52.C(sv2VarA) : null;
            if (qc7VarA == null) {
                qc7VarA = su2.a(view, this);
            }
        } else {
            qc7VarA = su2.a(view, this);
        }
        du2 du2VarD = su2.d(i);
        int i2 = du2VarD != null ? du2VarD.a : 6;
        ad7 ad7Var = new ad7();
        if (((zu2) getFocusOwner()).f(i2, qc7VarA, new eg(ad7Var, (byte) 0)) == null) {
            return view;
        }
        Object obj = ad7Var.X;
        if (obj == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || i2 == 1 || i2 == 2 || op8.m(a52.C((sv2) obj), su2.a(viewFindNextFocus, this), qc7VarA, i2)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final void g(p74 p74Var, boolean z) {
        this.Y0.h(p74Var, z);
    }

    public d4 getAccessibilityManager() {
        return getComposeViewContext().k;
    }

    public final pm getAndroidViewsHandler$ui() {
        pm pmVar = this.V0;
        if (pmVar != null) {
            return pmVar;
        }
        pm pmVar2 = new pm(getContext());
        addView(pmVar2, -1);
        requestLayout();
        this.V0 = pmVar2;
        return pmVar2;
    }

    public l40 getAutofillTree() {
        return this.H0;
    }

    public e31 getClipboard() {
        return getComposeViewContext().q;
    }

    public f31 getClipboardManager() {
        return getComposeViewContext().p;
    }

    public final if1 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.I1;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.O0.getValue();
    }

    public final gh getContentCaptureManager$ui() {
        return this.F0;
    }

    public zl1 getCoroutineContext() {
        return this.v0;
    }

    public r02 getDensity() {
        return (r02) this.s0.getValue();
    }

    public qc7 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            sv2 sv2VarA = a52.A(((zu2) getFocusOwner()).c);
            if (sv2VarA != null) {
                return a52.C(sv2VarA);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return su2.a(viewFindFocus, this);
        }
        return null;
    }

    public xu2 getFocusOwner() {
        return this.u0;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        qc7 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (tt3.o0(((zu2) getFocusOwner()).f(6, null, new a6((byte) 22)), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public zv2 getFontFamilyResolver() {
        return (zv2) this.n1.getValue();
    }

    public yv2 getFontLoader() {
        return getComposeViewContext().r;
    }

    public final hi4 getFrameEndScheduler$ui() {
        return this.l0;
    }

    public t63 getGraphicsContext() {
        return this.G0;
    }

    public z83 getHapticFeedBack() {
        return getComposeViewContext().t;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((eq) this.Y0.e).K() || !this.p0.isEmpty();
    }

    public final uu9 getHostDefaultProvider() {
        uu9 uu9Var = this.r0;
        if (uu9Var != null) {
            return uu9Var;
        }
        uu9 uu9Var2 = new uu9();
        this.r0 = uu9Var2;
        return uu9Var2;
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public cr3 getInputModeManager() {
        cr3 cr3Var = this.p1;
        if (cr3Var == null) {
            cr3Var = new cr3(isInTouchMode() ? 1 : 2);
            this.p1 = cr3Var;
        }
        return cr3Var;
    }

    public final or3 getInsetsListener() {
        return this.z0;
    }

    public final k0a getInsetsWatcher() {
        return null;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.f1;
    }

    @Override // android.view.View, android.view.ViewParent
    public y64 getLayoutDirection() {
        return (y64) this.o1.getValue();
    }

    public vw4 getLocaleList() {
        return (vw4) this.P0.getValue();
    }

    public long getMeasureIteration() {
        if (this.Y0.b) {
            return 1L;
        }
        gq3.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public ml5 getModifierLocalManager() {
        return this.q1;
    }

    /* renamed from: getOutOfFrameExecutor, reason: merged with bridge method [inline-methods] */
    public rg m69getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public td6 getPlacementScope() {
        return new jz4(this, (byte) 1);
    }

    public final v13 getPlayNavigationSoundEffect$ui() {
        v13 v13Var = this.D1;
        if (v13Var != null) {
            return v13Var;
        }
        jg jgVar = new jg(this, (byte) 0);
        this.D1 = jgVar;
        return jgVar;
    }

    public pn6 getPointerIconService() {
        return this.M1;
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final ip3 m62getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.k0;
    }

    public sc7 getRectManager() {
        return this.C0;
    }

    public nh7 getRetainedValuesStore() {
        return this.o0;
    }

    public p74 getRoot() {
        return this.A0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n42 getSavedStateRegistry() {
        n42 n42Var = this.n0;
        if (n42Var != null) {
            return n42Var;
        }
        if1 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        qo7 qo7Var = composeViewContext.e;
        qo7Var.getClass();
        Object parent = getParent();
        parent.getClass();
        View view = (View) parent;
        Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view.getId());
        }
        String strM = u06.m("SaveableStateRegistry:", strValueOf);
        ya4 ya4VarF = qo7Var.f();
        Bundle bundleF = ya4VarF.F(strM);
        if (bundleF != null) {
            z76 z76Var = (z76) ((Parcelable) mj7.C0(bundleF, "androidx.compose.ui.platform.DisposableSaveableStateRegistry", x32.q(dd7.a(z76.class))));
            map = z76Var != null ? z76Var.X : null;
            if (map == null) {
                map = he2.X;
            }
        }
        byte b = 1;
        o22 o22Var = new o22(b);
        rb2 rb2Var = sn7.a;
        rn7 rn7Var = new rn7(map, o22Var);
        boolean z = 0;
        if (ya4VarF.L(strM) == null) {
            try {
                ya4VarF.O(strM, new nd1(rn7Var, b));
            } catch (IllegalArgumentException unused) {
                b = 0;
            }
            z = b;
        }
        n42 n42Var2 = new n42(rn7Var, new xu(z, (Object) ya4VarF, (Object) strM, (byte) 2));
        this.n0 = n42Var2;
        return n42Var2;
    }

    public final boolean getScrollCaptureInProgress() {
        aq7 aq7Var;
        if (Build.VERSION.SDK_INT >= 31 && (aq7Var = this.K1) != null && ((Boolean) aq7Var.a.getValue()).booleanValue()) {
            return true;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof rg) {
                return ((rg) parent).getScrollCaptureInProgress();
            }
        }
        return false;
    }

    public sw7 getSemanticsOwner() {
        return this.D0;
    }

    public r74 getSharedDrawScope() {
        return getComposeViewContext().v;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? op.a(this) : this.U0;
    }

    public s46 getSnapshotObserver() {
        return this.T0;
    }

    public kb8 getSoftwareKeyboardController() {
        e02 e02Var = this.m1;
        if (e02Var != null) {
            return e02Var;
        }
        e02 e02Var2 = new e02(getTextInputService());
        this.m1 = e02Var2;
        return e02Var2;
    }

    public ud8 getSoundEffect() {
        if1 composeViewContext = getComposeViewContext();
        cl clVar = composeViewContext.D;
        if (clVar != null) {
            return clVar;
        }
        cl clVar2 = new cl(composeViewContext.a);
        composeViewContext.D = clVar2;
        return clVar2;
    }

    public q69 getTextInputService() {
        q69 q69Var = this.k1;
        if (q69Var != null) {
            return q69Var;
        }
        q69 q69Var2 = new q69(getLegacyTextInputServiceAndroid());
        this.k1 = q69Var2;
        return q69Var2;
    }

    public c89 getTextToolbar() {
        ql qlVar = this.r1;
        if (qlVar != null) {
            return qlVar;
        }
        ql qlVar2 = new ql();
        new jm8(new x6(qlVar2, (byte) 7));
        this.r1 = qlVar2;
        return qlVar2;
    }

    public final wj7 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public fl9 getUriHandler() {
        if1 composeViewContext = getComposeViewContext();
        bm bmVar = composeViewContext.o;
        if (bmVar != null) {
            return bmVar;
        }
        bm bmVar2 = new bm(composeViewContext.a.getContext());
        composeViewContext.o = bmVar2;
        return bmVar2;
    }

    public cu9 getViewConfiguration() {
        return getComposeViewContext().u;
    }

    public xy9 getWindowInfo() {
        return getComposeViewContext().w;
    }

    public final ti9 get_uiMediaScope$ui() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x014a A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0162 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0174 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0177 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01af A[Catch: all -> 0x01ca, TryCatch #2 {all -> 0x01ca, blocks: (B:122:0x019b, B:126:0x01a7, B:128:0x01af, B:130:0x01b9, B:129:0x01b2), top: B:147:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01b2 A[Catch: all -> 0x01ca, TryCatch #2 {all -> 0x01ca, blocks: (B:122:0x019b, B:126:0x01a7, B:128:0x01af, B:130:0x01b9, B:129:0x01b2), top: B:147:0x019b }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e0 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f1 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0125 A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x012f A[Catch: all -> 0x002b, TryCatch #3 {all -> 0x002b, blocks: (B:4:0x0018, B:6:0x0021, B:14:0x0034, B:16:0x003e, B:22:0x004e, B:36:0x0078, B:38:0x007c, B:40:0x008b, B:41:0x0091, B:42:0x009c, B:51:0x00af, B:53:0x00b7, B:54:0x00c2, B:62:0x00d3, B:67:0x00e0, B:68:0x00e3, B:70:0x00e7, B:72:0x00ed, B:74:0x00f1, B:76:0x00f7, B:79:0x00ff, B:82:0x0107, B:83:0x0113, B:85:0x0119, B:87:0x011f, B:89:0x0125, B:91:0x012b, B:93:0x012f, B:94:0x0133, B:100:0x0146, B:102:0x014a, B:104:0x0151, B:111:0x0162, B:112:0x016c, B:114:0x0174, B:115:0x0177, B:116:0x017e, B:25:0x0056, B:31:0x0062, B:34:0x006a), top: B:149:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(MotionEvent motionEvent) throws Throwable {
        MotionEvent motionEvent2;
        boolean z;
        MotionEvent motionEvent3;
        int iG;
        ob3 ob3Var;
        rg rgVar;
        int pointerId;
        int action;
        boolean z2;
        ob3 ob3Var2;
        int actionMasked;
        rg rgVar2 = this;
        rgVar2.removeCallbacks(rgVar2.A1);
        try {
            B(motionEvent);
            rgVar2.g1 = true;
            rgVar2.r(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent4 = rgVar2.s1;
                boolean z3 = motionEvent4 != null && motionEvent4.getToolType(0) == 3;
                fl flVar = rgVar2.N0;
                try {
                    if (motionEvent4 != null) {
                        if ((motionEvent4.getSource() == motionEvent.getSource() && motionEvent4.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                            if (motionEvent4.getButtonState() != 0 || (actionMasked = motionEvent4.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                                motionEvent2 = motionEvent4;
                                if (!flVar.X) {
                                    sy4 sy4Var = (sy4) ((cj4) flVar.h0).X;
                                    int i = sy4Var.h0;
                                    Object[] objArr = sy4Var.Z;
                                    for (int i2 = 0; i2 < i; i2++) {
                                        objArr[i2] = null;
                                    }
                                    sy4Var.h0 = 0;
                                    sy4Var.X = false;
                                    ((ob3) flVar.Z).c();
                                }
                            } else if (motionEvent4.getActionMasked() != 10 && z3) {
                                rgVar2.H(motionEvent4, 10, motionEvent4.getEventTime(), true);
                                motionEvent2 = motionEvent4;
                            }
                            boolean z4 = motionEvent.getToolType(0) != 3;
                            if (!z3 && z4 && actionMasked2 != 3 && actionMasked2 != 9 && rgVar2.n(motionEvent, in6.X)) {
                                rgVar2.H(motionEvent, 9, motionEvent.getEventTime(), true);
                            }
                            z = (actionMasked2 == 8 || (motionEvent.getButtonState() == 0) || motionEvent2 == null || motionEvent2.isFromSource(4098)) ? false : true;
                            if (motionEvent2 != null) {
                                motionEvent2.recycle();
                            }
                            motionEvent3 = rgVar2.s1;
                            if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                                MotionEvent motionEvent5 = rgVar2.s1;
                                pointerId = motionEvent5 == null ? motionEvent5.getPointerId(0) : -1;
                                action = motionEvent.getAction();
                                pm5 pm5Var = rgVar2.M0;
                                if (action == 9 || motionEvent.getHistorySize() != 0) {
                                    if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                                        MotionEvent motionEvent6 = rgVar2.s1;
                                        float x = motionEvent6 == null ? motionEvent6.getX() : Float.NaN;
                                        MotionEvent motionEvent7 = rgVar2.s1;
                                        z2 = x == motionEvent.getX() || (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) != motionEvent.getY();
                                        MotionEvent motionEvent8 = rgVar2.s1;
                                        boolean z5 = (motionEvent8 == null ? motionEvent8.getEventTime() : -1L) == motionEvent.getEventTime();
                                        if (!z2 || z5) {
                                            if (pointerId >= 0) {
                                                pm5Var.c.delete(pointerId);
                                                pm5Var.b.delete(pointerId);
                                            }
                                            ob3Var2 = (ob3) flVar.Z;
                                            if (ob3Var2.d) {
                                                ob3Var2.g.a.g();
                                            } else {
                                                ob3Var2.d = true;
                                            }
                                        }
                                    }
                                } else if (pointerId >= 0) {
                                    pm5Var.c.delete(pointerId);
                                    pm5Var.b.delete(pointerId);
                                }
                            }
                            rgVar2.s1 = MotionEvent.obtainNoHistory(motionEvent);
                            if (z) {
                                try {
                                    rgVar2.H(motionEvent, 10, motionEvent.getEventTime(), true);
                                } catch (Throwable th) {
                                    th = th;
                                    Trace.endSection();
                                    throw th;
                                }
                            }
                            iG = G(motionEvent);
                            Trace.endSection();
                            if ((iG & 4) == 0 && z) {
                                ob3Var = (ob3) flVar.Z;
                                if (ob3Var.d) {
                                    ob3Var.g.a.g();
                                } else {
                                    ob3Var.d = true;
                                }
                                rgVar = this;
                                rgVar.H(motionEvent, 9, motionEvent.getEventTime(), true);
                            } else {
                                rgVar = this;
                            }
                            rgVar.g1 = false;
                            return iG;
                        }
                    }
                    Trace.endSection();
                    if ((iG & 4) == 0) {
                        ob3Var = (ob3) flVar.Z;
                        if (ob3Var.d) {
                        }
                        rgVar = this;
                        rgVar.H(motionEvent, 9, motionEvent.getEventTime(), true);
                    }
                    rgVar.g1 = false;
                    return iG;
                } catch (Throwable th2) {
                    th = th2;
                    rgVar2 = this;
                    rgVar2.g1 = false;
                    throw th;
                }
                motionEvent2 = motionEvent4;
                if (motionEvent.getToolType(0) != 3) {
                }
                if (!z3) {
                    rgVar2.H(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (actionMasked2 == 8) {
                }
                if (motionEvent2 != null) {
                }
                motionEvent3 = rgVar2.s1;
                if (motionEvent3 != null) {
                    MotionEvent motionEvent52 = rgVar2.s1;
                    if (motionEvent52 == null) {
                    }
                    action = motionEvent.getAction();
                    pm5 pm5Var2 = rgVar2.M0;
                    if (action == 9) {
                    }
                    if (motionEvent.getAction() == 0) {
                        MotionEvent motionEvent62 = rgVar2.s1;
                        if (motionEvent62 == null) {
                        }
                        MotionEvent motionEvent72 = rgVar2.s1;
                        if (motionEvent72 != null) {
                        }
                        if (x == motionEvent.getX()) {
                        }
                        MotionEvent motionEvent82 = rgVar2.s1;
                        if ((motionEvent82 == null ? motionEvent82.getEventTime() : -1L) == motionEvent.getEventTime()) {
                        }
                        if (!z2) {
                        }
                        if (pointerId >= 0) {
                        }
                        ob3Var2 = (ob3) flVar.Z;
                        if (ob3Var2.d) {
                        }
                    }
                }
                rgVar2.s1 = MotionEvent.obtainNoHistory(motionEvent);
                if (z) {
                }
                iG = G(motionEvent);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void k(p74 p74Var) {
        this.Y0.w(p74Var, false);
        dr5 dr5VarZ = p74Var.z();
        Object[] objArr = dr5VarZ.X;
        int i = dr5VarZ.Z;
        for (int i2 = 0; i2 < i; i2++) {
            k((p74) objArr[i2]);
        }
    }

    public final boolean n(MotionEvent motionEvent, in6 in6Var) {
        if (in6Var == in6.i0) {
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean o(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.s1) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        nh7 nh7Var;
        Object obj;
        super.onAttachedToWindow();
        if (!getRoot().H()) {
            getRoot().d(this);
        }
        setAttached(true);
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(ah.B());
        }
        or3 or3Var = this.z0;
        if (or3Var != null) {
            or3Var.onViewAttachedToWindow(this);
        }
        if (!this.I1) {
            getComposeViewContext().e();
        }
        int i = 0;
        this.I1 = false;
        k(getRoot());
        i(getRoot());
        getSnapshotObserver().a.d();
        rg rgVarM69getOutOfFrameExecutor = m69getOutOfFrameExecutor();
        if (rgVarM69getOutOfFrameExecutor == null) {
            qi0.p("Expected the view to be attached to window.");
            return;
        }
        rgVarM69getOutOfFrameExecutor.D(new dg(this, b));
        getComposeViewContext().d();
        if1 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        pu9 pu9Var = composeViewContext.f;
        hi4 hi4Var = this.l0;
        if (pu9Var == null || hi4Var == null) {
            nh7Var = null;
        } else {
            ou9 ou9VarD = ((td1) pu9Var).d();
            nu9 nu9Var = new nu9();
            op1 op1Var = op1.b;
            op1Var.getClass();
            aj0 aj0Var = new aj0(ou9VarD, nu9Var, op1Var);
            k21 k21VarA = dd7.a(ji4.class);
            String strB = k21VarA.b();
            if (strB == null) {
                qi0.n("Local and anonymous classes can not be ViewModels");
                return;
            }
            ji4 ji4Var = (ji4) aj0Var.z0(k21VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            yp5 yp5Var = ji4Var.b;
            Object objB = yp5Var.b(id);
            if (objB == null) {
                objB = new lq5(1);
                yp5Var.i(id, objB);
            }
            lq5 lq5Var = (lq5) objB;
            Object[] objArr = lq5Var.a;
            int i2 = lq5Var.b;
            while (true) {
                if (i >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                if (!((ii4) obj).c) {
                    break;
                } else {
                    i++;
                }
            }
            ii4 ii4Var = (ii4) obj;
            if (ii4Var == null) {
                ii4Var = new ii4();
                lq5Var.a(ii4Var);
            }
            ii4Var.c = true;
            this.m0 = ii4Var;
            nh7Var = ii4Var.b;
        }
        if (nh7Var == null) {
            nh7Var = u02.o0;
        }
        this.o0 = nh7Var;
        h13 h13Var = this.i1;
        if (h13Var != null) {
            h13Var.b(getComposeViewContext());
            this.i1 = null;
        }
        ei4 ei4VarG = getComposeViewContext().d().g();
        ei4VarG.a(this);
        ei4VarG.a(this.F0);
        getInputModeManager().a.setValue(new ar3(isInTouchMode() ? (byte) 1 : (byte) 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            qp.c(this);
        }
        mf autofillManager = getAutofillManager();
        if (autofillManager != null) {
            ((zu2) getFocusOwner()).g.a(autofillManager);
            getSemanticsOwner().d.a(autofillManager);
        }
        ((zu2) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        ry7 ry7Var = (ry7) this.l1.get();
        zj zjVar = (zj) (ry7Var != null ? ry7Var.b : null);
        if (zjVar == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        ry7 ry7Var2 = (ry7) zjVar.h0.get();
        zq3 zq3Var = (zq3) (ry7Var2 != null ? ry7Var2.b : null);
        return zq3Var != null && (zq3Var.e ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        J(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0190  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        ry7 ry7Var = (ry7) this.l1.get();
        zj zjVar = (zj) (ry7Var != null ? ry7Var.b : null);
        if (zjVar != null) {
            ry7 ry7Var2 = (ry7) zjVar.h0.get();
            zq3 zq3Var = (zq3) (ry7Var2 != null ? ry7Var2.b : null);
            if (zq3Var == null) {
                return null;
            }
            synchronized (zq3Var.c) {
                if (zq3Var.e) {
                    return null;
                }
                kc7 kc7VarA = zq3Var.a.a(editorInfo);
                x41 x41Var = new x41((Object) zq3Var, (byte) 26);
                InputConnection fx5Var = Build.VERSION.SDK_INT >= 34 ? new fx5(kc7VarA, x41Var) : new ex5(kc7VarA, x41Var);
                zq3Var.d.b(new yw9(fx5Var));
                return fx5Var;
            }
        }
        s69 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
        if (!legacyTextInputServiceAndroid.d) {
            return null;
        }
        ol3 ol3Var = legacyTextInputServiceAndroid.h;
        h69 h69Var = legacyTextInputServiceAndroid.g;
        int i2 = ol3Var.e;
        boolean z = ol3Var.a;
        int i3 = 4;
        int i4 = 3;
        if (i2 == 1) {
            i = z ? 6 : 0;
        } else if (i2 == 0) {
            i = 1;
        } else if (i2 == 2) {
            i = 2;
        } else if (i2 == 6) {
            i = 5;
        } else if (i2 == 5) {
            i = 7;
        } else if (i2 == 3) {
            i = 3;
        } else if (i2 == 4) {
            i = 4;
        } else {
            if (i2 != 7) {
                qi0.p("invalid ImeAction");
                return null;
            }
        }
        editorInfo.imeOptions = i;
        int i5 = ol3Var.d;
        byte b = 21;
        if (i5 == 1) {
            editorInfo.inputType = 1;
        } else {
            if (i5 != 2) {
                if (i5 == 3) {
                    editorInfo.inputType = 2;
                    i3 = 2;
                } else {
                    if (i5 == 4) {
                        editorInfo.inputType = 3;
                    } else {
                        i4 = 17;
                        if (i5 == 5) {
                            editorInfo.inputType = 17;
                        } else if (i5 == 6) {
                            i3 = 33;
                            editorInfo.inputType = 33;
                        } else if (i5 == 7) {
                            i3 = 129;
                            editorInfo.inputType = 129;
                        } else if (i5 == 8) {
                            editorInfo.inputType = 18;
                            i3 = 18;
                        } else if (i5 == 9) {
                            i3 = 8194;
                            editorInfo.inputType = 8194;
                        } else if (i5 == 10) {
                            i3 = 145;
                            editorInfo.inputType = 145;
                        } else if (i5 == 11) {
                            i3 = 113;
                            editorInfo.inputType = 113;
                        } else if (i5 == 12) {
                            i3 = 97;
                            editorInfo.inputType = 97;
                        } else if (i5 == 13) {
                            i3 = 49;
                            editorInfo.inputType = 49;
                        } else if (i5 == 14) {
                            i3 = 65;
                            editorInfo.inputType = 65;
                        } else if (i5 == 15) {
                            i3 = 81;
                            editorInfo.inputType = 81;
                        } else if (i5 == 16) {
                            i3 = 177;
                            editorInfo.inputType = 177;
                        } else if (i5 == 17) {
                            i3 = 193;
                            editorInfo.inputType = 193;
                        } else if (i5 == 18) {
                            editorInfo.inputType = 4;
                        } else {
                            i3 = 20;
                            if (i5 == 19) {
                                editorInfo.inputType = 20;
                            } else if (i5 == 20) {
                                i3 = 36;
                                editorInfo.inputType = 36;
                            } else if (i5 == 21) {
                                i3 = 4098;
                                editorInfo.inputType = 4098;
                            } else if (i5 == 22) {
                                i3 = 12290;
                                editorInfo.inputType = 12290;
                            } else if (i5 == 23) {
                                i3 = 8210;
                                editorInfo.inputType = 8210;
                            } else if (i5 == 24) {
                                i3 = 4114;
                                editorInfo.inputType = 4114;
                            } else {
                                if (i5 != 25) {
                                    qi0.p("Invalid Keyboard Type");
                                    return null;
                                }
                                i3 = 12306;
                                editorInfo.inputType = 12306;
                            }
                        }
                    }
                    i3 = i4;
                }
                if (!z && (i3 & 15) == 1) {
                    i3 |= 131072;
                    editorInfo.inputType = i3;
                    if (i2 == 1) {
                        editorInfo.imeOptions = 1073741824 | i;
                    }
                }
                if ((i3 & 15) == 1) {
                    int i6 = ol3Var.b;
                    if (i6 == 1) {
                        i3 |= 4096;
                        editorInfo.inputType = i3;
                    } else if (i6 == 2) {
                        i3 |= 8192;
                        editorInfo.inputType = i3;
                    } else if (i6 == 3) {
                        i3 |= 16384;
                        editorInfo.inputType = i3;
                    }
                    if (ol3Var.c) {
                        editorInfo.inputType = 32768 | i3;
                    }
                }
                long j = h69Var.b;
                int i7 = q79.c;
                editorInfo.initialSelStart = (int) (j >> 32);
                editorInfo.initialSelEnd = (int) (j & 4294967295L);
                n62.V(editorInfo, h69Var.a.Y);
                editorInfo.imeOptions |= 33554432;
                if (qd2.d()) {
                    qd2.a().g(editorInfo);
                }
                jc7 jc7Var = new jc7(legacyTextInputServiceAndroid.g, new tc7(legacyTextInputServiceAndroid, b), legacyTextInputServiceAndroid.h.c);
                legacyTextInputServiceAndroid.i.add(new WeakReference(jc7Var));
                return jc7Var;
            }
            editorInfo.inputType = 1;
            i |= Integer.MIN_VALUE;
            editorInfo.imeOptions = i;
        }
        i3 = 1;
        if (!z) {
            i3 |= 131072;
            editorInfo.inputType = i3;
            if (i2 == 1) {
            }
        }
        if ((i3 & 15) == 1) {
        }
        long j2 = h69Var.b;
        int i72 = q79.c;
        editorInfo.initialSelStart = (int) (j2 >> 32);
        editorInfo.initialSelEnd = (int) (j2 & 4294967295L);
        n62.V(editorInfo, h69Var.a.Y);
        editorInfo.imeOptions |= 33554432;
        if (qd2.d()) {
        }
        jc7 jc7Var2 = new jc7(legacyTextInputServiceAndroid.g, new tc7(legacyTextInputServiceAndroid, b), legacyTextInputServiceAndroid.h.c);
        legacyTextInputServiceAndroid.i.add(new WeakReference(jc7Var2));
        return jc7Var2;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        gh ghVar = this.F0;
        ghVar.getClass();
        eh.g(ghVar, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        ke0 ke0Var = this.E1;
        ke0Var.a = 0;
        ke0Var.b = true;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        ((GestureDetector) ke0Var.d).onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        or3 or3Var = this.z0;
        if (or3Var != null) {
            or3Var.onViewDetachedFromWindow(this);
        }
        View view = this.t0;
        if (l() && view != null) {
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            lq5 lq5Var = Q1;
            synchronized (lq5Var) {
                lq5Var.k(this);
            }
        }
        getComposeViewContext().b();
        v98 v98Var = getSnapshotObserver().a;
        dp5 dp5Var = v98Var.h;
        if (dp5Var != null) {
            dp5Var.b();
        }
        v98Var.a();
        ei4 ei4VarG = getComposeViewContext().d().g();
        ei4VarG.f(this.F0);
        ei4VarG.f(this);
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        ii4 ii4Var = this.m0;
        if (ii4Var != null) {
            ii4Var.c = false;
        }
        this.m0 = null;
        if (i >= 31) {
            qp.a(this);
        }
        mf autofillManager = getAutofillManager();
        if (autofillManager != null) {
            getSemanticsOwner().d.k(autofillManager);
            ((zu2) getFocusOwner()).g.k(autofillManager);
        }
        sc7 rectManager = getRectManager();
        rectManager.g = rectManager.d.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        sc7 rectManager2 = getRectManager();
        gg ggVar = rectManager2.i;
        if (ggVar != null) {
            rectManager2.b.removeCallbacks(ggVar);
            rectManager2.i = null;
        }
        ((zu2) getFocusOwner()).g.k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        zu2 zu2Var = (zu2) getFocusOwner();
        q42.S(zu2Var.c, true);
        if (zu2Var.g() != null) {
            sv2 sv2VarG = zu2Var.g();
            zu2Var.j(null);
            if (sv2VarG != null) {
                sv2VarG.s1(ov2.X, ov2.Z);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.f1 = 0L;
        K();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        J(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.f1 = 0L;
            this.Y0.m(this.F1);
            this.W0 = null;
            K();
            pm pmVar = this.V0;
            if (pmVar != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                pmVar.layout(0, 0, i3 - i, i4 - i2);
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ro2 ro2Var = this.Y0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!getRoot().H()) {
                getRoot().d(this);
            }
            if (!isAttachedToWindow()) {
                k(getRoot());
            }
            long jD = d(i);
            long jD2 = d(i2);
            long jY = s55.y((int) (jD >>> 32), (int) (jD & 4294967295L), (int) (jD2 >>> 32), (int) (4294967295L & jD2));
            qi1 qi1Var = this.W0;
            if (qi1Var == null) {
                this.W0 = new qi1(jY);
                this.X0 = false;
            } else if (!qi1.b(qi1Var.a, jY)) {
                this.X0 = true;
            }
            ro2Var.y(jY);
            ro2Var.o();
            setMeasuredDimension(getRoot().K0.p.X, getRoot().K0.p.Y);
            pm pmVar = this.V0;
            if (pmVar != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                pmVar.measure(View.MeasureSpec.makeMeasureSpec(getRoot().K0.p.X, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().K0.p.Y, 1073741824));
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure == null || this.J1) {
            return;
        }
        z(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        on6 on6Var;
        int toolType = motionEvent.getToolType(i);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (on6Var = ((ng) getPointerIconService()).a) == null) ? super.onResolvePointerIcon(motionEvent, i) : jp.c(getContext(), on6Var);
    }

    @Override // defpackage.qw1
    public final void onResume(bi4 bi4Var) {
        et0 et0VarS;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(ah.B());
        }
        ii4 ii4Var = this.m0;
        if (ii4Var != null) {
            hi4 hi4Var = this.l0;
            hi4Var.getClass();
            v55 v55Var = (v55) ii4Var.a.Y;
            if (!v55Var.X || v55Var.Z) {
                return;
            }
            try {
                et0VarS = ((r1a) hi4Var).a.s(new il1(ii4Var, (byte) 21));
            } catch (CancellationException unused) {
                if (!v55Var.Y) {
                    if (v55Var.Z) {
                        rt6.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    v55Var.a();
                    v55Var.Z = true;
                }
                et0VarS = null;
            }
            et0 et0Var = ii4Var.d;
            if (et0Var != null) {
                et0Var.cancel();
            }
            ii4Var.d = et0VarS;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.j0) {
            int[] iArr = su2.a;
            y64 y64Var = y64.X;
            y64 y64Var2 = i != 0 ? i != 1 ? null : y64.Y : y64Var;
            if (y64Var2 != null) {
                y64Var = y64Var2;
            }
            setLayoutDirection(y64Var);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        aq7 aq7Var;
        if (Build.VERSION.SDK_INT < 31 || (aq7Var = this.K1) == null) {
            return;
        }
        aq7Var.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        K();
    }

    @Override // defpackage.qw1
    public final void onStop(bi4 bi4Var) {
        ii4 ii4Var = this.m0;
        if (ii4Var != null) {
            v55 v55Var = (v55) ii4Var.a.Y;
            if (v55Var.X && !v55Var.Z) {
                et0 et0Var = ii4Var.d;
                if (et0Var != null) {
                    et0Var.cancel();
                }
                ii4Var.d = null;
                return;
            }
            if (v55Var.Y) {
                return;
            }
            if (!v55Var.Z) {
                rt6.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!v55Var.h0.i()) {
                rt6.a("Attempted to start retaining exited values with pending exited values");
            }
            v55Var.Z = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        getInputModeManager().a.setValue(new ar3(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        gh ghVar = this.F0;
        ghVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (tt3.o0(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            eh.b(ghVar, longSparseArray);
        } else {
            ghVar.X.post(new fb((Object) ghVar, (Object) longSparseArray, (byte) 2));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zB;
        this.H1 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zB = ah.B())) {
            return;
        }
        setShowLayoutBounds(zB);
        i(getRoot());
    }

    public final void p(float[] fArr) {
        A();
        l75.f(fArr, this.d1);
        ah.K(fArr, Float.intBitsToFloat((int) (this.h1 >> 32)), Float.intBitsToFloat((int) (this.h1 & 4294967295L)), this.b1);
    }

    public final long q(long j) {
        A();
        long jB = l75.b(j, this.d1);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.h1 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.h1 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    public final void r(boolean z) {
        ro2 ro2Var = this.Y0;
        if (((eq) ro2Var.e).K() || ((dr5) ((ya4) ro2Var.f).X).Z != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (ro2Var.m(z ? this.F1 : this.G1)) {
                    requestLayout();
                }
                ro2Var.c(false);
                getRectManager().a();
                if (this.L0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.L0 = false;
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        byte b = 1;
        if (!isFocused()) {
            du2 du2VarD = su2.d(i);
            int i2 = du2VarD != null ? du2VarD.a : 7;
            Boolean boolF = ((zu2) getFocusOwner()).f(i2, rect != null ? new qc7(rect.left, rect.top, rect.right, rect.bottom) : null, new hg(i2, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!tt3.o0(boolF, bool)) {
                if (!tt3.o0(((zu2) getFocusOwner()).f(i2, null, new hg(i2, b)), bool)) {
                    if (hasFocus() && (i2 == 1 || i2 == 2)) {
                        return ((zu2) getFocusOwner()).i(i2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(p74 p74Var, long j) {
        ro2 ro2Var = this.Y0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            ro2Var.n(p74Var, j);
            if (!((eq) ro2Var.e).K()) {
                ro2Var.c(false);
                getRectManager().a();
                this.G1.a();
                if (this.L0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.L0 = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.E0.k0 = j;
    }

    public final void setComposeViewContext(if1 if1Var) {
        if (getCoroutineContext() != if1Var.c().j() && !((jq5) getRoot().n()).isEmpty()) {
            gq3.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        z88 z88VarC = ww6.c();
        h13 h13VarE = z88VarC != null ? z88VarC.e() : null;
        z88 z88VarG = ww6.g(z88VarC);
        try {
            if1 if1Var2 = get_composeViewContext();
            if (if1Var != if1Var2) {
                if (isAttachedToWindow()) {
                    if1Var2.b();
                    if1Var.e();
                }
                set_composeViewContext(if1Var);
                setCoroutineContext(if1Var.c().j());
            }
        } finally {
            ww6.v(z88VarC, z88VarG, h13VarE);
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.I1 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.O0.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(gh ghVar) {
        this.F0 = ghVar;
    }

    public void setCoroutineContext(zl1 zl1Var) {
        this.v0 = zl1Var;
    }

    public final void setFrameEndScheduler$ui(hi4 hi4Var) {
        this.l0 = hi4Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.f1 = j;
    }

    public final void setOnReadyForComposition(h13 h13Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.I1) {
            h13Var.b(getComposeViewContext());
        } else {
            this.i1 = h13Var;
        }
    }

    public final void setPlayNavigationSoundEffect$ui(v13 v13Var) {
        this.D1 = v13Var;
    }

    /* renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m63setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(ip3 ip3Var) {
        this.k0 = ip3Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.U0 = z;
    }

    public void setUncaughtExceptionHandler(wj7 wj7Var) {
        this.Y0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final boolean t(int i) {
        if (i != 7 && i != 8) {
            Integer numC = su2.c(i);
            if (numC == null) {
                throw wl1.e("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            sv2 sv2VarG = ((zu2) getFocusOwner()).g();
            if (sv2VarG == null) {
                qi0.p("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numC2 = su2.c(i);
            if (numC2 == null) {
                throw wl1.e("Invalid focus direction");
            }
            int iIntValue2 = numC2.intValue();
            du9 du9Var = eh9.A0(sv2VarG).s0;
            View interopView = du9Var != null ? du9Var.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !ah.x(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return su2.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b5, code lost:
    
        r4.m(0, r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        lq5 lq5Var;
        Object[] objArr;
        if (this.S0) {
            v98 v98Var = getSnapshotObserver().a;
            r46 r46Var = new r46((byte) 4);
            synchronized (v98Var.g) {
                try {
                    dr5 dr5Var = v98Var.f;
                    int i = dr5Var.Z;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = dr5Var.X;
                        if (i2 >= i) {
                            break;
                        }
                        u98 u98Var = (u98) objArr[i2];
                        u98Var.g(r46Var);
                        if (!(u98Var.a().e != 0)) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = dr5Var.X;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    dr5Var.Z = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.S0 = false;
        }
        pm pmVar = this.V0;
        if (pmVar != null) {
            c(pmVar);
        }
        mf autofillManager = getAutofillManager();
        if (autofillManager != null) {
            zp5 zp5Var = autofillManager.l0;
            if (zp5Var.d == 0 && autofillManager.m0) {
                autofillManager.X.K().commit();
                autofillManager.m0 = false;
            }
            if (zp5Var.d != 0) {
                autofillManager.m0 = true;
            }
        }
        loop1: while (this.v1.j() && this.v1.g(0) != null) {
            int i5 = this.v1.b;
            int i6 = 0;
            while (true) {
                lq5 lq5Var2 = this.v1;
                if (i6 < i5) {
                    f13 f13Var = (f13) lq5Var2.g(i6);
                    lq5Var = this.v1;
                    if (i6 < 0 || i6 >= lq5Var.b) {
                        break loop1;
                    }
                    Object[] objArr3 = lq5Var.a;
                    Object obj = objArr3[i6];
                    objArr3[i6] = null;
                    if (f13Var != null) {
                        f13Var.a();
                    }
                    i6++;
                }
            }
            lq5Var.o(i6);
            throw null;
        }
    }

    public final void v(p74 p74Var) {
        zg zgVar = this.E0;
        zgVar.z0 = true;
        if (zgVar.q()) {
            zgVar.r(p74Var);
        }
        gh ghVar = this.F0;
        ghVar.j0 = true;
        if (ghVar.d()) {
            ghVar.k0.b(dj9.a);
        }
    }

    public final void w(p74 p74Var, boolean z, boolean z2, boolean z3) {
        p74 p74VarU;
        p74 p74VarU2;
        ro2 ro2Var = this.Y0;
        if (!z) {
            if (ro2Var.w(p74Var, z2) && z3) {
                E(p74Var);
                return;
            }
            return;
        }
        eq eqVar = (eq) ro2Var.e;
        p74 p74Var2 = p74Var.l0;
        t74 t74Var = p74Var.K0;
        if (p74Var2 == null) {
            gq3.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = t74Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    k91.d();
                    return;
                }
                if (!t74Var.e || z2) {
                    t74Var.e = true;
                    t74Var.p.z0 = true;
                    if (p74Var.U0) {
                        return;
                    }
                    if ((tt3.o0(p74Var.J(), Boolean.TRUE) || ro2.j(p74Var)) && ((p74VarU = p74Var.u()) == null || !p74VarU.K0.e)) {
                        eqVar.m(p74Var, du3.X);
                    } else if ((p74Var.I() || ro2.k(p74Var)) && ((p74VarU2 = p74Var.u()) == null || !p74VarU2.q())) {
                        eqVar.m(p74Var, du3.Z);
                    }
                    if (ro2Var.c || !z3) {
                        return;
                    }
                    E(p74Var);
                    return;
                }
                return;
            }
        }
        ((dr5) ro2Var.h).b(new y75(p74Var, true, z2));
    }

    public final void x(p74 p74Var, boolean z, boolean z2) {
        t74 t74Var = p74Var.K0;
        du3 du3Var = du3.h0;
        ro2 ro2Var = this.Y0;
        if (!z) {
            ro2Var.getClass();
            int iOrdinal = t74Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                k91.d();
                return;
            }
            p74 p74VarU = p74Var.u();
            boolean z3 = p74VarU == null || p74VarU.I();
            if (!z2) {
                if (p74Var.q()) {
                    return;
                }
                if (p74Var.p() && p74Var.I() == z3 && p74Var.I() == t74Var.p.y0) {
                    return;
                }
            }
            a85 a85Var = t74Var.p;
            a85Var.A0 = true;
            a85Var.B0 = true;
            if (!p74Var.U0 && a85Var.y0 && z3) {
                if ((p74VarU == null || !p74VarU.p()) && (p74VarU == null || !p74VarU.q())) {
                    ((eq) ro2Var.e).m(p74Var, du3Var);
                }
                if (ro2Var.c) {
                    return;
                }
                E(null);
                return;
            }
            return;
        }
        eq eqVar = (eq) ro2Var.e;
        int iOrdinal2 = t74Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    k91.d();
                    return;
                }
            }
        }
        if ((t74Var.e || t74Var.f) && !z2) {
            return;
        }
        t74Var.f = true;
        t74Var.g = true;
        a85 a85Var2 = t74Var.p;
        a85Var2.A0 = true;
        a85Var2.B0 = true;
        if (p74Var.U0) {
            return;
        }
        p74 p74VarU2 = p74Var.u();
        if (tt3.o0(p74Var.J(), Boolean.TRUE) && ((p74VarU2 == null || !p74VarU2.K0.e) && (p74VarU2 == null || !p74VarU2.K0.f))) {
            eqVar.m(p74Var, du3.Y);
        } else if (p74Var.I() && ((p74VarU2 == null || !p74VarU2.p()) && (p74VarU2 == null || !p74VarU2.q()))) {
            eqVar.m(p74Var, du3Var);
        }
        if (ro2Var.c) {
            return;
        }
        E(null);
    }

    public final void y() {
        zg zgVar = this.E0;
        zgVar.z0 = true;
        Handler handler = zgVar.h0.getHandler();
        if (zgVar.q() && !zgVar.K0 && handler != null) {
            zgVar.K0 = true;
            handler.post(zgVar.M0);
        }
        gh ghVar = this.F0;
        ghVar.j0 = true;
        Handler handler2 = ghVar.X.getHandler();
        if (!ghVar.d() || ghVar.p0 || handler2 == null) {
            return;
        }
        ghVar.p0 = true;
        handler2.post(ghVar.q0);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(ViewStructure viewStructure) {
        mf autofillManager = getAutofillManager();
        if (autofillManager != null) {
            p74 p74Var = autofillManager.Y.a;
            AutofillId autofillId = autofillManager.k0;
            String str = autofillManager.i0;
            sc7 sc7Var = autofillManager.h0;
            o42.k0(viewStructure, p74Var, autofillId, str, sc7Var);
            Object[] objArr = kx5.a;
            lq5 lq5Var = new lq5(2);
            lq5Var.a(p74Var);
            lq5Var.a(viewStructure);
            while (lq5Var.j()) {
                Object objL = lq5Var.l(lq5Var.b - 1);
                objL.getClass();
                ViewStructure viewStructure2 = (ViewStructure) objL;
                Object objL2 = lq5Var.l(lq5Var.b - 1);
                objL2.getClass();
                jq5 jq5Var = (jq5) ((p74) objL2).n();
                int i = ((dr5) jq5Var.Y).Z;
                for (int i2 = 0; i2 < i; i2++) {
                    p74 p74Var2 = (p74) jq5Var.get(i2);
                    if (!p74Var2.U0 && p74Var2.H() && p74Var2.I()) {
                        lw7 lw7VarW = p74Var2.w();
                        if (lw7VarW != null) {
                            tq5 tq5Var = lw7VarW.X;
                            if (tq5Var.b(kw7.g) || tq5Var.b(kw7.h) || tq5Var.b(tw7.r) || tq5Var.b(tw7.s) || (Build.VERSION.SDK_INT >= 34 && tq5Var.b(y06.x))) {
                                ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                o42.k0(viewStructureNewChild, p74Var2, autofillId, str, sc7Var);
                                lq5Var.a(p74Var2);
                                lq5Var.a(viewStructureNewChild);
                            } else {
                                lq5Var.a(p74Var2);
                                lq5Var.a(viewStructure2);
                            }
                        }
                    }
                }
            }
        }
        lf autofill = getAutofill();
        if (autofill != null) {
            l40 l40Var = autofill.b;
            LinkedHashMap linkedHashMap = l40Var.a;
            LinkedHashMap linkedHashMap2 = l40Var.a;
            if (linkedHashMap.isEmpty()) {
                return;
            }
            int iAddChildCount = viewStructure.addChildCount(linkedHashMap2.size());
            Iterator it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (entry.getValue() != null) {
                    df5.b();
                    return;
                }
                ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                viewStructureNewChild2.setAutofillId(autofill.c, iIntValue);
                viewStructureNewChild2.setId(iIntValue, autofill.a.getContext().getPackageName(), null, null);
                viewStructureNewChild2.setAutofillType(1);
                throw null;
            }
        }
    }

    public lf getAutofill() {
        return this.Q0;
    }

    public mf getAutofillManager() {
        return this.R0;
    }

    public wh getDragAndDropManager() {
        return this.w0;
    }

    public yp5 getLayoutNodes() {
        return this.B0;
    }

    public ti9 getUiMediaScope() {
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    public static /* synthetic */ void getAndroidViewsHandler$ui$annotations() {
    }

    @y02
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    public static /* synthetic */ void getPlayNavigationSoundEffect$ui$annotations() {
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m61getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    @y02
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getUiMediaScope$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public static /* synthetic */ void get_uiMediaScope$ui$annotations() {
    }

    public xj7 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(wj7 wj7Var) {
    }

    public final void set_uiMediaScope$ui(ti9 ti9Var) {
    }
}
