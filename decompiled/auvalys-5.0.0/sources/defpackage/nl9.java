package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class nl9 {
    public final kl9 a;
    public final sq0 b;
    public final q63 c;
    public final kl9 d;
    public final sw8 e;
    public final sw8 f;

    public nl9(kl9 kl9Var, sq0 sq0Var, q63 q63Var, kl9 kl9Var2) {
        this.a = kl9Var;
        this.b = sq0Var;
        this.c = q63Var;
        this.d = kl9Var2;
        final byte b = 0;
        this.e = new sw8(new f13(this) { // from class: ml9
            public final /* synthetic */ nl9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                nl9 nl9Var = this.Y;
                switch (b2) {
                    case 0:
                        return (qo0) nl9Var.a.get();
                    default:
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((Map) nl9Var.d.get()).entrySet()) {
                            hr0 hr0Var = (hr0) entry.getKey();
                            oz1 oz1Var = (oz1) entry.getValue();
                            sn8 sn8Var = nl9Var.a().Z;
                            sn8Var.getClass();
                            hr0Var.getClass();
                            ir0 ir0Var = (ir0) sn8Var.Z.get(hr0Var);
                            if (ir0Var != null) {
                                linkedHashMap.put(oz1Var, new tn8(ir0Var.a));
                            }
                        }
                        return q65.n0(linkedHashMap);
                }
            }
        });
        final byte b2 = 1;
        this.f = new sw8(new f13(this) { // from class: ml9
            public final /* synthetic */ nl9 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                nl9 nl9Var = this.Y;
                switch (b22) {
                    case 0:
                        return (qo0) nl9Var.a.get();
                    default:
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((Map) nl9Var.d.get()).entrySet()) {
                            hr0 hr0Var = (hr0) entry.getKey();
                            oz1 oz1Var = (oz1) entry.getValue();
                            sn8 sn8Var = nl9Var.a().Z;
                            sn8Var.getClass();
                            hr0Var.getClass();
                            ir0 ir0Var = (ir0) sn8Var.Z.get(hr0Var);
                            if (ir0Var != null) {
                                linkedHashMap.put(oz1Var, new tn8(ir0Var.a));
                            }
                        }
                        return q65.n0(linkedHashMap);
                }
            }
        });
    }

    public final qo0 a() {
        Object value = this.e.getValue();
        value.getClass();
        return (qo0) value;
    }

    public final LinkedHashSet b(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tn8 tn8Var = (tn8) ((Map) this.f.getValue()).get((oz1) it.next());
            if (tn8Var != null) {
                linkedHashSet.add(tn8Var);
            }
        }
        return linkedHashSet;
    }
}
