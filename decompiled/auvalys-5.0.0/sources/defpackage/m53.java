package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class m53 extends c02 implements m92 {
    public final /* synthetic */ byte u0 = 1;
    public final ai v0;
    public final kc2 w0;
    public Object x0;

    public m53(cu8 cu8Var, ai aiVar, kc2 kc2Var, z46 z46Var) {
        this.v0 = aiVar;
        this.w0 = kc2Var;
        this.x0 = z46Var;
        r1(cu8Var);
    }

    public static boolean u1(float f, EdgeEffect edgeEffect, Canvas canvas) {
        if (f == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public static boolean v1(float f, long j, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f);
        canvas.translate(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // defpackage.m92
    public final void K0(r74 r74Var) {
        boolean zV1;
        long j;
        char c;
        boolean z;
        boolean zU1;
        float f;
        float f2;
        byte b = this.u0;
        ai aiVar = this.v0;
        kc2 kc2Var = this.w0;
        switch (b) {
            case 0:
                z46 z46Var = (z46) this.x0;
                lt0 lt0Var = r74Var.X;
                aiVar.l(lt0Var.b());
                if (f68.c(lt0Var.b())) {
                    r74Var.d();
                    return;
                }
                r74Var.d();
                aiVar.d.getValue();
                Canvas canvasB = xf.b(lt0Var.Y.z());
                if (kc2.m((EdgeEffect) kc2Var.f)) {
                    zV1 = v1(270.0f, (Float.floatToRawIntBits(-Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L))) << 32) | (Float.floatToRawIntBits(r74Var.D0(z46Var.b(r74Var.getLayoutDirection()))) & 4294967295L), kc2Var.j(), canvasB);
                } else {
                    zV1 = false;
                }
                if (kc2.m((EdgeEffect) kc2Var.d)) {
                    zV1 = v1(0.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(r74Var.D0(z46Var.b))) & 4294967295L), kc2Var.l(), canvasB) || zV1;
                }
                if (kc2.m((EdgeEffect) kc2Var.g)) {
                    zV1 = v1(90.0f, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(r74Var.D0(z46Var.c(r74Var.getLayoutDirection())) + (-((float) k75.m0(Float.intBitsToFloat((int) (lt0Var.b() >> 32))))))) & 4294967295L), kc2Var.k(), canvasB) || zV1;
                }
                if (kc2.m((EdgeEffect) kc2Var.e)) {
                    EdgeEffect edgeEffectI = kc2Var.i();
                    zV1 = v1(180.0f, (((long) Float.floatToRawIntBits(-Float.intBitsToFloat((int) (lt0Var.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (lt0Var.b() & 4294967295L))) + r74Var.D0(z46Var.d))) & 4294967295L), edgeEffectI, canvasB) || zV1;
                }
                if (zV1) {
                    aiVar.g();
                    return;
                }
                return;
            default:
                lt0 lt0Var2 = r74Var.X;
                aiVar.l(lt0Var2.b());
                Canvas canvasB2 = xf.b(lt0Var2.Y.z());
                aiVar.d.getValue();
                if (f68.c(lt0Var2.b())) {
                    r74Var.d();
                    return;
                }
                if (!canvasB2.isHardwareAccelerated()) {
                    EdgeEffect edgeEffect = (EdgeEffect) kc2Var.d;
                    if (edgeEffect != null) {
                        edgeEffect.finish();
                    }
                    EdgeEffect edgeEffect2 = (EdgeEffect) kc2Var.e;
                    if (edgeEffect2 != null) {
                        edgeEffect2.finish();
                    }
                    EdgeEffect edgeEffect3 = (EdgeEffect) kc2Var.f;
                    if (edgeEffect3 != null) {
                        edgeEffect3.finish();
                    }
                    EdgeEffect edgeEffect4 = (EdgeEffect) kc2Var.g;
                    if (edgeEffect4 != null) {
                        edgeEffect4.finish();
                    }
                    EdgeEffect edgeEffect5 = (EdgeEffect) kc2Var.h;
                    if (edgeEffect5 != null) {
                        edgeEffect5.finish();
                    }
                    EdgeEffect edgeEffect6 = (EdgeEffect) kc2Var.i;
                    if (edgeEffect6 != null) {
                        edgeEffect6.finish();
                    }
                    EdgeEffect edgeEffect7 = (EdgeEffect) kc2Var.j;
                    if (edgeEffect7 != null) {
                        edgeEffect7.finish();
                    }
                    EdgeEffect edgeEffect8 = (EdgeEffect) kc2Var.k;
                    if (edgeEffect8 != null) {
                        edgeEffect8.finish();
                    }
                    r74Var.d();
                    return;
                }
                float fM0 = lt0Var2.M0(30.0f);
                boolean z2 = kc2.m((EdgeEffect) kc2Var.d) || kc2.n((EdgeEffect) kc2Var.h) || kc2.m((EdgeEffect) kc2Var.e) || kc2.n((EdgeEffect) kc2Var.i);
                boolean z3 = kc2.m((EdgeEffect) kc2Var.f) || kc2.n((EdgeEffect) kc2Var.j) || kc2.m((EdgeEffect) kc2Var.g) || kc2.n((EdgeEffect) kc2Var.k);
                if (z2 && z3) {
                    j = 4294967295L;
                    c = ' ';
                    w1().setPosition(0, 0, canvasB2.getWidth(), canvasB2.getHeight());
                } else {
                    j = 4294967295L;
                    c = ' ';
                    if (z2) {
                        w1().setPosition(0, 0, (k75.m0(fM0) * 2) + canvasB2.getWidth(), canvasB2.getHeight());
                    } else {
                        if (!z3) {
                            r74Var.d();
                            return;
                        }
                        w1().setPosition(0, 0, canvasB2.getWidth(), (k75.m0(fM0) * 2) + canvasB2.getHeight());
                    }
                }
                RecordingCanvas recordingCanvasBeginRecording = w1().beginRecording();
                boolean zN = kc2.n((EdgeEffect) kc2Var.j);
                q26 q26Var = q26.Y;
                if (zN) {
                    EdgeEffect edgeEffectE = (EdgeEffect) kc2Var.j;
                    if (edgeEffectE == null) {
                        edgeEffectE = kc2Var.e(q26Var);
                        kc2Var.j = edgeEffectE;
                    }
                    u1(90.0f, edgeEffectE, recordingCanvasBeginRecording);
                    edgeEffectE.finish();
                }
                if (kc2.m((EdgeEffect) kc2Var.f)) {
                    EdgeEffect edgeEffectJ = kc2Var.j();
                    zU1 = u1(270.0f, edgeEffectJ, recordingCanvasBeginRecording);
                    if (kc2.n((EdgeEffect) kc2Var.f)) {
                        z = z3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (aiVar.f() & j));
                        EdgeEffect edgeEffectE2 = (EdgeEffect) kc2Var.j;
                        if (edgeEffectE2 == null) {
                            edgeEffectE2 = kc2Var.e(q26Var);
                            kc2Var.j = edgeEffectE2;
                        }
                        int i = Build.VERSION.SDK_INT;
                        float f3 = i >= 31 ? eh.f(edgeEffectJ) : 0.0f;
                        float f4 = 1.0f - fIntBitsToFloat;
                        if (i >= 31) {
                            eh.h(edgeEffectE2, f3, f4);
                        } else {
                            edgeEffectE2.onPull(f3, f4);
                        }
                    } else {
                        z = z3;
                    }
                } else {
                    z = z3;
                    zU1 = false;
                }
                boolean zN2 = kc2.n((EdgeEffect) kc2Var.h);
                q26 q26Var2 = q26.X;
                if (zN2) {
                    EdgeEffect edgeEffectE3 = (EdgeEffect) kc2Var.h;
                    if (edgeEffectE3 == null) {
                        edgeEffectE3 = kc2Var.e(q26Var2);
                        kc2Var.h = edgeEffectE3;
                    }
                    u1(180.0f, edgeEffectE3, recordingCanvasBeginRecording);
                    edgeEffectE3.finish();
                }
                if (kc2.m((EdgeEffect) kc2Var.d)) {
                    EdgeEffect edgeEffectL = kc2Var.l();
                    zU1 = u1(0.0f, edgeEffectL, recordingCanvasBeginRecording) || zU1;
                    if (kc2.n((EdgeEffect) kc2Var.d)) {
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (aiVar.f() >> c));
                        EdgeEffect edgeEffectE4 = (EdgeEffect) kc2Var.h;
                        if (edgeEffectE4 == null) {
                            edgeEffectE4 = kc2Var.e(q26Var2);
                            kc2Var.h = edgeEffectE4;
                        }
                        int i2 = Build.VERSION.SDK_INT;
                        float f5 = i2 >= 31 ? eh.f(edgeEffectL) : 0.0f;
                        if (i2 >= 31) {
                            eh.h(edgeEffectE4, f5, fIntBitsToFloat2);
                        } else {
                            edgeEffectE4.onPull(f5, fIntBitsToFloat2);
                        }
                    }
                }
                if (kc2.n((EdgeEffect) kc2Var.k)) {
                    EdgeEffect edgeEffectE5 = (EdgeEffect) kc2Var.k;
                    if (edgeEffectE5 == null) {
                        edgeEffectE5 = kc2Var.e(q26Var);
                        kc2Var.k = edgeEffectE5;
                    }
                    u1(270.0f, edgeEffectE5, recordingCanvasBeginRecording);
                    edgeEffectE5.finish();
                }
                if (kc2.m((EdgeEffect) kc2Var.g)) {
                    EdgeEffect edgeEffectK = kc2Var.k();
                    zU1 = u1(90.0f, edgeEffectK, recordingCanvasBeginRecording) || zU1;
                    if (kc2.n((EdgeEffect) kc2Var.g)) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (aiVar.f() & j));
                        EdgeEffect edgeEffectE6 = (EdgeEffect) kc2Var.k;
                        if (edgeEffectE6 == null) {
                            edgeEffectE6 = kc2Var.e(q26Var);
                            kc2Var.k = edgeEffectE6;
                        }
                        int i3 = Build.VERSION.SDK_INT;
                        float f6 = i3 >= 31 ? eh.f(edgeEffectK) : 0.0f;
                        if (i3 >= 31) {
                            eh.h(edgeEffectE6, f6, fIntBitsToFloat3);
                        } else {
                            edgeEffectE6.onPull(f6, fIntBitsToFloat3);
                        }
                    }
                }
                if (kc2.n((EdgeEffect) kc2Var.i)) {
                    EdgeEffect edgeEffectE7 = (EdgeEffect) kc2Var.i;
                    if (edgeEffectE7 == null) {
                        edgeEffectE7 = kc2Var.e(q26Var2);
                        kc2Var.i = edgeEffectE7;
                    }
                    u1(0.0f, edgeEffectE7, recordingCanvasBeginRecording);
                    edgeEffectE7.finish();
                }
                if (kc2.m((EdgeEffect) kc2Var.e)) {
                    EdgeEffect edgeEffectI2 = kc2Var.i();
                    boolean z4 = u1(180.0f, edgeEffectI2, recordingCanvasBeginRecording) || zU1;
                    if (kc2.n((EdgeEffect) kc2Var.e)) {
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (aiVar.f() >> c));
                        EdgeEffect edgeEffectE8 = (EdgeEffect) kc2Var.i;
                        if (edgeEffectE8 == null) {
                            edgeEffectE8 = kc2Var.e(q26Var2);
                            kc2Var.i = edgeEffectE8;
                        }
                        int i4 = Build.VERSION.SDK_INT;
                        float f7 = i4 >= 31 ? eh.f(edgeEffectI2) : 0.0f;
                        float f8 = 1.0f - fIntBitsToFloat4;
                        if (i4 >= 31) {
                            eh.h(edgeEffectE8, f7, f8);
                        } else {
                            edgeEffectE8.onPull(f7, f8);
                        }
                    }
                    zU1 = z4;
                }
                if (zU1) {
                    aiVar.g();
                }
                float f9 = z ? 0.0f : fM0;
                float f10 = z2 ? 0.0f : fM0;
                y64 layoutDirection = r74Var.getLayoutDirection();
                wf wfVarA = xf.a(recordingCanvasBeginRecording);
                long jB = lt0Var2.b();
                r02 r02VarC = lt0Var2.Y.C();
                y64 y64VarE = lt0Var2.Y.E();
                it0 it0VarZ = lt0Var2.Y.z();
                long jF = lt0Var2.Y.F();
                eq eqVar = lt0Var2.Y;
                v63 v63Var = (v63) eqVar.Z;
                eqVar.P(r74Var);
                eqVar.Q(layoutDirection);
                eqVar.O(wfVarA);
                eqVar.R(jB);
                eqVar.Z = null;
                wfVarA.i();
                try {
                    ((n85) lt0Var2.Y.Y).J(f9, f10);
                    try {
                        r74Var.d();
                        wfVarA.q();
                        eq eqVar2 = lt0Var2.Y;
                        eqVar2.P(r02VarC);
                        eqVar2.Q(y64VarE);
                        eqVar2.O(it0VarZ);
                        eqVar2.R(jF);
                        eqVar2.Z = v63Var;
                        w1().endRecording();
                        int iSave = canvasB2.save();
                        canvasB2.translate(f, f2);
                        canvasB2.drawRenderNode(w1());
                        canvasB2.restoreToCount(iSave);
                        return;
                    } finally {
                        ((n85) lt0Var2.Y.Y).J(-f9, -f10);
                    }
                } catch (Throwable th) {
                    wfVarA.q();
                    eq eqVar3 = lt0Var2.Y;
                    eqVar3.P(r02VarC);
                    eqVar3.Q(y64VarE);
                    eqVar3.O(it0VarZ);
                    eqVar3.R(jF);
                    eqVar3.Z = v63Var;
                    throw th;
                }
        }
    }

    public RenderNode w1() {
        RenderNode renderNode = (RenderNode) this.x0;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeG = fv4.g();
        this.x0 = renderNodeG;
        return renderNodeG;
    }

    public m53(cu8 cu8Var, ai aiVar, kc2 kc2Var) {
        this.v0 = aiVar;
        this.w0 = kc2Var;
        r1(cu8Var);
    }
}
