package androidx.compose.ui.input.pointer;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class PointerEvent {
    public final int buttons;
    public final List changes;
    public final int classification;
    public final InternalPointerEvent internalPointerEvent;
    public final int keyboardModifiers;
    public int type;

    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public PointerEvent(List list, InternalPointerEvent internalPointerEvent) {
        MotionEvent motionEvent;
        this.changes = list;
        this.internalPointerEvent = internalPointerEvent;
        int i = 0;
        this.classification = (Build.VERSION.SDK_INT < 29 || (motionEvent = getMotionEvent()) == null) ? 0 : motionEvent.getClassification();
        MotionEvent motionEvent2 = getMotionEvent();
        this.buttons = motionEvent2 != null ? motionEvent2.getButtonState() : 0;
        MotionEvent motionEvent3 = getMotionEvent();
        this.keyboardModifiers = motionEvent3 != null ? motionEvent3.getMetaState() : 0;
        MotionEvent motionEvent4 = getMotionEvent();
        if (motionEvent4 != null) {
            boolean z = (internalPointerEvent != null ? internalPointerEvent.getActiveGesture() : null) == PointerClassification.Pan;
            boolean z2 = (internalPointerEvent != null ? internalPointerEvent.getActiveGesture() : null) == PointerClassification.Pinch;
            int actionMasked = motionEvent4.getActionMasked();
            if (actionMasked == 0) {
                if (!z) {
                    if (z2 && !z2) {
                        i = 7;
                    }
                }
                i = 10;
            } else if (actionMasked == 1) {
                if (!z) {
                    if (z2 && !z2) {
                        i = 9;
                    }
                }
                i = 12;
            } else if (actionMasked != 2) {
                switch (actionMasked) {
                    case 5:
                        if (!z) {
                            if (!z2) {
                                if (!z2) {
                                    i = 1;
                                    break;
                                } else {
                                    i = 8;
                                    break;
                                }
                            }
                            i = 7;
                            break;
                        }
                        i = 10;
                        break;
                    case 6:
                        if (!z) {
                            if (!z2) {
                                if (!z2) {
                                    i = 2;
                                    break;
                                }
                            }
                            i = 9;
                            break;
                        }
                        i = 12;
                        break;
                    case 7:
                        if (!z) {
                            if (!z2) {
                                i = 3;
                                break;
                            }
                        } else {
                            i = 11;
                            break;
                        }
                        break;
                    case 8:
                        i = 6;
                        break;
                    case 9:
                        i = 4;
                        break;
                    case 10:
                        i = 5;
                        break;
                }
            }
        } else {
            int size = list.size();
            while (i < size) {
                PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
                if (PointerIconKt.changedToUpIgnoreConsumed(pointerInputChange)) {
                    i = 2;
                } else if (PointerIconKt.changedToDownIgnoreConsumed(pointerInputChange)) {
                    i = 1;
                } else {
                    i++;
                }
            }
            i = 3;
        }
        this.type = i;
    }

    public final MotionEvent getMotionEvent() {
        InternalPointerEvent internalPointerEvent = this.internalPointerEvent;
        if (internalPointerEvent != null) {
            return (MotionEvent) internalPointerEvent.pointerInputEvent.mMetadataRepo;
        }
        return null;
    }
}
