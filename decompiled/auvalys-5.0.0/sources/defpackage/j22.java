package defpackage;

import ai.onnxruntime.R;
import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.window.OnBackInvokedDispatcher;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j22 extends Dialog implements bi4, tz5, st5, qo7 {
    public ei4 X;
    public final ka4 Y;
    public final sw8 Z;
    public final sw8 h0;
    public f13 i0;
    public h22 j0;
    public final View k0;
    public final g22 l0;
    public boolean m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j22(f13 f13Var, h22 h22Var, View view, y64 y64Var, r02 r02Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), h22Var.e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        final byte b = 0;
        this.Y = new ka4(new xb5(this, new vy5(this, (byte) 21)));
        this.Z = new sw8(new f13(this) { // from class: vd1
            public final /* synthetic */ j22 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                j22 j22Var = this.Y;
                switch (b2) {
                    case 0:
                        b32 b32Var = new b32();
                        j22Var.a().P(b32Var);
                        return b32Var;
                    default:
                        return new sz5(new x0(j22Var, (byte) 14));
                }
            }
        });
        final byte b2 = 1;
        this.h0 = new sw8(new f13(this) { // from class: vd1
            public final /* synthetic */ j22 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                j22 j22Var = this.Y;
                switch (b22) {
                    case 0:
                        b32 b32Var = new b32();
                        j22Var.a().P(b32Var);
                        return b32Var;
                    default:
                        return new sz5(new x0(j22Var, (byte) 14));
                }
            }
        });
        this.i0 = f13Var;
        this.j0 = h22Var;
        this.k0 = view;
        Window window = getWindow();
        if (window == null) {
            qi0.p("Dialog has no window");
            throw null;
        }
        h22 h22Var2 = this.j0;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = h22Var2.g;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        this.j0.getClass();
        window.setBackgroundDrawableResource(android.R.color.transparent);
        lo8.g(window, this.j0.e);
        window.setGravity(17);
        if (!this.j0.e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                lp.a.a(attributes2);
            }
            if (i >= 30) {
                np npVar = np.a;
                npVar.b(attributes2, 0);
                npVar.c(attributes2, 0);
            }
            window.setAttributes(attributes2);
        }
        g22 g22Var = new g22(getContext(), window);
        setTitle(this.j0.f);
        g22Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        g22Var.setClipChildren(false);
        g22Var.setElevation(r02Var.D0(8.0f));
        g22Var.setOutlineProvider(new i22((byte) 0));
        this.l0 = g22Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            c(viewGroup);
        }
        setContentView(g22Var);
        g22Var.setTag(R.id.view_tree_lifecycle_owner, jp8.e(view));
        g22Var.setTag(R.id.view_tree_view_model_store_owner, lp8.e(view));
        g22Var.setTag(R.id.view_tree_saved_state_registry_owner, c0a.i(view));
        i(this.i0, this.j0, y64Var, r02Var);
        sz5 sz5VarB = b();
        ph phVar = new ph(this, (byte) 1);
        sz5VarB.getClass();
        a80 a80Var = new a80(phVar);
        final ei4 ei4VarD = d();
        if (ei4VarD.i == oh4.X) {
            return;
        }
        nz5 nz5Var = new nz5(a80Var, new oz5(a80Var, this));
        a80Var.a.add(nz5Var);
        nz5Var.g(false);
        aj0.O(sz5VarB.a(), nz5Var);
        final sw1 sw1Var = new sw1(nz5Var, sz5VarB, ei4VarD);
        ei4VarD.a(sw1Var);
        a80Var.c.add(new AutoCloseable() { // from class: pz5
            @Override // java.lang.AutoCloseable
            public final void close() {
                ei4VarD.f(sw1Var);
            }
        });
    }

    public static final void c(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof g22) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                c(viewGroup2);
            }
        }
    }

    public static final void h(j22 j22Var) {
        super.onBackPressed();
    }

    @Override // defpackage.st5
    public final aj0 a() {
        return b().a();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.tz5
    public final sz5 b() {
        return (sz5) this.h0.getValue();
    }

    public final ei4 d() {
        ei4 ei4Var = this.X;
        if (ei4Var != null) {
            return ei4Var;
        }
        ei4 ei4Var2 = new ei4(this, true);
        this.X = ei4Var2;
        return ei4Var2;
    }

    public final void e() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // defpackage.qo7
    public final ya4 f() {
        return (ya4) this.Y.Z;
    }

    @Override // defpackage.bi4
    public final ei4 g() {
        return d();
    }

    public final void i(f13 f13Var, h22 h22Var, y64 y64Var, r02 r02Var) {
        int i;
        this.i0 = f13Var;
        this.j0 = h22Var;
        xs7 xs7Var = h22Var.c;
        float f = h22Var.j;
        float f2 = h22Var.i;
        float f3 = h22Var.h;
        boolean zB = mk.b(this.k0);
        int iOrdinal = xs7Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zB = true;
            } else {
                if (iOrdinal != 2) {
                    k91.d();
                    return;
                }
                zB = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zB ? 8192 : -8193, 8192);
        int iOrdinal2 = y64Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else {
            if (iOrdinal2 != 1) {
                k91.d();
                return;
            }
            i = 1;
        }
        g22 g22Var = this.l0;
        g22Var.setLayoutDirection(i);
        boolean z = h22Var.e;
        boolean z2 = h22Var.d;
        Window window2 = g22Var.q0;
        boolean z3 = (g22Var.u0 && z2 == g22Var.s0 && z == g22Var.t0) ? false : true;
        g22Var.s0 = z2;
        g22Var.t0 = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i2 = z2 ? -2 : -1;
            if (i2 != attributes.width || !g22Var.u0) {
                window2.setLayout(i2, -2);
                g22Var.u0 = true;
            }
        }
        setCanceledOnTouchOutside(h22Var.b);
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(android.R.color.transparent);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 31) {
                if (!Float.isNaN(f3)) {
                    e22.a.b(window3, r02Var.M0(f3));
                }
                if (!Float.isNaN(f2)) {
                    e22.a(window3, r02Var.M0(f2));
                }
            }
            if (!Float.isNaN(f)) {
                window3.setDimAmount(f);
            }
            window3.setSoftInputMode(z ? 0 : i3 < 31 ? 16 : 48);
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((b32) this.Z.getValue()).a();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            sz5 sz5VarB = b();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            sz5VarB.b(onBackInvokedDispatcher);
        }
        this.Y.b0(bundle);
        d().d(nh4.ON_CREATE);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.j0.a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.i0.a();
        return true;
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.Y.c0(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().d(nh4.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        d().d(nh4.ON_DESTROY);
        this.X = null;
        super.onStop();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0086  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View childAt;
        int iM0;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (this.j0.b) {
            g22 g22Var = this.l0;
            g22Var.getClass();
            if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = g22Var.getChildAt(0)) != null) {
                int left = childAt.getLeft() + g22Var.getLeft();
                int width = childAt.getWidth() + left;
                int top = childAt.getTop() + g22Var.getTop();
                int height = childAt.getHeight() + top;
                int iM02 = k75.m0(motionEvent.getX());
                if (left <= iM02 && iM02 <= width && top <= (iM0 = k75.m0(motionEvent.getY())) && iM0 <= height) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 0 || actionMasked == 1 || actionMasked == 3) {
                        this.m0 = false;
                        return zOnTouchEvent;
                    }
                }
            }
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                this.m0 = true;
                return true;
            }
            if (actionMasked2 != 1) {
                if (actionMasked2 == 3) {
                    this.m0 = false;
                    return zOnTouchEvent;
                }
            } else if (this.m0) {
                this.i0.a();
                this.m0 = false;
                return true;
            }
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        view.getClass();
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        e();
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
