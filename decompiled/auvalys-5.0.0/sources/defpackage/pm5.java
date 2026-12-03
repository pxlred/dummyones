package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class pm5 {
    public long a;
    public final SparseLongArray b = new SparseLongArray();
    public final SparseBooleanArray c = new SparseBooleanArray();
    public final ArrayList d = new ArrayList();
    public final sy4 e = new sy4();
    public int f = -1;
    public int g = -1;
    public boolean h;
    public boolean i;
    public dy5 j;
    public boolean k;
    public boolean l;

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.b;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j = this.a;
                this.a = 1 + j;
                sparseLongArray.put(pointerId, j);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j2 = this.a;
            this.a = 1 + j2;
            sparseLongArray.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.c.put(pointerId2, true);
            }
        }
    }

    public final void b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (source == 8194 || source == 1048584) {
            if (source == this.g && (toolType == this.f || toolType == 3 || toolType == 1)) {
                return;
            }
        } else if (toolType == this.f && source == this.g) {
            return;
        }
        this.f = toolType;
        this.g = source;
        this.c.clear();
        this.b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z44 c(MotionEvent motionEvent, rg rgVar) {
        int actionIndex;
        int i;
        dy5 dy5Var;
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.c;
        if (actionMasked == 3 || actionMasked == 4) {
            this.b.clear();
            sparseBooleanArray.clear();
            f();
            return null;
        }
        b(motionEvent);
        if (actionMasked == 0 && (Build.VERSION.SDK_INT < 34 || (motionEvent.getClassification() != 3 && motionEvent.getClassification() != 5))) {
            f();
        }
        if (actionMasked == 0 || actionMasked == 5) {
            this.l = true;
        }
        boolean z = false;
        boolean z2 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        if ((actionMasked == 9 || actionMasked == 10 || (actionMasked == 7 && !this.l && !this.k)) && (Build.VERSION.SDK_INT < 34 || (motionEvent.getClassification() != 3 && motionEvent.getClassification() != 5))) {
            f();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && motionEvent.getClassification() == 3) {
            this.k = true;
        }
        a(motionEvent);
        boolean z3 = actionMasked == 8;
        if (z2 && !this.l) {
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (motionEvent.getActionMasked() == 0) {
            boolean z4 = i2 >= 34 && (motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5);
            boolean z5 = motionEvent.getButtonState() == 0 && (motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584));
            if (z4 || z5) {
                this.h = true;
            }
        }
        boolean z6 = i2 >= 34 && (motionEvent.getClassification() == 3 || this.k);
        if (i2 < 34 || !(z6 || motionEvent.getClassification() == 5)) {
            int i3 = 2;
            this.i = false;
            int pointerCount = motionEvent.getPointerCount();
            int i4 = 0;
            while (i4 < pointerCount) {
                arrayList.add(d(rgVar, motionEvent, null, i4, (z2 || i4 == actionIndex || (z3 && motionEvent.getButtonState() == 0)) ? z : true));
                i4++;
                i3 = i3;
                pointerCount = pointerCount;
                z = false;
            }
            i = i3;
        } else {
            if (motionEvent.getClassification() == 5 && motionEvent.getPointerCount() == 1) {
                if (motionEvent.getActionMasked() == 1) {
                    f();
                }
                e(motionEvent);
                return null;
            }
            this.i = true;
            if (motionEvent.getActionMasked() == 5 && motionEvent.getClassification() == 5 && motionEvent.getPointerCount() == 2) {
                dy5Var = new dy5((Float.floatToRawIntBits((motionEvent.getRawX(1) + motionEvent.getRawX(0)) / 2.0f) << 32) | (Float.floatToRawIntBits((motionEvent.getRawY(1) + motionEvent.getRawY(0)) / 2.0f) & 4294967295L));
                this.j = dy5Var;
            } else if (motionEvent.getActionMasked() == 0 || (dy5Var = this.j) == null) {
                dy5Var = new dy5((Float.floatToRawIntBits(motionEvent.getRawY(0)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX(0)) << 32));
                this.j = dy5Var;
            }
            arrayList.add(d(rgVar, motionEvent, dy5Var, 0, false));
            i = 2;
        }
        boolean z7 = this.k;
        in6 in6Var = in6.i0;
        if (!z7) {
            int i5 = Build.VERSION.SDK_INT;
            in6 in6Var2 = in6.X;
            if (i5 < 34) {
                in6Var = in6Var2;
            } else {
                int classification = motionEvent.getClassification();
                if (classification == 1) {
                    in6Var = in6.Y;
                } else if (classification == i) {
                    in6Var = in6.Z;
                } else if (classification != 3) {
                    if (classification == 5) {
                        in6Var = in6.h0;
                    }
                }
            }
        }
        boolean z8 = motionEvent.getActionMasked() == 10 && (Build.VERSION.SDK_INT < 34 || motionEvent.getClassification() != 3);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3 || z8) {
            f();
        }
        e(motionEvent);
        motionEvent.getEventTime();
        return new z44(arrayList, motionEvent, in6Var, (byte) 10);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0189 A[EDGE_INSN: B:94:0x0189->B:67:0x0189 BREAK  A[LOOP:0: B:43:0x00ea->B:66:0x0181], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final tn6 d(rg rgVar, MotionEvent motionEvent, dy5 dy5Var, int i, boolean z) {
        long jValueAt;
        long j;
        long jQ;
        long j2;
        long jF;
        boolean z2;
        int toolType;
        int i2;
        int historySize;
        boolean z3;
        int i3;
        long jFloatToRawIntBits;
        float fFloatValue;
        int i4;
        int i5;
        Float fValueOf;
        int i6;
        boolean z4;
        boolean z5;
        int i7 = i;
        int pointerId = motionEvent.getPointerId(i7);
        SparseLongArray sparseLongArray = this.b;
        int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = sparseLongArray.valueAt(iIndexOfKey);
        } else {
            long j3 = this.a;
            this.a = 1 + j3;
            sparseLongArray.put(pointerId, j3);
            jValueAt = j3;
        }
        float pressure = motionEvent.getPressure(i7);
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(motionEvent.getY(i7)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX(i7)) << 32);
        if (i7 == 0) {
            if (dy5Var != null) {
                jQ = dy5Var.a;
                z5 = 32;
                j = 4294967295L;
            } else {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(rawX);
                int iFloatToRawIntBits = Float.floatToRawIntBits(rawY);
                z5 = 32;
                j = 4294967295L;
                jQ = (jFloatToRawIntBits3 << 32) | (iFloatToRawIntBits & 4294967295L);
            }
            jF = rgVar.F(jQ);
            z4 = z5;
        } else {
            boolean z6 = 32;
            j = 4294967295L;
            if (Build.VERSION.SDK_INT < 29) {
                jQ = rgVar.q(jFloatToRawIntBits2);
                j2 = jFloatToRawIntBits2;
                z2 = z6;
                toolType = motionEvent.getToolType(i7);
                if (toolType == 0) {
                    int i8 = 2;
                    if (toolType == 1) {
                        i2 = ((motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) && (!this.h || this.i)) ? i8 : 1;
                    } else if (toolType != 2) {
                        if (toolType != 3) {
                            i8 = 4;
                            if (toolType != 4) {
                                i2 = 0;
                            }
                        }
                    } else {
                        i2 = 3;
                    }
                }
                ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                z3 = z2;
                i3 = 0;
                while (true) {
                    jFloatToRawIntBits = 0;
                    if (i3 < historySize) {
                        break;
                    }
                    float historicalX = motionEvent.getHistoricalX(i7, i3);
                    float historicalY = motionEvent.getHistoricalY(i7, i3);
                    if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) >= 2139095040) {
                        i6 = i7;
                    } else {
                        long jFloatToRawIntBits4 = (Float.floatToRawIntBits(historicalX) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(historicalY) & j);
                        int i9 = Build.VERSION.SDK_INT;
                        boolean z7 = i9 >= 34 && motionEvent.getClassification() == 3;
                        long historicalEventTime = motionEvent.getHistoricalEventTime(i3);
                        i6 = i;
                        float historicalAxisValue = motionEvent.getHistoricalAxisValue(52, i6, i3);
                        fValueOf = historicalAxisValue > 0.0f ? Float.valueOf(historicalAxisValue) : null;
                        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                        if (i9 >= 29 && z7) {
                            jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i6, i3)) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i6, i3)) & j);
                        }
                        arrayList.add(new ta3(historicalEventTime, jFloatToRawIntBits4, fFloatValue2, jFloatToRawIntBits, jFloatToRawIntBits4));
                    }
                    i3++;
                    i7 = i6;
                }
                i4 = i7;
                long jFloatToRawIntBits5 = motionEvent.getActionMasked() != 8 ? (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + 0.0f) & j) | (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << (z3 ? 1L : 0L)) : 0L;
                i5 = Build.VERSION.SDK_INT;
                if (i5 >= 29 && motionEvent.getClassification() == 5) {
                    float axisValue = motionEvent.getAxisValue(52, i4);
                    fValueOf = axisValue > 0.0f ? Float.valueOf(axisValue) : null;
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    }
                }
                boolean z8 = i5 < 34 && (motionEvent.getClassification() == 3 || this.k);
                if (i5 >= 29 && z8) {
                    jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getAxisValue(50, i4)) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(motionEvent.getAxisValue(51, i4)) & j);
                }
                return new tn6(jValueAt, motionEvent.getEventTime(), jQ, j2, z, pressure, i2, this.c.get(motionEvent.getPointerId(i4), false), arrayList, jFloatToRawIntBits5, fFloatValue, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
            jQ = dy5Var != null ? dy5Var.a : (Float.floatToRawIntBits(motionEvent.getRawX(i7)) << 32) | (Float.floatToRawIntBits(motionEvent.getRawY(i7)) & 4294967295L);
            jF = rgVar.F(jQ);
            z4 = z6;
        }
        j2 = jF;
        z2 = z4;
        toolType = motionEvent.getToolType(i7);
        if (toolType == 0) {
        }
        ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
        historySize = motionEvent.getHistorySize();
        z3 = z2;
        i3 = 0;
        while (true) {
            jFloatToRawIntBits = 0;
            if (i3 < historySize) {
            }
            i3++;
            i7 = i6;
        }
        i4 = i7;
        if (motionEvent.getActionMasked() != 8) {
        }
        i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            float axisValue2 = motionEvent.getAxisValue(52, i4);
            if (axisValue2 > 0.0f) {
            }
            if (fValueOf != null) {
            }
        }
        if (i5 < 34) {
        }
        if (i5 >= 29) {
            jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getAxisValue(50, i4)) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(motionEvent.getAxisValue(51, i4)) & j);
        }
        return new tn6(jValueAt, motionEvent.getEventTime(), jQ, j2, z, pressure, i2, this.c.get(motionEvent.getPointerId(i4), false), arrayList2, jFloatToRawIntBits5, fFloatValue, jFloatToRawIntBits, jFloatToRawIntBits2);
    }

    public final void e(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.c;
        SparseLongArray sparseLongArray = this.b;
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId, false)) {
                sparseLongArray.delete(pointerId);
                sparseBooleanArray.delete(pointerId);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount = motionEvent.getPointerCount();
                int i = 0;
                while (true) {
                    if (i >= pointerCount) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    } else if (motionEvent.getPointerId(i) == iKeyAt) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
    }

    public final void f() {
        this.h = false;
        this.i = false;
        this.j = null;
        this.k = false;
        this.l = false;
    }
}
