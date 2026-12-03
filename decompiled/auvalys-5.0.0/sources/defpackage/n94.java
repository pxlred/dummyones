package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class n94 extends x1 {
    public MotionEvent X;
    public final int Y;
    public ArrayList Z;

    public n94(MotionEvent motionEvent, int i) {
        this.X = motionEvent;
        this.Y = i;
    }

    @Override // defpackage.u0
    public final int a() {
        return ((ArrayList) b()).size();
    }

    public final List b() {
        ArrayList arrayList = this.Z;
        if (arrayList != null) {
            return arrayList;
        }
        MotionEvent motionEvent = this.X;
        motionEvent.getClass();
        int historySize = motionEvent.getHistorySize();
        ArrayList arrayList2 = new ArrayList(historySize);
        for (int i = 0; i < historySize; i++) {
            int i2 = this.Y;
            float historicalX = motionEvent.getHistoricalX(i2, i);
            float historicalY = motionEvent.getHistoricalY(i2, i);
            if ((Float.floatToRawIntBits(historicalX) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(historicalY) & Integer.MAX_VALUE) < 2139095040) {
                arrayList2.add(new ta3(motionEvent.getHistoricalEventTime(i), (Float.floatToRawIntBits(historicalX) << 32) | (Float.floatToRawIntBits(historicalY) & 4294967295L), 0L, 1.0f));
            }
        }
        this.Z = arrayList2;
        this.X = null;
        return arrayList2;
    }

    @Override // defpackage.u0, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ta3) {
            return super.contains((ta3) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (ta3) ((ArrayList) b()).get(i);
    }

    @Override // defpackage.x1, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ta3) {
            return super.indexOf((ta3) obj);
        }
        return -1;
    }

    @Override // defpackage.x1, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ta3) {
            return super.lastIndexOf((ta3) obj);
        }
        return -1;
    }
}
