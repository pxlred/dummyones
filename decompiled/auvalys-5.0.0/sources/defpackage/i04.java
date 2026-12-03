package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class i04 extends vt8 implements h13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ List j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i04(List list, ek1 ek1Var, byte b) {
        super(1, ek1Var);
        this.i0 = b;
        this.j0 = list;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        List list = this.j0;
        ek1 ek1Var = (ek1) obj;
        switch (b) {
            case 0:
                return new i04(list, ek1Var, (byte) 0).q(dj9Var);
            default:
                return new i04(list, ek1Var, (byte) 1).q(dj9Var);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) {
        byte b = this.i0;
        List list = this.j0;
        switch (b) {
            case 0:
                x32.R(obj);
                ArrayList arrayList = new ArrayList(j81.r0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(n72.d0((xb8) it.next()));
                }
                return arrayList;
            default:
                x32.R(obj);
                ArrayList arrayList2 = new ArrayList(j81.r0(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(n72.d0((xb8) it2.next()));
                }
                return arrayList2;
        }
    }
}
