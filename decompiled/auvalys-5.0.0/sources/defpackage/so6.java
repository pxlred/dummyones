package defpackage;

import ai.onnxruntime.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class so6 extends y0 {
    public static final vg6 K0 = new vg6(21);
    public final e86 A0;
    public final e86 B0;
    public qs3 C0;
    public final j12 D0;
    public final Rect E0;
    public final v98 F0;
    public rp G0;
    public final e86 H0;
    public boolean I0;
    public final int[] J0;
    public f13 q0;
    public wo6 r0;
    public String s0;
    public final View t0;
    public final boolean u0;
    public final r24 v0;
    public final WindowManager w0;
    public final WindowManager.LayoutParams x0;
    public vo6 y0;
    public y64 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public so6(f13 f13Var, wo6 wo6Var, String str, View view, r02 r02Var, vo6 vo6Var, UUID uuid, boolean z) {
        IBinder iBinder;
        super(view.getContext());
        int i = Build.VERSION.SDK_INT;
        byte b = 28;
        r24 uo6Var = i >= 30 ? new uo6(b) : i >= 29 ? new to6(b) : new r24(b);
        this.q0 = f13Var;
        this.r0 = wo6Var;
        this.s0 = str;
        this.t0 = view;
        this.u0 = z;
        this.v0 = uo6Var;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.w0 = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        wo6 wo6Var2 = this.r0;
        boolean zB = mk.b(view);
        boolean z2 = wo6Var2.b;
        int i2 = wo6Var2.a;
        if (z2 && zB) {
            i2 |= 8192;
        } else if (z2 && !zB) {
            i2 &= -8193;
        }
        layoutParams.flags = i2;
        if (i >= 31 && !Float.isNaN(this.r0.h)) {
            qo6.a.a(layoutParams, r02Var.M0(this.r0.h));
        }
        byte b2 = 2;
        if (!Float.isNaN(this.r0.i)) {
            float f = this.r0.i;
            int i3 = layoutParams.flags;
            if (f > 0.0f) {
                layoutParams.flags = i3 | 2;
                layoutParams.dimAmount = f;
            } else {
                layoutParams.flags = i3 & (-3);
                layoutParams.dimAmount = 0.0f;
            }
        }
        wo6 wo6Var3 = this.r0;
        layoutParams.type = wo6Var3.f;
        IBinder iBinder2 = wo6Var3.g;
        ViewGroup.LayoutParams layoutParams2 = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams3 = layoutParams2 instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams2 : null;
        IBinder applicationWindowToken = view.getApplicationWindowToken();
        if (layoutParams3 == null) {
            iBinder = null;
        } else {
            int i4 = layoutParams3.type;
            layoutParams3 = (1000 > i4 || i4 >= 2000) ? null : layoutParams3;
            if (layoutParams3 != null) {
                iBinder = layoutParams3.token;
            }
        }
        layoutParams.token = iBinder2 == null ? iBinder == null ? applicationWindowToken : iBinder : iBinder2;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(R.string.default_popup_window_title));
        this.x0 = layoutParams;
        this.y0 = vo6Var;
        this.z0 = y64.X;
        this.A0 = n62.N(null);
        this.B0 = n62.N(null);
        this.D0 = o98.b(new vy5(this, (byte) 9));
        this.E0 = new Rect();
        this.F0 = new v98(new ek(this, b2));
        setId(android.R.id.content);
        setTag(R.id.view_tree_lifecycle_owner, jp8.e(view));
        setTag(R.id.view_tree_view_model_store_owner, lp8.e(view));
        setTag(R.id.view_tree_saved_state_registry_owner, c0a.i(view));
        setTag(R.id.compose_view_saveable_id_tag, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(r02Var.D0(8.0f));
        setOutlineProvider(new i22((byte) 1));
        this.H0 = n62.N(dt1.c);
        this.J0 = new int[2];
    }

    private final v13 getContent() {
        return (v13) this.H0.getValue();
    }

    private final qs3 getDisplayBounds() {
        int i = this.r0.a & 512;
        View view = this.t0;
        Rect rect = this.E0;
        r24 r24Var = this.v0;
        if (i == 0) {
            r24Var.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            r24Var.z(view, rect);
        }
        return new qs3(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final x64 getParentLayoutCoordinates() {
        return (x64) this.B0.getValue();
    }

    public static final boolean m(so6 so6Var) {
        x64 parentLayoutCoordinates = so6Var.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.N()) {
            parentLayoutCoordinates = null;
        }
        return (parentLayoutCoordinates == null || so6Var.m71getPopupContentSizebOM6tXw() == null) ? false : true;
    }

    private final void setContent(v13 v13Var) {
        this.H0.setValue(v13Var);
    }

    private final void setParentLayoutCoordinates(x64 x64Var) {
        this.B0.setValue(x64Var);
    }

    @Override // defpackage.y0
    public final void a(int i, lf1 lf1Var) {
        b33 b33Var = (b33) lf1Var;
        b33Var.c0(-857613600);
        int i2 = (b33Var.i(this) ? 4 : 2) | i;
        if (b33Var.S(i2 & 1, (i2 & 3) != 2)) {
            getContent().l(b33Var, 0);
        } else {
            b33Var.V();
        }
        zb7 zb7VarU = b33Var.u();
        if (zb7VarU != null) {
            zb7VarU.d = new gk5(this, i, (byte) 5);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.r0.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                f13 f13Var = this.q0;
                if (f13Var != null) {
                    f13Var.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.D0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.x0;
    }

    public final y64 getParentLayoutDirection() {
        return this.z0;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final us3 m71getPopupContentSizebOM6tXw() {
        return (us3) this.A0.getValue();
    }

    public final vo6 getPositionProvider() {
        return this.y0;
    }

    @Override // defpackage.y0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.I0;
    }

    public final String getTestTag() {
        return this.s0;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    @Override // defpackage.y0
    public final void h(boolean z, int i, int i2, int i3, int i4) {
        super.h(z, i, i2, i3, i4);
        this.r0.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.x0;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.v0.getClass();
        this.w0.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.y0
    public final void i(int i, int i2) {
        this.r0.getClass();
        qs3 displayBounds = getDisplayBounds();
        super.i(View.MeasureSpec.makeMeasureSpec(displayBounds.c - displayBounds.a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.d - displayBounds.b, Integer.MIN_VALUE));
    }

    public final void n(ag1 ag1Var, v13 v13Var) {
        setParentCompositionContext(ag1Var);
        setContent(v13Var);
        this.I0 = true;
    }

    public final void o(f13 f13Var, wo6 wo6Var, String str, y64 y64Var, r02 r02Var) {
        int i;
        this.q0 = f13Var;
        this.s0 = str;
        if (!tt3.o0(this.r0, wo6Var)) {
            wo6Var.getClass();
            float f = wo6Var.i;
            float f2 = wo6Var.h;
            this.r0 = wo6Var;
            boolean zB = mk.b(this.t0);
            boolean z = wo6Var.b;
            int i2 = wo6Var.a;
            if (z && zB) {
                i2 |= 8192;
            } else if (z && !zB) {
                i2 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.x0;
            layoutParams.flags = i2;
            if (Build.VERSION.SDK_INT >= 31 && !Float.isNaN(f2)) {
                qo6.a.a(layoutParams, r02Var.M0(f2));
            }
            if (!Float.isNaN(f)) {
                int i3 = layoutParams.flags;
                if (f > 0.0f) {
                    layoutParams.flags = i3 | 2;
                    layoutParams.dimAmount = f;
                } else {
                    layoutParams.flags = i3 & (-3);
                    layoutParams.dimAmount = 0.0f;
                }
            }
            this.v0.getClass();
            this.w0.updateViewLayout(this, layoutParams);
        }
        int iOrdinal = y64Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                k91.d();
                return;
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    @Override // defpackage.y0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F0.d();
        if (!this.r0.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        rp rpVar = this.G0;
        if (rpVar == null) {
            rp rpVar2 = new rp(this.q0, (byte) 0);
            this.G0 = rpVar2;
            rpVar = rpVar2;
        }
        l4.i(this, rpVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v98 v98Var = this.F0;
        dp5 dp5Var = v98Var.h;
        if (dp5Var != null) {
            dp5Var.b();
        }
        v98Var.a();
        if (Build.VERSION.SDK_INT >= 33) {
            l4.j(this, this.G0);
        }
        this.G0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.r0.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            f13 f13Var = this.q0;
            if (f13Var != null) {
                f13Var.a();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            f13 f13Var2 = this.q0;
            if (f13Var2 != null) {
                f13Var2.a();
            }
        }
        return true;
    }

    public final void p() {
        x64 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.N()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jD = parentLayoutCoordinates.D();
            long jR = this.u0 ? parentLayoutCoordinates.R(0L) : parentLayoutCoordinates.l(0L);
            long jRound = (Math.round(Float.intBitsToFloat((int) (jR >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (jR & 4294967295L))) & 4294967295L);
            int i = (int) (jRound >> 32);
            int i2 = (int) (jRound & 4294967295L);
            qs3 qs3Var = new qs3(i, i2, ((int) (jD >> 32)) + i, ((int) (jD & 4294967295L)) + i2);
            if (qs3Var.equals(this.C0)) {
                return;
            }
            this.C0 = qs3Var;
            r();
        }
    }

    public final void q(x64 x64Var) {
        setParentLayoutCoordinates(x64Var);
        p();
    }

    public final void r() {
        us3 us3VarM71getPopupContentSizebOM6tXw;
        final qs3 qs3Var = this.C0;
        if (qs3Var == null || (us3VarM71getPopupContentSizebOM6tXw = m71getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = us3VarM71getPopupContentSizebOM6tXw.a;
        qs3 displayBounds = getDisplayBounds();
        final long j2 = ((displayBounds.d - displayBounds.b) & 4294967295L) | ((displayBounds.c - displayBounds.a) << 32);
        final zc7 zc7Var = new zc7();
        zc7Var.X = 0L;
        this.F0.c(this, K0, new f13() { // from class: ro6
            @Override // defpackage.f13
            public final Object a() {
                so6 so6Var = this;
                zc7Var.X = so6Var.y0.a(qs3Var, j2, so6Var.z0, j);
                return dj9.a;
            }
        });
        long j3 = zc7Var.X;
        WindowManager.LayoutParams layoutParams = this.x0;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        boolean z = this.r0.e;
        r24 r24Var = this.v0;
        if (z) {
            r24Var.C(this, (int) (j2 >> 32), (int) (j2 & 4294967295L));
        }
        r24Var.getClass();
        this.w0.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(y64 y64Var) {
        this.z0 = y64Var;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m72setPopupContentSizefhxjrPA(us3 us3Var) {
        this.A0.setValue(us3Var);
    }

    public final void setPositionProvider(vo6 vo6Var) {
        this.y0 = vo6Var;
    }

    public final void setTestTag(String str) {
        this.s0 = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public y0 getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }
}
