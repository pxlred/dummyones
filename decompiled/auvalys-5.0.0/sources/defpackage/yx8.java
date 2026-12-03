package defpackage;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yx8 implements px2 {
    public eq Y;
    public final ArrayList Z;
    public final ArrayDeque X = new ArrayDeque();
    public boolean h0 = false;

    public yx8(ww1 ww1Var) {
        kl8.h();
        this.Z = new ArrayList();
    }

    public final void a() {
        kl8.h();
        new vj3(3, "Camera is closed.", null);
        ArrayDeque arrayDeque = this.X;
        Iterator it = arrayDeque.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            df5.b();
            return;
        }
        arrayDeque.clear();
        ArrayList arrayList = new ArrayList(this.Z);
        if (arrayList.size() <= 0) {
            return;
        }
        um2.s(arrayList.get(0));
        throw null;
    }

    public final void b() {
        int iQ;
        kl8.h();
        Log.d("TakePictureManagerImpl", "Issue the next TakePictureRequest.");
        if (this.h0) {
            Log.d("TakePictureManagerImpl", "The class is paused.");
            return;
        }
        eq eqVar = this.Y;
        eqVar.getClass();
        kl8.h();
        eq eqVar2 = (eq) eqVar.Z;
        kl8.h();
        d6.w("The ImageReader is not initialized.", ((r77) eqVar2.Y) != null);
        r77 r77Var = (r77) eqVar2.Y;
        synchronized (r77Var.Z) {
            iQ = ((rk3) r77Var.h0).q() - r77Var.X;
        }
        if (iQ == 0) {
            Log.d("TakePictureManagerImpl", "Too many acquire images. Close image to be able to process next.");
        } else if (this.X.poll() == null) {
            Log.d("TakePictureManagerImpl", "No new request.");
        } else {
            df5.b();
        }
    }

    @Override // defpackage.px2
    public final void d(qx2 qx2Var) {
        ((u83) s55.B()).execute(new xx8((Object) this, (byte) 0));
    }
}
