package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zd1 {
    public final List a;
    public final List b;
    public final List c;
    public List d;
    public List e;
    public final sw8 f;
    public final sw8 g;

    public zd1(List list, List list2, List list3, List list4, List list5) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        final byte b = 0;
        this.f = new sw8(new f13(this) { // from class: xd1
            public final /* synthetic */ zd1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b2 = b;
                ge2 ge2Var = ge2.X;
                int i = 0;
                zd1 zd1Var = this.Y;
                switch (b2) {
                    case 0:
                        List list6 = zd1Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            n81.v0(arrayList, (List) ((f13) list6.get(i)).a());
                            i++;
                        }
                        zd1Var.d = ge2Var;
                        return arrayList;
                    default:
                        List list7 = zd1Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            n81.v0(arrayList2, (List) ((f13) list7.get(i)).a());
                            i++;
                        }
                        zd1Var.e = ge2Var;
                        return arrayList2;
                }
            }
        });
        final byte b2 = 1;
        this.g = new sw8(new f13(this) { // from class: xd1
            public final /* synthetic */ zd1 Y;

            {
                this.Y = this;
            }

            @Override // defpackage.f13
            public final Object a() {
                byte b22 = b2;
                ge2 ge2Var = ge2.X;
                int i = 0;
                zd1 zd1Var = this.Y;
                switch (b22) {
                    case 0:
                        List list6 = zd1Var.d;
                        ArrayList arrayList = new ArrayList();
                        int size = list6.size();
                        while (i < size) {
                            n81.v0(arrayList, (List) ((f13) list6.get(i)).a());
                            i++;
                        }
                        zd1Var.d = ge2Var;
                        return arrayList;
                    default:
                        List list7 = zd1Var.e;
                        ArrayList arrayList2 = new ArrayList();
                        int size2 = list7.size();
                        while (i < size2) {
                            n81.v0(arrayList2, (List) ((f13) list7.get(i)).a());
                            i++;
                        }
                        zd1Var.e = ge2Var;
                        return arrayList2;
                }
            }
        });
    }
}
