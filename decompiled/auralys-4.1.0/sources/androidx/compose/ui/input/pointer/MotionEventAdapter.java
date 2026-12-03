package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.LongSparseArray;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.emoji2.text.EmojiProcessor;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MotionEventAdapter {
    public Offset inferredCursorRawOffset;
    public boolean isAnyPointerDown;
    public boolean isInFakeFingerGesture;
    public boolean isReinterpretingFakeFingerGesture;
    public boolean isTrackpadPanOngoing;
    public long nextId;
    public final SparseLongArray motionEventToComposePointerIdMap = new SparseLongArray();
    public final SparseBooleanArray activeHoverIds = new SparseBooleanArray();
    public final ArrayList pointers = new ArrayList();
    public final LongSparseArray previousIndirectPointerEventData = new LongSparseArray();
    public int previousToolType = -1;
    public int previousSource = -1;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class IndirectPointerEventData {
        public final long packedValue;

        public /* synthetic */ IndirectPointerEventData(long j) {
            this.packedValue = j;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof IndirectPointerEventData) {
                return this.packedValue == ((IndirectPointerEventData) obj).packedValue;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.packedValue);
        }

        public final String toString() {
            return IntIntPair$$ExternalSyntheticOutline0.m(this.packedValue, "IndirectPointerEventData(packedValue=", ")");
        }
    }

    public final void addFreshIds(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j = this.nextId;
                this.nextId = 1 + j;
                sparseLongArray.put(pointerId, j);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (sparseLongArray.indexOfKey(pointerId2) < 0) {
            long j2 = this.nextId;
            this.nextId = 1 + j2;
            sparseLongArray.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.activeHoverIds.put(pointerId2, true);
            }
        }
    }

    public final void clearOnDeviceChange(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (source == 8194 || source == 1048584) {
            if (source == this.previousSource && (toolType == this.previousToolType || toolType == 3 || toolType == 1)) {
                return;
            }
        } else if (toolType == this.previousToolType && source == this.previousSource) {
            return;
        }
        this.previousToolType = toolType;
        this.previousSource = source;
        this.activeHoverIds.clear();
        this.motionEventToComposePointerIdMap.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EmojiProcessor convertToPointerInputEvent$ui(MotionEvent motionEvent, AndroidComposeView androidComposeView) {
        int actionIndex;
        EmojiProcessor emojiProcessor;
        int i;
        ArrayList arrayList;
        Offset offset;
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.activeHoverIds;
        if (actionMasked == 3 || actionMasked == 4) {
            this.motionEventToComposePointerIdMap.clear();
            sparseBooleanArray.clear();
            resetFakeFingerGesture();
            return null;
        }
        clearOnDeviceChange(motionEvent);
        if (actionMasked == 0 && (Build.VERSION.SDK_INT < 34 || (motionEvent.getClassification() != 3 && motionEvent.getClassification() != 5))) {
            resetFakeFingerGesture();
        }
        if (actionMasked == 0 || actionMasked == 5) {
            this.isAnyPointerDown = true;
        }
        boolean z2 = false;
        boolean z3 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        if ((actionMasked == 9 || actionMasked == 10 || (actionMasked == 7 && !this.isAnyPointerDown && !this.isTrackpadPanOngoing)) && (Build.VERSION.SDK_INT < 34 || (motionEvent.getClassification() != 3 && motionEvent.getClassification() != 5))) {
            resetFakeFingerGesture();
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34 && motionEvent.getClassification() == 3) {
            this.isTrackpadPanOngoing = true;
        }
        addFreshIds(motionEvent);
        boolean z4 = actionMasked == 8;
        if (z3 && !this.isAnyPointerDown) {
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        ArrayList arrayList2 = this.pointers;
        arrayList2.clear();
        if (motionEvent.getActionMasked() == 0) {
            boolean z5 = i2 >= 34 && (motionEvent.getClassification() == 3 || motionEvent.getClassification() == 5);
            if (motionEvent.getButtonState() == 0) {
                emojiProcessor = null;
                if (motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) {
                    z = true;
                }
                if (!z5 || z) {
                    this.isInFakeFingerGesture = true;
                }
            } else {
                emojiProcessor = null;
            }
            z = false;
            if (!z5) {
                this.isInFakeFingerGesture = true;
            }
        } else {
            emojiProcessor = null;
        }
        boolean z6 = i2 >= 34 && (motionEvent.getClassification() == 3 || this.isTrackpadPanOngoing);
        if (i2 < 34 || !(z6 || motionEvent.getClassification() == 5)) {
            i = 2;
            this.isReinterpretingFakeFingerGesture = false;
            int pointerCount = motionEvent.getPointerCount();
            int i3 = 0;
            while (i3 < pointerCount) {
                ArrayList arrayList3 = arrayList2;
                arrayList3.add(m587createPointerInputEventDataInuC1xA(androidComposeView, motionEvent, null, i3, (z3 || i3 == actionIndex || (z4 && motionEvent.getButtonState() == 0)) ? z2 : true));
                i3++;
                arrayList2 = arrayList3;
                pointerCount = pointerCount;
                z2 = false;
            }
            arrayList = arrayList2;
        } else {
            if (motionEvent.getClassification() == 5 && motionEvent.getPointerCount() == 1) {
                if (motionEvent.getActionMasked() == 1) {
                    resetFakeFingerGesture();
                }
                removeStaleIds(motionEvent);
                return emojiProcessor;
            }
            this.isReinterpretingFakeFingerGesture = true;
            if (motionEvent.getActionMasked() == 5 && motionEvent.getClassification() == 5 && motionEvent.getPointerCount() == 2) {
                offset = new Offset((Float.floatToRawIntBits((motionEvent.getRawX(1) + motionEvent.getRawX(0)) / 2.0f) << 32) | (Float.floatToRawIntBits((motionEvent.getRawY(1) + motionEvent.getRawY(0)) / 2.0f) & 4294967295L));
                this.inferredCursorRawOffset = offset;
            } else if (motionEvent.getActionMasked() == 0 || (offset = this.inferredCursorRawOffset) == null) {
                offset = new Offset((Float.floatToRawIntBits(motionEvent.getRawY(0)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getRawX(0)) << 32));
                this.inferredCursorRawOffset = offset;
            }
            i = 2;
            arrayList2.add(m587createPointerInputEventDataInuC1xA(androidComposeView, motionEvent, offset, 0, false));
            arrayList = arrayList2;
        }
        int i4 = i;
        boolean z7 = this.isTrackpadPanOngoing;
        PointerClassification pointerClassification = PointerClassification.Pan;
        if (!z7) {
            int i5 = Build.VERSION.SDK_INT;
            PointerClassification pointerClassification2 = PointerClassification.None;
            if (i5 < 34) {
                pointerClassification = pointerClassification2;
            } else {
                int classification = motionEvent.getClassification();
                if (classification == 1) {
                    pointerClassification = PointerClassification.Ambiguous;
                } else if (classification == i4) {
                    pointerClassification = PointerClassification.DeepPress;
                } else if (classification != 3) {
                    if (classification == 5) {
                        pointerClassification = PointerClassification.Pinch;
                    }
                }
            }
        }
        boolean z8 = motionEvent.getActionMasked() == 10 && (Build.VERSION.SDK_INT < 34 || motionEvent.getClassification() != 3);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3 || z8) {
            resetFakeFingerGesture();
        }
        removeStaleIds(motionEvent);
        motionEvent.getEventTime();
        return new EmojiProcessor(arrayList, motionEvent, pointerClassification, (byte) 9);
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
    /* renamed from: createPointerInputEventData-InuC1xA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PointerInputEventData m587createPointerInputEventDataInuC1xA(AndroidComposeView androidComposeView, MotionEvent motionEvent, Offset offset, int i, boolean z) {
        long jValueAt;
        long j;
        long jM686localToScreenMKHz9U;
        long j2;
        long jM690screenToLocalMKHz9U;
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
        SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
        int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
        if (iIndexOfKey >= 0) {
            jValueAt = sparseLongArray.valueAt(iIndexOfKey);
        } else {
            long j3 = this.nextId;
            this.nextId = 1 + j3;
            sparseLongArray.put(pointerId, j3);
            jValueAt = j3;
        }
        float pressure = motionEvent.getPressure(i7);
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(motionEvent.getY(i7)) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX(i7)) << 32);
        if (i7 == 0) {
            if (offset != null) {
                jM686localToScreenMKHz9U = offset.packedValue;
                z5 = 32;
                j = 4294967295L;
            } else {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                long jFloatToRawIntBits3 = Float.floatToRawIntBits(rawX);
                int iFloatToRawIntBits = Float.floatToRawIntBits(rawY);
                z5 = 32;
                j = 4294967295L;
                jM686localToScreenMKHz9U = (jFloatToRawIntBits3 << 32) | (iFloatToRawIntBits & 4294967295L);
            }
            jM690screenToLocalMKHz9U = androidComposeView.m690screenToLocalMKHz9U(jM686localToScreenMKHz9U);
            z4 = z5;
        } else {
            boolean z6 = 32;
            j = 4294967295L;
            if (Build.VERSION.SDK_INT < 29) {
                jM686localToScreenMKHz9U = androidComposeView.m686localToScreenMKHz9U(jFloatToRawIntBits2);
                j2 = jFloatToRawIntBits2;
                z2 = z6;
                toolType = motionEvent.getToolType(i7);
                if (toolType == 0) {
                    int i8 = 2;
                    if (toolType == 1) {
                        i2 = ((motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584)) && (!this.isInFakeFingerGesture || this.isReinterpretingFakeFingerGesture)) ? i8 : 1;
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
                        fValueOf = historicalAxisValue > CropImageView.DEFAULT_ASPECT_RATIO ? Float.valueOf(historicalAxisValue) : null;
                        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                        if (i9 >= 29 && z7) {
                            jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(50, i6, i3)) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(motionEvent.getHistoricalAxisValue(51, i6, i3)) & j);
                        }
                        arrayList.add(new HistoricalChange(historicalEventTime, jFloatToRawIntBits4, fFloatValue2, jFloatToRawIntBits, jFloatToRawIntBits4));
                    }
                    i3++;
                    i7 = i6;
                }
                i4 = i7;
                long jFloatToRawIntBits5 = motionEvent.getActionMasked() != 8 ? (Float.floatToRawIntBits((-motionEvent.getAxisValue(9)) + CropImageView.DEFAULT_ASPECT_RATIO) & j) | (Float.floatToRawIntBits(motionEvent.getAxisValue(10)) << (z3 ? 1L : 0L)) : 0L;
                i5 = Build.VERSION.SDK_INT;
                if (i5 >= 29 && motionEvent.getClassification() == 5) {
                    float axisValue = motionEvent.getAxisValue(52, i4);
                    fValueOf = axisValue > CropImageView.DEFAULT_ASPECT_RATIO ? Float.valueOf(axisValue) : null;
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    }
                }
                boolean z8 = i5 < 34 && (motionEvent.getClassification() == 3 || this.isTrackpadPanOngoing);
                if (i5 >= 29 && z8) {
                    jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getAxisValue(50, i4)) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(motionEvent.getAxisValue(51, i4)) & j);
                }
                return new PointerInputEventData(jValueAt, motionEvent.getEventTime(), jM686localToScreenMKHz9U, j2, z, pressure, i2, this.activeHoverIds.get(motionEvent.getPointerId(i4), false), arrayList, jFloatToRawIntBits5, fFloatValue, jFloatToRawIntBits, jFloatToRawIntBits2);
            }
            jM686localToScreenMKHz9U = offset != null ? offset.packedValue : (Float.floatToRawIntBits(motionEvent.getRawX(i7)) << 32) | (Float.floatToRawIntBits(motionEvent.getRawY(i7)) & 4294967295L);
            jM690screenToLocalMKHz9U = androidComposeView.m690screenToLocalMKHz9U(jM686localToScreenMKHz9U);
            z4 = z6;
        }
        j2 = jM690screenToLocalMKHz9U;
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
            if (axisValue2 > CropImageView.DEFAULT_ASPECT_RATIO) {
            }
            if (fValueOf != null) {
            }
        }
        if (i5 < 34) {
        }
        if (i5 >= 29) {
            jFloatToRawIntBits = (Float.floatToRawIntBits(motionEvent.getAxisValue(50, i4)) << (z3 ? 1L : 0L)) | (Float.floatToRawIntBits(motionEvent.getAxisValue(51, i4)) & j);
        }
        return new PointerInputEventData(jValueAt, motionEvent.getEventTime(), jM686localToScreenMKHz9U, j2, z, pressure, i2, this.activeHoverIds.get(motionEvent.getPointerId(i4), false), arrayList2, jFloatToRawIntBits5, fFloatValue, jFloatToRawIntBits, jFloatToRawIntBits2);
    }

    public final void removeStaleIds(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        SparseBooleanArray sparseBooleanArray = this.activeHoverIds;
        SparseLongArray sparseLongArray = this.motionEventToComposePointerIdMap;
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

    public final void resetFakeFingerGesture() {
        this.isInFakeFingerGesture = false;
        this.isReinterpretingFakeFingerGesture = false;
        this.inferredCursorRawOffset = null;
        this.isTrackpadPanOngoing = false;
        this.isAnyPointerDown = false;
    }
}
