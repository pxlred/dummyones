package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kc7 implements InputConnection {
    public final or1 a;
    public final boolean b;
    public final rc4 c;
    public final b69 d;
    public final cu9 e;
    public int f;
    public h69 g;
    public int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public boolean k = true;

    public kc7(h69 h69Var, or1 or1Var, boolean z, rc4 rc4Var, b69 b69Var, cu9 cu9Var) {
        this.a = or1Var;
        this.b = z;
        this.c = rc4Var;
        this.d = b69Var;
        this.e = cu9Var;
        this.g = h69Var;
    }

    public final void a(sc2 sc2Var) {
        this.f++;
        try {
            this.j.add(sc2Var);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty()) {
                ((tc4) this.a.Y).c.b(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.f++;
        return true;
    }

    public final void c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ArrayList arrayList = ((tc4) this.a.Y).j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (tt3.o0(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new kb1(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new l02(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new m02(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new gq2());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        h69 h69Var = this.g;
        return TextUtils.getCapsMode(h69Var.a.Y, q79.f(h69Var.b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return i52.b0(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (q79.c(this.g.b)) {
            return null;
        }
        return jp8.f(this.g).Y;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return jp8.g(this.g, i).Y;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return jp8.h(this.g, i).Y;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    a(new fz7(0, this.g.a.Y.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
                ((tc4) this.a.Y).d.b(new nl3(i2));
            } else {
                i2 = 1;
                ((tc4) this.a.Y).d.b(new nl3(i2));
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0268  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [long] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        cp cpVar;
        ?? r16;
        long jH;
        int i;
        d79 d79VarD;
        d79 d79VarD2;
        b79 b79Var;
        if (Build.VERSION.SDK_INT >= 34) {
            xn6 xn6Var = new xn6(this, (byte) 17);
            rc4 rc4Var = this.c;
            int iT = 3;
            if (rc4Var != null && (cpVar = rc4Var.j) != null) {
                d79 d79VarD3 = rc4Var.d();
                if (cpVar.equals((d79VarD3 == null || (b79Var = d79VarD3.a.a) == null) ? null : b79Var.a)) {
                    boolean zQ = bl2.q(handwritingGesture);
                    b69 b69Var = this.d;
                    if (zQ) {
                        SelectGesture selectGestureN = bl2.n(handwritingGesture);
                        long jC0 = w02.c0(rc4Var, m52.R(selectGestureN.getSelectionArea()), selectGestureN.getGranularity() == 1 ? 1 : 0);
                        if (q79.c(jC0)) {
                            iT = k02.t(bl2.j(selectGestureN), xn6Var);
                        } else {
                            xn6Var.b(new fz7((int) (jC0 >> 32), (int) (jC0 & 4294967295L)));
                            if (b69Var != null) {
                                b69Var.e(true);
                            }
                            iT = 1;
                        }
                    } else if (x83.u(handwritingGesture)) {
                        DeleteGesture deleteGestureK = x83.k(handwritingGesture);
                        int i2 = deleteGestureK.getGranularity() != 1 ? 0 : 1;
                        long jC02 = w02.c0(rc4Var, m52.R(deleteGestureK.getDeletionArea()), i2);
                        if (q79.c(jC02)) {
                            iT = k02.t(bl2.j(deleteGestureK), xn6Var);
                        } else {
                            k02.L(jC02, cpVar, i2 == 1, xn6Var);
                            iT = 1;
                        }
                    } else if (x83.z(handwritingGesture)) {
                        SelectRangeGesture selectRangeGestureM = x83.m(handwritingGesture);
                        long jD0 = w02.d0(rc4Var, m52.R(selectRangeGestureM.getSelectionStartArea()), m52.R(selectRangeGestureM.getSelectionEndArea()), selectRangeGestureM.getGranularity() == 1 ? 1 : 0);
                        if (q79.c(jD0)) {
                            iT = k02.t(bl2.j(selectRangeGestureM), xn6Var);
                        } else {
                            xn6Var.b(new fz7((int) (jD0 >> 32), (int) (jD0 & 4294967295L)));
                            if (b69Var != null) {
                                b69Var.e(true);
                            }
                            iT = 1;
                        }
                    } else if (x83.B(handwritingGesture)) {
                        DeleteRangeGesture deleteRangeGestureL = x83.l(handwritingGesture);
                        int i3 = deleteRangeGestureL.getGranularity() != 1 ? 0 : 1;
                        long jD02 = w02.d0(rc4Var, m52.R(deleteRangeGestureL.getDeletionStartArea()), m52.R(deleteRangeGestureL.getDeletionEndArea()), i3);
                        if (q79.c(jD02)) {
                            iT = k02.t(bl2.j(deleteRangeGestureL), xn6Var);
                        } else {
                            k02.L(jD02, cpVar, i3 == 1, xn6Var);
                            iT = 1;
                        }
                    } else {
                        boolean zB = bl2.B(handwritingGesture);
                        cu9 cu9Var = this.e;
                        if (zB) {
                            JoinOrSplitGesture joinOrSplitGestureL = bl2.l(handwritingGesture);
                            if (cu9Var == null) {
                                iT = k02.t(bl2.v(joinOrSplitGestureL), xn6Var);
                            } else {
                                int iZ = w02.Z(rc4Var, w02.C0(joinOrSplitGestureL.getJoinOrSplitPoint()), cu9Var);
                                if (iZ == -1 || ((d79VarD2 = rc4Var.d()) != null && w02.k0(iZ, d79VarD2.a))) {
                                    iT = k02.t(bl2.j(joinOrSplitGestureL), xn6Var);
                                } else {
                                    int iCharCount = iZ;
                                    while (iCharCount > 0) {
                                        int iCodePointBefore = Character.codePointBefore(cpVar, iCharCount);
                                        if (!w02.o0(iCodePointBefore)) {
                                            break;
                                        } else {
                                            iCharCount -= Character.charCount(iCodePointBefore);
                                        }
                                    }
                                    while (iZ < cpVar.Y.length()) {
                                        int iCodePointAt = Character.codePointAt(cpVar, iZ);
                                        if (!w02.o0(iCodePointAt)) {
                                            break;
                                        } else {
                                            iZ += Character.charCount(iCodePointAt);
                                        }
                                    }
                                    long jA = or8.a(iCharCount, iZ);
                                    if (q79.c(jA)) {
                                        int i4 = (int) (jA >> 32);
                                        xn6Var.b(new y83(new sc2[]{new fz7(i4, i4), new kb1(" ", 1)}));
                                    } else {
                                        k02.L(jA, cpVar, false, xn6Var);
                                    }
                                    iT = 1;
                                }
                            }
                        } else if (bl2.w(handwritingGesture)) {
                            InsertGesture insertGestureK = bl2.k(handwritingGesture);
                            if (cu9Var == null) {
                                iT = k02.t(bl2.v(insertGestureK), xn6Var);
                            } else {
                                int iZ2 = w02.Z(rc4Var, w02.C0(insertGestureK.getInsertionPoint()), cu9Var);
                                if (iZ2 == -1 || ((d79VarD = rc4Var.d()) != null && w02.k0(iZ2, d79VarD.a))) {
                                    iT = k02.t(bl2.j(insertGestureK), xn6Var);
                                } else {
                                    xn6Var.b(new y83(new sc2[]{new fz7(iZ2, iZ2), new kb1(insertGestureK.getTextToInsert(), 1)}));
                                    iT = 1;
                                }
                            }
                        } else if (bl2.z(handwritingGesture)) {
                            RemoveSpaceGesture removeSpaceGestureM = bl2.m(handwritingGesture);
                            d79 d79VarD4 = rc4Var.d();
                            c79 c79Var = d79VarD4 != null ? d79VarD4.a : null;
                            long jC03 = w02.C0(removeSpaceGestureM.getStartPoint());
                            long jC04 = w02.C0(removeSpaceGestureM.getEndPoint());
                            x64 x64VarC = rc4Var.c();
                            if (c79Var != null) {
                                oo5 oo5Var = c79Var.b;
                                if (x64VarC == null) {
                                    r16 = ' ';
                                    jH = q79.b;
                                } else {
                                    long jH0 = x64VarC.h0(jC03);
                                    long jH02 = x64VarC.h0(jC04);
                                    int iX = w02.X(oo5Var, jH0, cu9Var);
                                    int iX2 = w02.X(oo5Var, jH02, cu9Var);
                                    if (iX != -1) {
                                        if (iX2 != -1) {
                                            iX = Math.min(iX, iX2);
                                        }
                                        iX2 = iX;
                                    } else if (iX2 == -1) {
                                        jH = q79.b;
                                        r16 = ' ';
                                    }
                                    float fB = (oo5Var.b(iX2) + oo5Var.f(iX2)) / 2.0f;
                                    int i5 = (int) (jH0 >> 32);
                                    int i6 = (int) (jH02 >> 32);
                                    r16 = ' ';
                                    jH = oo5Var.h(new qc7(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB - 0.1f, Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), fB + 0.1f), 0, n69.Y);
                                }
                                if (q79.c(jH)) {
                                    iT = k02.t(bl2.j(removeSpaceGestureM), xn6Var);
                                } else {
                                    yc7 yc7Var = new yc7();
                                    yc7Var.X = -1;
                                    yc7 yc7Var2 = new yc7();
                                    yc7Var2.X = -1;
                                    String strE = new gd7("\\s+").e(cpVar.subSequence(q79.f(jH), q79.e(jH)).Y, new jr2(yc7Var, yc7Var2, (byte) 12));
                                    int i7 = yc7Var.X;
                                    if (i7 == -1 || (i = yc7Var2.X) == -1) {
                                        iT = k02.t(bl2.j(removeSpaceGestureM), xn6Var);
                                    } else {
                                        int i8 = (int) (jH >> r16);
                                        xn6Var.b(new y83(new sc2[]{new fz7(i8 + i7, i8 + i), new kb1(strE.substring(i7, strE.length() - (q79.d(jH) - yc7Var2.X)), 1)}));
                                        iT = 1;
                                    }
                                }
                            }
                        } else {
                            iT = 2;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new tl(intConsumer, iT, (byte) 1));
            } else {
                intConsumer.accept(iT);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        rc4 rc4Var;
        cp cpVar;
        b79 b79Var;
        if (Build.VERSION.SDK_INT >= 34 && (rc4Var = this.c) != null && (cpVar = rc4Var.j) != null) {
            d79 d79VarD = rc4Var.d();
            if (cpVar.equals((d79VarD == null || (b79Var = d79VarD.a.a) == null) ? null : b79Var.a)) {
                boolean zQ = bl2.q(previewableHandwritingGesture);
                byte b = 1;
                o83 o83Var = o83.X;
                b69 b69Var = this.d;
                if (zQ) {
                    SelectGesture selectGestureN = bl2.n(previewableHandwritingGesture);
                    if (b69Var != null) {
                        long jC0 = w02.c0(rc4Var, m52.R(selectGestureN.getSelectionArea()), selectGestureN.getGranularity() != 1 ? 0 : 1);
                        rc4 rc4Var2 = b69Var.d;
                        if (rc4Var2 != null) {
                            rc4Var2.f(jC0);
                        }
                        rc4 rc4Var3 = b69Var.d;
                        if (rc4Var3 != null) {
                            rc4Var3.e(q79.b);
                        }
                        if (!q79.c(jC0)) {
                            b69Var.u(false);
                            b69Var.r(o83Var);
                        }
                    }
                } else if (x83.u(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureK = x83.k(previewableHandwritingGesture);
                    if (b69Var != null) {
                        long jC02 = w02.c0(rc4Var, m52.R(deleteGestureK.getDeletionArea()), deleteGestureK.getGranularity() != 1 ? 0 : 1);
                        rc4 rc4Var4 = b69Var.d;
                        if (rc4Var4 != null) {
                            rc4Var4.e(jC02);
                        }
                        rc4 rc4Var5 = b69Var.d;
                        if (rc4Var5 != null) {
                            rc4Var5.f(q79.b);
                        }
                        if (!q79.c(jC02)) {
                            b69Var.u(false);
                            b69Var.r(o83Var);
                        }
                    }
                } else if (x83.z(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureM = x83.m(previewableHandwritingGesture);
                    if (b69Var != null) {
                        long jD0 = w02.d0(rc4Var, m52.R(selectRangeGestureM.getSelectionStartArea()), m52.R(selectRangeGestureM.getSelectionEndArea()), selectRangeGestureM.getGranularity() != 1 ? 0 : 1);
                        rc4 rc4Var6 = b69Var.d;
                        if (rc4Var6 != null) {
                            rc4Var6.f(jD0);
                        }
                        rc4 rc4Var7 = b69Var.d;
                        if (rc4Var7 != null) {
                            rc4Var7.e(q79.b);
                        }
                        if (!q79.c(jD0)) {
                            b69Var.u(false);
                            b69Var.r(o83Var);
                        }
                    }
                } else if (x83.B(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureL = x83.l(previewableHandwritingGesture);
                    if (b69Var != null) {
                        long jD02 = w02.d0(rc4Var, m52.R(deleteRangeGestureL.getDeletionStartArea()), m52.R(deleteRangeGestureL.getDeletionEndArea()), deleteRangeGestureL.getGranularity() != 1 ? 0 : 1);
                        rc4 rc4Var8 = b69Var.d;
                        if (rc4Var8 != null) {
                            rc4Var8.e(jD02);
                        }
                        rc4 rc4Var9 = b69Var.d;
                        if (rc4Var9 != null) {
                            rc4Var9.f(q79.b);
                        }
                        if (!q79.c(jD02)) {
                            b69Var.u(false);
                            b69Var.r(o83Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new bf1(b69Var, b));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        mc4 mc4Var;
        boolean z4 = this.k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
                mc4Var = ((tc4) this.a.Y).m;
                synchronized (mc4Var.c) {
                    try {
                        mc4Var.f = z2;
                        mc4Var.g = z3;
                        mc4Var.h = z5;
                        mc4Var.i = z;
                        if (z6) {
                            mc4Var.e = true;
                            if (mc4Var.j != null) {
                                mc4Var.a();
                            }
                        }
                        mc4Var.d = z7;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            }
            if (i2 >= 34) {
                z = true;
                z5 = true;
            } else {
                z = z5;
                z5 = true;
            }
            z2 = z5;
        } else {
            z = false;
            z2 = true;
        }
        z3 = z2;
        mc4Var = ((tc4) this.a.Y).m;
        synchronized (mc4Var.c) {
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((tc4) this.a.Y).k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            a(new dz7(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new ez7(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new fz7(i, i2));
        return true;
    }
}
