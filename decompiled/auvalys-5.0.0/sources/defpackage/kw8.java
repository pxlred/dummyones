package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class kw8 extends vt8 implements h13 {
    public final /* synthetic */ byte i0 = 0;
    public boolean j0;
    public final /* synthetic */ boolean k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw8(bq bqVar, fk6 fk6Var, boolean z, ek1 ek1Var) {
        super(1, ek1Var);
        this.l0 = bqVar;
        this.m0 = fk6Var;
        this.k0 = z;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        Object obj2 = this.m0;
        boolean z = this.k0;
        Object obj3 = this.l0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new kw8((bq) obj3, (fk6) obj2, z, ek1Var).q(dj9Var);
            default:
                return new kw8((LinkedHashSet) obj3, z, (am9) obj2, ek1Var).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        boolean z = this.k0;
        Object obj2 = this.l0;
        jm1 jm1Var = jm1.X;
        Object obj3 = this.m0;
        switch (b) {
            case 0:
                boolean z2 = this.j0;
                if (!z2) {
                    x32.R(obj);
                    this.j0 = true;
                    if (rw8.a.g((bq) obj2, (fk6) obj3, z, this) == jm1Var) {
                        return jm1Var;
                    }
                } else {
                    if (!z2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x32.R(obj);
                }
                return dj9.a;
            default:
                am9 am9Var = (am9) obj3;
                LinkedHashMap linkedHashMap = am9Var.k;
                boolean z3 = this.j0;
                boolean z4 = true;
                if (z3) {
                    if (z3) {
                        x32.R(obj);
                        return obj;
                    }
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                x32.R(obj);
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl: Building SessionConfig...");
                }
                ny7 ny7Var = new ny7((LinkedHashSet) obj2, z);
                ly7 ly7VarA = ((ky7) ny7Var.d.getValue()).c() ? ny7Var.a() : null;
                if (ly7VarA == null) {
                    if (o32.P(3, "CXCP")) {
                        Log.d("CXCP", "Using default SessionConfig");
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    HashSet hashSet = new HashSet();
                    mq5 mq5VarV = mq5.v();
                    ArrayList arrayList = new ArrayList();
                    br5 br5VarA = br5.a();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList(linkedHashSet);
                    ArrayList arrayList6 = new ArrayList(arrayList2);
                    ArrayList arrayList7 = new ArrayList(arrayList3);
                    ArrayList arrayList8 = new ArrayList(arrayList4);
                    ArrayList arrayList9 = new ArrayList(hashSet);
                    k26 k26VarM = k26.m(mq5VarV);
                    ArrayList arrayList10 = new ArrayList(arrayList);
                    rx8 rx8Var = rx8.b;
                    ArrayMap arrayMap = new ArrayMap();
                    ArrayMap arrayMap2 = br5VarA.a;
                    for (String str : arrayMap2.keySet()) {
                        arrayMap.put(str, arrayMap2.get(str));
                    }
                    z4 = true;
                    ly7VarA = new ly7(arrayList5, arrayList6, arrayList7, arrayList8, new ut0(arrayList9, k26VarM, 1, arrayList10, new rx8(arrayMap)), null, null, 0, null);
                }
                ut0 ut0Var = ly7VarA.g;
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl: SessionConfig built. Updating state...");
                }
                ed1 ed1Var = am9.l;
                fg fgVar = am9Var.e.d;
                gm0 gm0Var = new gm0((byte) 0);
                if (!ut0Var.a().equals(z30.h)) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
                    key.getClass();
                    gm0Var.Y.y(st3.o(key), ut0Var.a());
                }
                gm0Var.b(ut0Var.b);
                rx8 rx8Var2 = ut0Var.e;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                ArrayMap arrayMap3 = rx8Var2.a;
                Set<String> setKeySet = arrayMap3.keySet();
                setKeySet.getClass();
                for (String str2 : setKeySet) {
                    Object obj4 = arrayMap3.get(str2);
                    obj4.getClass();
                    linkedHashMap2.put(str2, obj4);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
                fgVar.getClass();
                List list = ut0Var.d;
                list.getClass();
                xm0 xm0Var = new xm0();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    xm0Var.a((ym0) it.next(), fgVar);
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(r65.g0(1));
                linkedHashSet2.add(new cf7[]{xm0Var}[0]);
                linkedHashMap.put(tl9.X, new wl9(gm0Var, linkedHashMap3, linkedHashSet2, new tf7(ut0Var.c)));
                nl9 nl9Var = am9Var.c;
                List listUnmodifiableList = Collections.unmodifiableList(ut0Var.a);
                listUnmodifiableList.getClass();
                LinkedHashSet linkedHashSetB = nl9Var.b(listUnmodifiableList);
                if (o32.P(3, "CXCP")) {
                    Log.d("CXCP", "UseCaseCameraRequestControlImpl: State update processing.");
                }
                wl9 wl9VarJ = am9.j(linkedHashMap);
                this.j0 = z4;
                Object objM = am9Var.m(wl9VarJ, linkedHashSetB, this);
                return objM == jm1Var ? jm1Var : objM;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw8(LinkedHashSet linkedHashSet, boolean z, am9 am9Var, ek1 ek1Var) {
        super(1, ek1Var);
        this.l0 = linkedHashSet;
        this.k0 = z;
        this.m0 = am9Var;
    }
}
