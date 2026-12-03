package defpackage;

import ai.onnxruntime.R;
import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class td1 extends sd1 implements pu9, d93, qo7, tz5, st5, da {
    public final sj1 Y;
    public final l90 Z;
    public final ka4 h0;
    public ou9 i0;
    public final qd1 j0;
    public final sw8 k0;
    public final AtomicInteger l0;
    public final rd1 m0;
    public final CopyOnWriteArrayList n0;
    public final CopyOnWriteArrayList o0;
    public final CopyOnWriteArrayList p0;
    public final CopyOnWriteArrayList q0;
    public final CopyOnWriteArrayList r0;
    public final CopyOnWriteArrayList s0;
    public final CopyOnWriteArrayList t0;
    public boolean u0;
    public boolean v0;
    public final sw8 w0;
    public final sw8 x0;
    public final sw8 y0;

    public td1() {
        sj1 sj1Var = new sj1();
        this.Y = sj1Var;
        final byte b = 1;
        this.Z = new l90(new kd1(this, (byte) 1));
        xb5 xb5Var = new xb5(this, new vy5(this, (byte) 21));
        ka4 ka4Var = new ka4(xb5Var);
        this.h0 = ka4Var;
        this.j0 = new qd1(this);
        this.k0 = new sw8(new ld1(this, b));
        this.l0 = new AtomicInteger();
        this.m0 = new rd1(this);
        this.n0 = new CopyOnWriteArrayList();
        this.o0 = new CopyOnWriteArrayList();
        this.p0 = new CopyOnWriteArrayList();
        this.q0 = new CopyOnWriteArrayList();
        this.r0 = new CopyOnWriteArrayList();
        this.s0 = new CopyOnWriteArrayList();
        this.t0 = new CopyOnWriteArrayList();
        this.w0 = new sw8(new ld1(this, (byte) 2));
        ei4 ei4Var = this.X;
        if (ei4Var == null) {
            qi0.p("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        final byte b2 = 0;
        ei4Var.a(new zh4(this) { // from class: md1
            public final /* synthetic */ td1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.zh4
            public final void j(bi4 bi4Var, nh4 nh4Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b2;
                td1 td1Var = this.Y;
                switch (b3) {
                    case 0:
                        if (nh4Var == nh4.ON_STOP && (window = td1Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (nh4Var == nh4.ON_DESTROY) {
                            td1Var.Y.b = null;
                            if (!td1Var.isChangingConfigurations()) {
                                LinkedHashMap linkedHashMap = td1Var.d().a;
                                Map mapN0 = q65.n0(linkedHashMap);
                                linkedHashMap.clear();
                                Iterator it = mapN0.values().iterator();
                                while (it.hasNext()) {
                                    ((iu9) it.next()).b();
                                }
                            }
                            qd1 qd1Var = td1Var.j0;
                            td1 td1Var2 = qd1Var.h0;
                            td1Var2.getWindow().getDecorView().removeCallbacks(qd1Var);
                            td1Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(qd1Var);
                            break;
                        }
                        break;
                }
            }
        });
        this.X.a(new zh4(this) { // from class: md1
            public final /* synthetic */ td1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.zh4
            public final void j(bi4 bi4Var, nh4 nh4Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b;
                td1 td1Var = this.Y;
                switch (b3) {
                    case 0:
                        if (nh4Var == nh4.ON_STOP && (window = td1Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (nh4Var == nh4.ON_DESTROY) {
                            td1Var.Y.b = null;
                            if (!td1Var.isChangingConfigurations()) {
                                LinkedHashMap linkedHashMap = td1Var.d().a;
                                Map mapN0 = q65.n0(linkedHashMap);
                                linkedHashMap.clear();
                                Iterator it = mapN0.values().iterator();
                                while (it.hasNext()) {
                                    ((iu9) it.next()).b();
                                }
                            }
                            qd1 qd1Var = td1Var.j0;
                            td1 td1Var2 = qd1Var.h0;
                            td1Var2.getWindow().getDecorView().removeCallbacks(qd1Var);
                            td1Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(qd1Var);
                            break;
                        }
                        break;
                }
            }
        });
        this.X.a(new pc7(this, b));
        xb5Var.a();
        oh4 oh4Var = this.X.i;
        if (oh4Var != oh4.Y && oh4Var != oh4.Z) {
            w57.k("Failed to enable `SavedStateHandle` for `", this, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", oh4Var, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
            throw null;
        }
        byte b3 = 3;
        if (((ya4) ka4Var.Z).L("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            mo7 mo7Var = new mo7((ya4) ka4Var.Z, this);
            ((ya4) ka4Var.Z).O("androidx.lifecycle.internal.SavedStateHandlesProvider", mo7Var);
            this.X.a(new pc7(mo7Var, b3));
        }
        ((ya4) ka4Var.Z).O("android:support:activity-result", new nd1(this, b2));
        od1 od1Var = new od1(this);
        td1 td1Var = sj1Var.b;
        if (td1Var != null) {
            od1Var.a(td1Var);
        }
        sj1Var.a.add(od1Var);
        this.x0 = new sw8(new ld1(this, b3));
        this.y0 = new sw8(new ld1(this, (byte) 4));
    }

    public static final void h(td1 td1Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!tt3.o0(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!tt3.o0(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // defpackage.st5
    public final aj0 a() {
        return b().a();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.j0.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.tz5
    public final sz5 b() {
        return (sz5) this.y0.getValue();
    }

    public final vp5 c() {
        vp5 vp5Var = new vp5(op1.b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = vp5Var.a;
        if (application != null) {
            linkedHashMap.put(lu9.d, getApplication());
        }
        linkedHashMap.put(sg0.o, this);
        linkedHashMap.put(sg0.p, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(sg0.q, extras);
        }
        return vp5Var;
    }

    public final ou9 d() {
        if (getApplication() == null) {
            qi0.p("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        ou9 ou9Var = this.i0;
        if (ou9Var == null) {
            pd1 pd1Var = (pd1) getLastNonConfigurationInstance();
            if (pd1Var != null) {
                this.i0 = pd1Var.a;
            }
            ou9Var = this.i0;
            if (ou9Var == null) {
                ou9Var = new ou9();
                this.i0 = ou9Var;
            }
        }
        ou9Var.getClass();
        return ou9Var;
    }

    public final void e() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // defpackage.qo7
    public final ya4 f() {
        return (ya4) this.h0.Z;
    }

    @Override // defpackage.bi4
    public final ei4 g() {
        return this.X;
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (this.m0.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((b32) this.w0.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.n0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((vi1) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.sd1, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.h0.b0(bundle);
        sj1 sj1Var = this.Y;
        sj1Var.getClass();
        sj1Var.b = this;
        Iterator it = sj1Var.a.iterator();
        while (it.hasNext()) {
            ((od1) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = bf7.Y;
        ze7.b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = this.Z.a.iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        df5.b();
        return false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = this.Z.a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                df5.b();
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.u0 = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.u0 = false;
            Iterator it = this.q0.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((vi1) it.next()).accept(new r24((byte) 11));
            }
        } catch (Throwable th) {
            this.u0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.p0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((vi1) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = this.Z.a.iterator();
        if (!it.hasNext()) {
            super.onPanelClosed(i, menu);
        } else {
            it.next().getClass();
            df5.b();
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.v0 = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.v0 = false;
            Iterator it = this.r0.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((vi1) it.next()).accept(new r24((byte) 21));
            }
        } catch (Throwable th) {
            this.v0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        r24 r24Var;
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        int i = Build.VERSION.SDK_INT;
        byte b = 22;
        if (i >= 35) {
            pictureInPictureUiState.isStashed();
            pictureInPictureUiState.isTransitioningToPip();
            r24Var = new r24(b);
        } else if (i >= 31) {
            pictureInPictureUiState.isStashed();
            r24Var = new r24(b);
        } else {
            r24Var = new r24(b);
        }
        Iterator it = this.s0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((vi1) it.next()).accept(r24Var);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = this.Z.a.iterator();
        if (!it.hasNext()) {
            return true;
        }
        it.next().getClass();
        df5.b();
        return false;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.m0.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        pd1 pd1Var;
        ou9 ou9Var = this.i0;
        if (ou9Var == null && (pd1Var = (pd1) getLastNonConfigurationInstance()) != null) {
            ou9Var = pd1Var.a;
        }
        if (ou9Var == null) {
            return null;
        }
        pd1 pd1Var2 = new pd1();
        pd1Var2.a = ou9Var;
        return pd1Var2;
    }

    @Override // defpackage.sd1, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        ei4 ei4Var = this.X;
        if (ei4Var != null) {
            ei4Var.c("setCurrentState");
            ei4Var.e(oh4.Z);
        }
        super.onSaveInstanceState(bundle);
        this.h0.c0(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.o0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((vi1) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.t0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (or8.h()) {
                Trace.beginSection(or8.o("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            e13 e13Var = (e13) this.k0.getValue();
            synchronized (e13Var.a) {
                try {
                    e13Var.b = true;
                    ArrayList arrayList = e13Var.c;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((f13) obj).a();
                    }
                    e13Var.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        e();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.j0.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        e();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.j0.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.j0.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.u0) {
            return;
        }
        Iterator it = this.q0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((vi1) it.next()).accept(new r24((byte) 11));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.v0) {
            return;
        }
        Iterator it = this.r0.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((vi1) it.next()).accept(new r24((byte) 21));
        }
    }
}
