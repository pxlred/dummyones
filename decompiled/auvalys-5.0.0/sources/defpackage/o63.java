package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o63 {
    public final py a = rw.w(new mj8(null, null, null, null, null, null, null, null, null, null, null));

    /* JADX WARN: Removed duplicated region for block: B:64:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(o63 o63Var, wa waVar, xa xaVar, v70 v70Var, pr2 pr2Var, List list, List list2, List list3, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        pr2 pr2Var2;
        List list4;
        List list5;
        List list6;
        List list7;
        wa waVar2 = (i & 1) != 0 ? null : waVar;
        xa xaVar2 = (i & 2) != 0 ? null : xaVar;
        v70 v70Var2 = (i & 4) != 0 ? null : v70Var;
        pr2 pr2Var3 = (i & 16) != 0 ? null : pr2Var;
        List list8 = (i & 32) != 0 ? null : list;
        List list9 = (i & 64) != 0 ? null : list2;
        List list10 = (i & 128) != 0 ? null : list3;
        Boolean bool4 = (i & 256) != 0 ? null : bool;
        Boolean bool5 = (i & 512) != 0 ? null : bool2;
        Boolean bool6 = (i & 1024) != 0 ? null : bool3;
        py pyVar = o63Var.a;
        while (true) {
            Object obj = pyVar.a;
            mj8 mj8Var = (mj8) obj;
            wa waVar3 = waVar2 == null ? mj8Var.a : waVar2;
            xa xaVar3 = xaVar2 == null ? mj8Var.b : xaVar2;
            v70 v70Var3 = v70Var2 == null ? mj8Var.c : v70Var2;
            mj8Var.getClass();
            Boolean bool7 = bool6;
            pr2 pr2Var4 = pr2Var3 == null ? mj8Var.d : pr2Var3;
            if (list8 == null) {
                pr2Var2 = pr2Var4;
                list4 = mj8Var.e;
            } else {
                list4 = list8.isEmpty() ? null : list8;
                if (list4 != null) {
                    pr2Var2 = pr2Var4;
                }
            }
            if (list9 == null) {
                list5 = mj8Var.f;
            } else {
                list5 = list9.isEmpty() ? null : list9;
                if (list5 == null) {
                }
            }
            if (list10 == null) {
                list6 = list5;
                list7 = mj8Var.g;
            } else {
                list7 = list10.isEmpty() ? null : list10;
                if (list7 != null) {
                    list6 = list5;
                }
            }
            if (pyVar.a(obj, new mj8(waVar3, xaVar3, v70Var3, null, pr2Var2, list4, list6, list7, bool4 == null ? mj8Var.h : bool4, bool5 == null ? mj8Var.i : bool5, bool7 == null ? mj8Var.j : bool7))) {
                return;
            } else {
                bool6 = bool7;
            }
        }
    }

    public final mj8 a() {
        return (mj8) this.a.a;
    }

    public final LinkedHashMap b() {
        mj8 mj8VarA = a();
        mj8VarA.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        wa waVar = mj8VarA.a;
        if (waVar != null) {
            int i = waVar.a;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
            key.getClass();
            linkedHashMap.put(key, Integer.valueOf(i));
        }
        xa xaVar = mj8VarA.b;
        if (xaVar != null) {
            byte b = xaVar.a;
            CaptureRequest.Key key2 = CaptureRequest.CONTROL_AF_MODE;
            key2.getClass();
            linkedHashMap.put(key2, Integer.valueOf(b));
        }
        v70 v70Var = mj8VarA.c;
        if (v70Var != null) {
            byte b2 = v70Var.a;
            CaptureRequest.Key key3 = CaptureRequest.CONTROL_AWB_MODE;
            key3.getClass();
            linkedHashMap.put(key3, Integer.valueOf(b2));
        }
        pr2 pr2Var = mj8VarA.d;
        if (pr2Var != null) {
            byte b3 = pr2Var.a;
            CaptureRequest.Key key4 = CaptureRequest.FLASH_MODE;
            key4.getClass();
            linkedHashMap.put(key4, Integer.valueOf(b3));
        }
        List list = mj8VarA.e;
        if (list != null) {
            CaptureRequest.Key key5 = CaptureRequest.CONTROL_AE_REGIONS;
            key5.getClass();
            linkedHashMap.put(key5, list.toArray(new MeteringRectangle[0]));
        }
        List list2 = mj8VarA.f;
        if (list2 != null) {
            CaptureRequest.Key key6 = CaptureRequest.CONTROL_AF_REGIONS;
            key6.getClass();
            linkedHashMap.put(key6, list2.toArray(new MeteringRectangle[0]));
        }
        List list3 = mj8VarA.g;
        if (list3 != null) {
            CaptureRequest.Key key7 = CaptureRequest.CONTROL_AWB_REGIONS;
            key7.getClass();
            linkedHashMap.put(key7, list3.toArray(new MeteringRectangle[0]));
        }
        Boolean bool = mj8VarA.h;
        if (bool != null) {
            CaptureRequest.Key key8 = CaptureRequest.CONTROL_AE_LOCK;
            key8.getClass();
            linkedHashMap.put(key8, bool);
        }
        Boolean bool2 = mj8VarA.j;
        if (bool2 != null) {
            CaptureRequest.Key key9 = CaptureRequest.CONTROL_AWB_LOCK;
            key9.getClass();
            linkedHashMap.put(key9, bool2);
        }
        return linkedHashMap;
    }
}
