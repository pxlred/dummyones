package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gu9 extends View {
    public static final i22 t0 = new i22((byte) 2);
    public final k92 h0;
    public final qt0 i0;
    public final lt0 j0;
    public boolean k0;
    public Outline l0;
    public boolean m0;
    public r02 n0;
    public y64 o0;
    public h13 p0;
    public v63 q0;
    public float r0;
    public float s0;

    public gu9(k92 k92Var, qt0 qt0Var, lt0 lt0Var) {
        super(k92Var.getContext());
        this.h0 = k92Var;
        this.i0 = qt0Var;
        this.j0 = lt0Var;
        setOutlineProvider(t0);
        this.m0 = true;
        this.n0 = rr5.x;
        this.o0 = y64.X;
        this.p0 = u02.p0;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        wf wfVar;
        eq eqVar;
        r02 r02VarC;
        y64 y64VarE;
        it0 it0VarZ;
        long jF;
        v63 v63Var;
        float f = this.r0;
        lt0 lt0Var = this.j0;
        qt0 qt0Var = this.i0;
        if (f > 0.0f || this.s0 > 0.0f) {
            int iSave = canvas.save();
            canvas.translate(this.r0, this.s0);
            wfVar = qt0Var.a;
            Canvas canvas2 = wfVar.a;
            wfVar.a = canvas;
            r02 r02Var = this.n0;
            y64 y64Var = this.o0;
            float width = getWidth();
            float height = getHeight();
            long jFloatToRawIntBits = (4294967295L & Float.floatToRawIntBits(height)) | (Float.floatToRawIntBits(width) << 32);
            v63 v63Var2 = this.q0;
            h13 h13Var = this.p0;
            eq eqVar2 = lt0Var.Y;
            eqVar = lt0Var.Y;
            r02VarC = eqVar2.C();
            y64VarE = eqVar.E();
            it0VarZ = eqVar.z();
            jF = eqVar.F();
            v63Var = (v63) eqVar.Z;
            eqVar.P(r02Var);
            eqVar.Q(y64Var);
            eqVar.O(wfVar);
            eqVar.R(jFloatToRawIntBits);
            eqVar.Z = v63Var2;
            wfVar.i();
            try {
                h13Var.b(lt0Var);
                wfVar.q();
                eqVar.P(r02VarC);
                eqVar.Q(y64VarE);
                eqVar.O(it0VarZ);
                eqVar.R(jF);
                eqVar.Z = v63Var;
                qt0Var.a.a = canvas2;
                canvas.restoreToCount(iSave);
            } finally {
            }
        } else {
            wfVar = qt0Var.a;
            Canvas canvas3 = wfVar.a;
            wfVar.a = canvas;
            r02 r02Var2 = this.n0;
            y64 y64Var2 = this.o0;
            float width2 = getWidth();
            float height2 = getHeight();
            long jFloatToRawIntBits2 = (4294967295L & Float.floatToRawIntBits(height2)) | (Float.floatToRawIntBits(width2) << 32);
            v63 v63Var3 = this.q0;
            h13 h13Var2 = this.p0;
            eq eqVar3 = lt0Var.Y;
            eqVar = lt0Var.Y;
            r02VarC = eqVar3.C();
            y64VarE = eqVar.E();
            it0VarZ = eqVar.z();
            jF = eqVar.F();
            v63Var = (v63) eqVar.Z;
            eqVar.P(r02Var2);
            eqVar.Q(y64Var2);
            eqVar.O(wfVar);
            eqVar.R(jFloatToRawIntBits2);
            eqVar.Z = v63Var3;
            wfVar.i();
            try {
                h13Var2.b(lt0Var);
                wfVar.q();
                eqVar.P(r02VarC);
                eqVar.Q(y64VarE);
                eqVar.O(it0VarZ);
                eqVar.R(jF);
                eqVar.Z = v63Var;
                qt0Var.a.a = canvas3;
            } finally {
            }
        }
        this.k0 = false;
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.m0;
    }

    public final qt0 getCanvasHolder() {
        return this.i0;
    }

    public final View getOwnerView() {
        return this.h0;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.m0;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.k0) {
            return;
        }
        this.k0 = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.k0 = z;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
