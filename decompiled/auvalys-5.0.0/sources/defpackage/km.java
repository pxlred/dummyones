package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class km extends ViewGroup implements se1, q46, kz5 {
    public static final gk H0 = new gk(4);
    public h13 A0;
    public final int[] B0;
    public int C0;
    public int D0;
    public final r24 E0;
    public boolean F0;
    public final p74 G0;
    public final ju5 h0;
    public final View i0;
    public final p46 j0;
    public f13 k0;
    public boolean l0;
    public f13 m0;
    public f13 n0;
    public ll5 o0;
    public h13 p0;
    public r02 q0;
    public h13 r0;
    public bi4 s0;
    public qo7 t0;
    public final int[] u0;
    public long v0;
    public b0a w0;
    public h13 x0;
    public final gm y0;
    public final gm z0;

    public km(Context context, z23 z23Var, int i, ju5 ju5Var, View view, p46 p46Var) {
        super(context);
        this.h0 = ju5Var;
        this.i0 = view;
        this.j0 = p46Var;
        tq5 tq5Var = u0a.a;
        setTag(R.id.androidx_compose_ui_view_composition_context, z23Var);
        byte b = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        du9 du9Var = (du9) this;
        hm hmVar = new hm(du9Var, b);
        int i2 = au9.a;
        hz9.a(this, hmVar);
        vt9.b(this, this);
        this.k0 = new w6((byte) 15);
        this.m0 = new w6((byte) 16);
        byte b2 = 17;
        this.n0 = new w6((byte) 17);
        il5 il5Var = il5.b;
        this.o0 = il5Var;
        this.q0 = w02.g();
        this.u0 = new int[2];
        this.v0 = 0L;
        this.y0 = new gm(du9Var, b);
        byte b3 = 1;
        this.z0 = new gm(du9Var, b3);
        this.B0 = new int[2];
        this.C0 = Integer.MIN_VALUE;
        this.D0 = Integer.MIN_VALUE;
        this.E0 = new r24((byte) 14);
        byte b4 = 3;
        p74 p74Var = new p74(3);
        p74Var.s0 = du9Var;
        ll5 ll5VarB = nw7.b(l80.i0(il5Var, k75.a, ju5Var), true, new gk(b4));
        yn6 yn6Var = new yn6();
        yn6Var.b = new fm(du9Var, (byte) 2);
        kk kkVar = new kk();
        kk kkVar2 = yn6Var.c;
        if (kkVar2 != null) {
            kkVar2.Y = null;
        }
        yn6Var.c = kkVar;
        kkVar.Y = yn6Var;
        setOnRequestDisallowInterceptTouchEvent$ui(kkVar);
        ll5 ll5VarC = dt1.f0(y06.K(ll5VarB.c(yn6Var), new s4(du9Var, p74Var, du9Var, b4)), new em(du9Var, p74Var, b)).c(new ve0(new fm(du9Var, b)));
        p74Var.e0(this.o0.c(ll5VarC));
        this.p0 = new y(p74Var, ll5VarC, b2);
        p74Var.a0(this.q0);
        this.r0 = new t0(p74Var, (byte) 9);
        p74Var.Q0 = new em(du9Var, p74Var, b3);
        p74Var.R0 = new fm(du9Var, b3);
        p74Var.d0(new im(du9Var, p74Var));
        this.G0 = p74Var;
    }

    public static lr3 d(lr3 lr3Var, int i, int i2, int i3, int i4) {
        int i5 = lr3Var.a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = lr3Var.b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = lr3Var.c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = lr3Var.d - i4;
        return lr3.c(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    public static int f(int i, int i2, int i3) {
        return (i3 >= 0 || i == i2) ? View.MeasureSpec.makeMeasureSpec(v62.B(i3, i, i2), 1073741824) : (i3 != -2 || i2 == Integer.MAX_VALUE) ? (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    public static final void g(du9 du9Var) {
        if (du9Var.l0 && du9Var.isAttachedToWindow() && du9Var.i0.getParent() == du9Var) {
            s46 snapshotObserver = du9Var.getSnapshotObserver();
            snapshotObserver.a.c(du9Var, H0, du9Var.k0);
        }
    }

    private final s46 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            gq3.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((rg) this.j0).getSnapshotObserver();
    }

    @Override // defpackage.q46
    public final boolean K() {
        return isAttachedToWindow();
    }

    @Override // defpackage.se1
    public final void a() {
        this.n0.a();
    }

    @Override // defpackage.se1
    public final void b() {
        this.m0.a();
        removeAllViewsInLayout();
    }

    @Override // defpackage.kz5
    public final b0a c(View view, b0a b0aVar) {
        this.w0 = new b0a(b0aVar);
        return e(b0aVar);
    }

    public final b0a e(b0a b0aVar) {
        yz9 yz9Var = b0aVar.a;
        lr3 lr3VarI = yz9Var.i(-1);
        lr3 lr3Var = lr3.e;
        if (!lr3VarI.equals(lr3Var) || !yz9Var.j(-9).equals(lr3Var) || yz9Var.h() != null) {
            lq3 lq3Var = (lq3) this.G0.J0.d;
            if (lq3Var.g1.r0) {
                long jI = t32.I(lq3Var.m0(0L));
                int i = (int) (jI >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jI & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jD = w02.T(lq3Var).D();
                int i3 = (int) (jD >> 32);
                int i4 = (int) (jD & 4294967295L);
                long j = lq3Var.Z;
                long jI2 = t32.I(lq3Var.m0((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
                int i5 = i3 - ((int) (jI2 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (4294967295L & jI2));
                int i7 = i6 >= 0 ? i6 : 0;
                if (i != 0 || i2 != 0 || i5 != 0 || i7 != 0) {
                    return b0aVar.a.r(i, i2, i5, i7);
                }
            }
        }
        return b0aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.B0;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.compose.ui.viewinterop.AndroidViewHolder";
    }

    public final r02 getDensity() {
        return this.q0;
    }

    public final View getInteropView() {
        return this.i0;
    }

    public final p74 getLayoutNode() {
        return this.G0;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.i0.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final bi4 getLifecycleOwner() {
        return this.s0;
    }

    public final ll5 getModifier() {
        return this.o0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        this.E0.getClass();
        return 0;
    }

    public final h13 getOnDensityChanged$ui() {
        return this.r0;
    }

    public final h13 getOnModifierChanged$ui() {
        return this.p0;
    }

    public final h13 getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.A0;
    }

    public final f13 getRelease() {
        return this.n0;
    }

    public final f13 getReset() {
        return this.m0;
    }

    public final qo7 getSavedStateRegistryOwner() {
        return this.t0;
    }

    public final f13 getUpdate() {
        return this.k0;
    }

    public final View getView() {
        return this.i0;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.F0) {
            this.G0.C();
            return null;
        }
        this.i0.postOnAnimation(new gg(this.z0, (byte) 4));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.i0.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.F0) {
            this.G0.C();
        } else {
            this.i0.postOnAnimation(new gg(this.z0, (byte) 4));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDetachedFromWindow() {
        int i;
        int i2;
        super.onDetachedFromWindow();
        v98 v98Var = getSnapshotObserver().a;
        synchronized (v98Var.g) {
            try {
                dr5 dr5Var = v98Var.f;
                int i3 = dr5Var.Z;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    Object[] objArr = dr5Var.X;
                    if (i4 < i3) {
                        u98 u98Var = (u98) objArr[i4];
                        hq5 hq5Var = (hq5) u98Var.a().k(this);
                        if (hq5Var == null) {
                            i = i4;
                        } else {
                            Object[] objArr2 = hq5Var.b;
                            int[] iArr = hq5Var.c;
                            long[] jArr = hq5Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j = jArr[i6];
                                    i = i4;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8;
                                        int i8 = 8 - ((~(i6 - length)) >>> 31);
                                        int i9 = 0;
                                        while (i9 < i8) {
                                            if ((j & 255) < 128) {
                                                int i10 = (i6 << 3) + i9;
                                                i2 = i7;
                                                Object obj = objArr2[i10];
                                                int i11 = iArr[i10];
                                                u98Var.f(this, obj);
                                            } else {
                                                i2 = i7;
                                            }
                                            j >>= i2;
                                            i9++;
                                            i7 = i2;
                                        }
                                        if (i8 != i7) {
                                            break;
                                        }
                                        if (i6 == length) {
                                            break;
                                        }
                                        i6++;
                                        i4 = i;
                                    }
                                }
                            }
                        }
                        if (!(u98Var.a().e != 0)) {
                            i5++;
                        } else if (i5 > 0) {
                            Object[] objArr3 = dr5Var.X;
                            objArr3[i - i5] = objArr3[i];
                        }
                        i4 = i + 1;
                    } else {
                        int i12 = i3 - i5;
                        Arrays.fill(objArr, i12, i3, (Object) null);
                        dr5Var.Z = i12;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.i0.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.i0;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.C0 = i;
        this.D0 = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.i0.isNestedScrollingEnabled()) {
            return false;
        }
        rr5.Y(this.h0.c(), null, null, new jm(z, this, yr8.a(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.i0.isNestedScrollingEnabled()) {
            return false;
        }
        rr5.Y(this.h0.c(), null, null, new se((Object) this, yr8.a(f * (-1.0f), f2 * (-1.0f)), (ek1) null, (byte) 1), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        h13 h13Var = this.x0;
        if (h13Var == null) {
            return true;
        }
        h13Var.b(rect != null ? new qc7(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        h13 h13Var = this.A0;
        if (h13Var != null) {
            h13Var.b(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(r02 r02Var) {
        if (r02Var != this.q0) {
            this.q0 = r02Var;
            h13 h13Var = this.r0;
            if (h13Var != null) {
                h13Var.b(r02Var);
            }
        }
    }

    public final void setLifecycleOwner(bi4 bi4Var) {
        if (bi4Var != this.s0) {
            this.s0 = bi4Var;
            setTag(R.id.view_tree_lifecycle_owner, bi4Var);
        }
    }

    public final void setModifier(ll5 ll5Var) {
        if (ll5Var != this.o0) {
            this.o0 = ll5Var;
            h13 h13Var = this.p0;
            if (h13Var != null) {
                h13Var.b(ll5Var);
            }
        }
    }

    public final void setOnDensityChanged$ui(h13 h13Var) {
        this.r0 = h13Var;
    }

    public final void setOnModifierChanged$ui(h13 h13Var) {
        this.p0 = h13Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(h13 h13Var) {
        this.A0 = h13Var;
    }

    public final void setRelease(f13 f13Var) {
        this.n0 = f13Var;
    }

    public final void setReset(f13 f13Var) {
        this.m0 = f13Var;
    }

    public final void setSavedStateRegistryOwner(qo7 qo7Var) {
        if (qo7Var != this.t0) {
            this.t0 = qo7Var;
            setTag(R.id.view_tree_saved_state_registry_owner, qo7Var);
        }
    }

    public final void setUpdate(f13 f13Var) {
        this.k0 = f13Var;
        this.l0 = true;
        this.y0.a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
