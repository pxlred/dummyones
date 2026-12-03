package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bk7 extends OrientationEventListener {
    public final /* synthetic */ ck7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk7(ck7 ck7Var, Context context) {
        super(context);
        this.a = ck7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0025  */
    @Override // android.view.OrientationEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onOrientationChanged(int i) {
        List listS1;
        if (i == -1) {
            return;
        }
        ck7 ck7Var = this.a;
        int i2 = 1;
        if (ck7Var.e == -1) {
            if (i < 0 || i >= 45) {
                if (45 <= i && i < 135) {
                    i2 = 3;
                } else if (135 <= i && i < 225) {
                    i2 = 2;
                } else if (225 > i || i >= 315) {
                    i2 = 0;
                }
            }
        } else if ((i < 0 || i >= 40) && (320 > i || i >= 360)) {
            if (50 > i || i >= 130) {
                if (140 > i || i >= 220) {
                    if (230 > i || i >= 310) {
                        i2 = ck7Var.e;
                    }
                }
            }
        }
        ck7 ck7Var2 = this.a;
        if (ck7Var2.e != i2) {
            ck7Var2.e = i2;
            synchronized (ck7Var2.a) {
                listS1 = i81.s1(ck7Var2.d.values());
            }
            Iterator it = listS1.iterator();
            while (it.hasNext()) {
                ((ak7) it.next()).a(i2);
            }
        }
    }
}
