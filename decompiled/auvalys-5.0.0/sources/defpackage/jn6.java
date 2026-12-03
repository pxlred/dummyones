package defpackage;

import android.os.Build;
import android.view.MotionEvent;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jn6 {
    public final List a;
    public final xi b;
    public final int c;
    public final int d;
    public final int e;
    public int f;

    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jn6(List list, xi xiVar) {
        MotionEvent motionEventA;
        this.a = list;
        this.b = xiVar;
        int i = 0;
        this.c = (Build.VERSION.SDK_INT < 29 || (motionEventA = a()) == null) ? 0 : motionEventA.getClassification();
        MotionEvent motionEventA2 = a();
        this.d = motionEventA2 != null ? motionEventA2.getButtonState() : 0;
        MotionEvent motionEventA3 = a();
        this.e = motionEventA3 != null ? motionEventA3.getMetaState() : 0;
        MotionEvent motionEventA4 = a();
        if (motionEventA4 != null) {
            boolean z = (xiVar != null ? xiVar.n() : null) == in6.i0;
            boolean z2 = (xiVar != null ? xiVar.n() : null) == in6.h0;
            int actionMasked = motionEventA4.getActionMasked();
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
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        i = 5;
                        break;
                }
            }
        } else {
            int size = list.size();
            while (i < size) {
                rn6 rn6Var = (rn6) list.get(i);
                if (s22.s(rn6Var)) {
                    i = 2;
                } else if (s22.q(rn6Var)) {
                    i = 1;
                } else {
                    i++;
                }
            }
            i = 3;
        }
        this.f = i;
    }

    public final MotionEvent a() {
        xi xiVar = this.b;
        if (xiVar != null) {
            return (MotionEvent) ((z44) xiVar.h0).Z;
        }
        return null;
    }
}
