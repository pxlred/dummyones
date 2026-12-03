package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jk1 {
    public static final Map f;
    public static final ed1 g;
    public static final List h;
    public static final List i;
    public static final List j;
    public static final ed1 k;
    public final g63 a;
    public final lp0 b;
    public final o63 c;
    public final yk4 d;
    public ed1 e;

    static {
        r55.Z(2, 4, 3);
        r55.Z(2, 3);
        r55.Z(2, 6, 4, 5);
        r55.Y(3);
        r55.Y(3);
        r55.Z(4, 5);
        r55.Z(2, 4, 3);
        r55.Z(2, 3);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
        Collections.singletonMap(key, 1).getClass();
        Map mapSingletonMap = Collections.singletonMap(key, 2);
        mapSingletonMap.getClass();
        f = mapSingletonMap;
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER;
        Collections.singletonMap(key2, 1).getClass();
        q65.i0(new g76(key, 1), new g76(key2, 1));
        g = l6a.b(new vg7(4, (pz1) null, 6));
        h = r55.Z(0, 1, 2, 4);
        List listZ = r55.Z(0, 3, 1, 2, 6);
        i = listZ;
        j = r55.Z(0, 1, 2);
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_LOCK;
        Boolean bool = Boolean.TRUE;
        Collections.singletonMap(key3, bool).getClass();
        q65.i0(new g76(key, 2), new g76(key3, bool));
        Collections.singletonMap(key3, Boolean.FALSE).getClass();
        Collections.singletonMap(key2, 2).getClass();
        q65.i0(new g76(key, 2), new g76(key2, 2));
        Map mapSingletonMap2 = Collections.singletonMap(CaptureResult.CONTROL_AF_STATE, listZ);
        mapSingletonMap2.getClass();
        new y41(mapSingletonMap2, (byte) 4);
        k = l6a.b(new vg7(0, (pz1) null, 4));
    }

    public jk1(g63 g63Var, lp0 lp0Var, o63 o63Var, yk4 yk4Var) {
        g63Var.getClass();
        lp0Var.getClass();
        o63Var.getClass();
        yk4Var.getClass();
        this.a = g63Var;
        this.b = lp0Var;
        this.c = o63Var;
        this.d = yk4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ed1 a(wa waVar, xa xaVar, v70 v70Var, pr2 pr2Var, List list, List list2, List list3) {
        mj8 mj8Var;
        byte b;
        if (this.a.b.l() == null) {
            o63.c(this.c, waVar, xaVar, v70Var, pr2Var, list, list2, list3, null, null, null, 1792);
            this.a.e(this.c.b());
            return g;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (waVar != null) {
            int i2 = waVar.a;
            CaptureResult.Key key = CaptureResult.CONTROL_AE_MODE;
            key.getClass();
        }
        if (xaVar != null) {
            byte b2 = xaVar.a;
            CaptureResult.Key key2 = CaptureResult.CONTROL_AF_MODE;
            key2.getClass();
        }
        if (v70Var != null) {
            byte b3 = v70Var.a;
            CaptureResult.Key key3 = CaptureResult.CONTROL_AWB_MODE;
            key3.getClass();
        }
        if (pr2Var != null) {
            byte b4 = pr2Var.a;
            CaptureResult.Key key4 = CaptureResult.FLASH_MODE;
            key4.getClass();
        }
        wg7 wg7Var = new wg7(new y41(q65.n0(linkedHashMap), (byte) 4), null, null);
        yk4 yk4Var = this.d;
        yk4Var.getClass();
        yk4Var.X.add(wg7Var);
        mj8 mj8VarA = this.c.a();
        o63.c(this.c, waVar, xaVar, v70Var, pr2Var, list, list2, list3, null, null, null, 512);
        LinkedHashMap linkedHashMapB = this.c.b();
        if (xaVar != null && ((b = xaVar.a) == 3 || b == 4)) {
            mj8Var = mj8VarA;
            if (!tt3.o0(mj8Var.b, xaVar)) {
            }
            tt3.o0(mj8Var.i, Boolean.TRUE);
            this.a.e(linkedHashMapB);
            ed1 ed1Var = wg7Var.h0;
            synchronized (this) {
                try {
                    Log.d("CXCP", "Controller3A#update3A: cancelling previous request " + this.e);
                    ed1 ed1Var2 = this.e;
                    if (ed1Var2 != null) {
                        CancellationException cancellationException = new CancellationException("A newer call for 3A state update initiated.");
                        cancellationException.initCause(null);
                        ed1Var2.j(cancellationException);
                    }
                    this.e = ed1Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return ed1Var;
        }
        mj8Var = mj8VarA;
        tt3.o0(mj8Var.i, Boolean.TRUE);
        this.a.e(linkedHashMapB);
        ed1 ed1Var3 = wg7Var.h0;
        synchronized (this) {
        }
    }
}
