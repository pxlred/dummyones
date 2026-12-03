package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class y0 extends ViewGroup {
    public WeakReference h0;
    public IBinder i0;
    public p1a j0;
    public ag1 k0;
    public if1 l0;
    public dv8 m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;

    public y0(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ni niVar = new ni(this, (byte) 1);
        addOnAttachStateChangeListener(niVar);
        w57 w57Var = new w57((byte) 19);
        x32.u(this).a.add(w57Var);
        this.m0 = new dv8(this, niVar, w57Var, (byte) 5);
    }

    private final void setParentContext(ag1 ag1Var) {
        if (this.k0 != ag1Var) {
            this.k0 = ag1Var;
            if (ag1Var != null) {
                this.h0 = null;
            }
            p1a p1aVar = this.j0;
            if (p1aVar != null) {
                p1aVar.a();
                this.j0 = null;
                if (isAttachedToWindow()) {
                    g();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.i0 != iBinder) {
            this.i0 = iBinder;
            this.h0 = null;
        }
    }

    public abstract void a(int i, lf1 lf1Var);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        d();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.l0 == null) {
                rg rgVar = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof rg) {
                        rgVar = (rg) childAt;
                    }
                }
                if (rgVar != null) {
                    rgVar.setComposeViewContext(l(sg0.I(this), rgVar.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                g();
            }
        }
    }

    public final void d() {
        if (this.o0) {
            return;
        }
        w57.p(u06.n("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported"));
    }

    public final void e() {
        if1 if1Var;
        if (this.k0 != null || isAttachedToWindow() || ((if1Var = this.l0) != null && if1Var.a.isAttachedToWindow())) {
            g();
        } else {
            qi0.p("createComposition requires a previous call to createComposition(ComposeViewContext), a parent reference, or the View to be attached to a window. Attach the View or call setParentCompositionReference.");
        }
    }

    public final void f() {
        View childAt = getChildAt(0);
        rg rgVar = childAt instanceof rg ? (rg) childAt : null;
        if (rgVar != null && rgVar.I1) {
            rgVar.getComposeViewContext().b();
            rgVar.I1 = false;
        }
        p1a p1aVar = this.j0;
        if (p1aVar != null) {
            p1aVar.a();
        }
        this.j0 = null;
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        if (this.j0 == null) {
            boolean z = false;
            Object[] objArr = 0;
            try {
                this.o0 = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    if1 if1VarJ = this.l0;
                    if (if1VarJ == null) {
                        if1VarJ = j();
                    }
                    this.j0 = s1a.a(this, if1VarJ, new ce1(1003123809, true, new w0(this, objArr == true ? 1 : 0)));
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } finally {
                this.o0 = false;
            }
        }
    }

    /* renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m74getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(R.id.auto_clear_focus_behavior_tag);
        q20 q20Var = tag instanceof q20 ? (q20) tag : null;
        if (q20Var != null) {
            return q20Var.a;
        }
        return 1;
    }

    public final if1 getComposeViewContext$ui() {
        return this.l0;
    }

    public final boolean getHasComposition() {
        return this.j0 != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.n0;
    }

    public void h(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void i(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.p0 || super.isTransitionGroup();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final if1 j() {
        if1 composeViewContext;
        pu9 pu9Var;
        pu9 pu9Var2 = null;
        if (getChildCount() == 0) {
            composeViewContext = null;
        } else {
            View childAt = getChildAt(0);
            rg rgVar = childAt instanceof rg ? (rg) childAt : null;
            if (rgVar != null) {
                composeViewContext = rgVar.getComposeViewContext();
            }
        }
        View viewI = sg0.I(this);
        if1 if1VarS = sg0.S(viewI);
        if (if1VarS != null) {
            return l(viewI, if1VarS);
        }
        ag1 ag1VarK = k();
        bi4 bi4VarE = jp8.e(viewI);
        if (bi4VarE == null) {
            bi4VarE = composeViewContext != null ? composeViewContext.d() : null;
            if (bi4VarE == null) {
                qi0.p("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
                return null;
            }
        }
        bi4 bi4Var = bi4VarE;
        qo7 qo7VarI = c0a.i(viewI);
        if (qo7VarI == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                qo7VarI = composeViewContext.e;
                qo7VarI.getClass();
            } else {
                qo7VarI = null;
            }
            if (qo7VarI == null) {
                qi0.p("Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return null;
            }
        }
        qo7 qo7Var = qo7VarI;
        pu9 pu9VarE = lp8.e(viewI);
        if (pu9VarE == null) {
            if (composeViewContext != null) {
                composeViewContext.g();
                pu9Var2 = composeViewContext.f;
            }
            pu9Var = pu9Var2;
        } else {
            pu9Var = pu9VarE;
        }
        if1 if1Var = new if1(sg0.S(sg0.I(viewI)), viewI, ag1VarK, bi4Var, qo7Var, pu9Var);
        viewI.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(if1Var));
        return if1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Type inference failed for: r0v0, types: [ag1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [ag1] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [ag1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [fc7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ag1 k() {
        ag1 ag1Var;
        fc7 fc7VarA = this.k0;
        if (fc7VarA == 0) {
            fc7VarA = u0a.a(this);
            if (fc7VarA == 0) {
                Object parent = getParent();
                fc7VarA = fc7VarA;
                while (fc7VarA == 0 && (parent instanceof View)) {
                    View view = (View) parent;
                    ag1 ag1VarA = u0a.a(view);
                    parent = lo8.d(view);
                    fc7VarA = ag1VarA;
                }
            }
            cc7 cc7Var = cc7.Y;
            if (fc7VarA != 0) {
                Object obj = (!(fc7VarA instanceof fc7) || ((cc7) fc7VarA.u.getValue()).compareTo(cc7Var) > 0) ? fc7VarA : null;
                if (obj != null) {
                    this.h0 = new WeakReference(obj);
                }
            } else {
                fc7VarA = 0;
            }
            if (fc7VarA == 0) {
                WeakReference weakReference = this.h0;
                if (weakReference == null || (ag1Var = (ag1) weakReference.get()) == null) {
                    fc7VarA = 0;
                    if (fc7VarA == 0) {
                        fc7VarA = u0a.b(this);
                        Object obj2 = ((cc7) fc7VarA.u.getValue()).compareTo(cc7Var) > 0 ? fc7VarA : null;
                        if (obj2 != null) {
                            this.h0 = new WeakReference(obj2);
                        }
                    }
                } else {
                    boolean z = ag1Var instanceof fc7;
                    fc7VarA = ag1Var;
                    if (z) {
                        int iCompareTo = ((cc7) ((fc7) ag1Var).u.getValue()).compareTo(cc7Var);
                        fc7VarA = ag1Var;
                        if (iCompareTo <= 0) {
                        }
                    }
                    if (fc7VarA == 0) {
                    }
                }
            }
        }
        return fc7VarA;
    }

    public final if1 l(View view, if1 if1Var) {
        ag1 ag1VarK = k();
        bi4 bi4VarE = jp8.e(view);
        pu9 pu9VarE = lp8.e(view);
        qo7 qo7VarI = c0a.i(view);
        if (ag1VarK == if1Var.c() && bi4VarE == if1Var.d()) {
            if1Var.g();
            if (pu9VarE == if1Var.f) {
                if1Var.g();
                qo7 qo7Var = if1Var.e;
                qo7Var.getClass();
                if (qo7VarI == qo7Var) {
                    return if1Var;
                }
            }
        }
        if (ag1VarK.j() != if1Var.c().j()) {
            f();
        }
        if (bi4VarE == null) {
            bi4VarE = if1Var.d();
        }
        bi4 bi4Var = bi4VarE;
        if (qo7VarI == null) {
            if1Var.g();
            qo7VarI = if1Var.e;
            qo7VarI.getClass();
        }
        if1 if1Var2 = new if1(if1Var, view, ag1VarK, bi4Var, qo7VarI, pu9VarE);
        view.setTag(R.id.androidx_compose_ui_view_compose_view_context, new WeakReference(if1Var2));
        return if1Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tq5 tq5Var = u0a.a;
        Object objD = lo8.d(this);
        View view = this;
        while (objD instanceof View) {
            View view2 = (View) objD;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            objD = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new x0((Object) this, (byte) 0));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        h(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        g();
        i(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m75setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(R.id.auto_clear_focus_behavior_tag, new q20(i));
    }

    public final void setComposeViewContext$ui(if1 if1Var) {
        if (this.l0 != if1Var) {
            if (if1Var == null) {
                f();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                rg rgVar = childAt instanceof rg ? (rg) childAt : null;
                if (rgVar != null) {
                    if (rgVar.getCoroutineContext() != if1Var.c().j()) {
                        f();
                    }
                    rgVar.setComposeViewContext(if1Var);
                }
            }
            this.l0 = if1Var;
        }
    }

    public final void setParentCompositionContext(ag1 ag1Var) {
        setParentContext(ag1Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.n0 = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((rg) ((p46) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.p0 = true;
    }

    public final void setViewCompositionStrategy(bu9 bu9Var) {
        dv8 dv8Var = this.m0;
        if (dv8Var != null) {
            dv8Var.a();
        }
        ((tm8) bu9Var).getClass();
        ni niVar = new ni(this, (byte) 1);
        addOnAttachStateChangeListener(niVar);
        w57 w57Var = new w57((byte) 19);
        x32.u(this).a.add(w57Var);
        this.m0 = new dv8(this, niVar, w57Var, (byte) 5);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        d();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        d();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        d();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d();
        super.addView(view, i, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
