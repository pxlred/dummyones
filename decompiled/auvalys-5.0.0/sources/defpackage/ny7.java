package defpackage;

import android.media.MediaCodec;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ny7 {
    public final Collection a;
    public final boolean b;
    public final sw8 c;
    public final sw8 d;
    public final sw8 e;
    public final sw8 f;

    public ny7(Collection collection, boolean z) {
        this.a = collection;
        this.b = z;
        final byte b = 0;
        this.c = new sw8(new f13(this) { // from class: my7
            public final /* synthetic */ ny7 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:143:0x01db A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
            @Override // defpackage.f13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a() {
                int size;
                int i;
                long j;
                Map map;
                byte b2 = b;
                ny7 ny7Var = this.Y;
                switch (b2) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Collection<jl9> collection2 = ny7Var.a;
                        boolean z2 = ny7Var.b;
                        for (jl9 jl9Var : collection2) {
                            jl9Var.getClass();
                            ly7 ly7Var = z2 ? jl9Var.s : jl9Var.t;
                            ly7Var.getClass();
                            arrayList.add(ly7Var);
                            im9 im9Var = jl9Var.h;
                            im9Var.getClass();
                            arrayList2.add(im9Var);
                        }
                        int i2 = 0;
                        if (arrayList.isEmpty()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            i30 i30Var = cp8.a;
                            ArrayList arrayList3 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    ly7 ly7Var2 = (ly7) obj;
                                    j = 1;
                                    if (!ly7Var2.g.b.X.containsKey(i30Var) || ly7Var2.b().size() == 1) {
                                        if (ly7Var2.g.b.X.containsKey(i30Var)) {
                                            int size2 = arrayList.size();
                                            int i3 = 0;
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                ly7 ly7Var3 = (ly7) obj2;
                                                if (((im9) arrayList3.get(i3)).o() == km9.j0) {
                                                    ly7Var3.b().getClass();
                                                    d6.w("MeteringRepeating should contain a surface", !r14.isEmpty());
                                                    linkedHashMap.put(ly7Var3.b().get(0), 1L);
                                                } else if (ly7Var3.g.b.X.containsKey(i30Var)) {
                                                    List listB = ly7Var3.b();
                                                    listB.getClass();
                                                    if (!listB.isEmpty()) {
                                                        Object obj3 = ly7Var3.b().get(0);
                                                        Object objD = ly7Var3.g.b.d(i30Var);
                                                        objD.getClass();
                                                        linkedHashMap.put(obj3, objD);
                                                    }
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + ly7Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                    }
                                } else {
                                    j = 1;
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap);
                            }
                            map = linkedHashMap;
                        } else {
                            int size3 = arrayList.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj4 = arrayList.get(i5);
                                i5++;
                                if (((ly7) obj4).g.c == 5) {
                                    if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    map = he2.X;
                                    j = 1;
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            i30 i30Var2 = cp8.a;
                            ArrayList arrayList32 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                            }
                            map = linkedHashMap2;
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size4 = arrayList.size();
                        while (i2 < size4) {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            ly7 ly7Var4 = (ly7) obj5;
                            List<oz1> listB2 = ly7Var4.b();
                            ut0 ut0Var = ly7Var4.g;
                            for (oz1 oz1Var : listB2) {
                                k26 k26Var = ut0Var.b;
                                i30 i30Var3 = hm0.r0;
                                if (!k26Var.X.containsKey(i30Var3) || k26Var.d(i30Var3) == null) {
                                    linkedHashMap3.put(oz1Var, Long.valueOf(tt3.o0(oz1Var.j, MediaCodec.class) ? j : 0L));
                                } else {
                                    Object objD2 = k26Var.d(i30Var3);
                                    objD2.getClass();
                                    linkedHashMap3.put(oz1Var, objD2);
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        for (jl9 jl9Var2 : collection2) {
                            im9 im9Var2 = jl9Var2.h;
                            im9Var2.getClass();
                            Object objA = im9Var2.a(hm0.v0, -1);
                            objA.getClass();
                            int iIntValue = ((Number) objA).intValue();
                            Integer numValueOf = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
                            Integer num = (Integer) im9Var2.a(hm0.t0, null);
                            Long l = (Long) im9Var2.a(hm0.u0, null);
                            Integer num2 = (Integer) im9Var2.a(hm0.y0, null);
                            Set set = Build.VERSION.SDK_INT >= 31 ? (Set) im9Var2.a(hm0.A0, null) : null;
                            ly7 ly7Var5 = z2 ? jl9Var2.s : jl9Var2.t;
                            ly7Var5.getClass();
                            for (oz1 oz1Var2 : ly7Var5.b()) {
                                Long l2 = (Long) map.get(oz1Var2);
                                Long l3 = (Long) linkedHashMap3.get(oz1Var2);
                                if (l2 != null || l3 != null || numValueOf != null || num != null || l != null || num2 != null || set != null) {
                                    linkedHashMap4.put(oz1Var2, new ss8(l2, l3, numValueOf, num, l, num2, set));
                                }
                            }
                        }
                        break;
                    case 1:
                        ky7 ky7Var = new ky7();
                        for (jl9 jl9Var3 : ny7Var.a) {
                            boolean z3 = ny7Var.b;
                            jl9Var3.getClass();
                            ly7 ly7Var6 = z3 ? jl9Var3.s : jl9Var3.t;
                            ly7Var6.getClass();
                            ky7Var.a(ly7Var6);
                        }
                        break;
                    case 2:
                        sw8 sw8Var = ny7Var.d;
                        if (((ky7) sw8Var.getValue()).c()) {
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                    default:
                        if (((ky7) ny7Var.d.getValue()).c()) {
                            x30 x30Var = ny7Var.a().b;
                            if (x30Var != null) {
                                ArrayList arrayList4 = new ArrayList();
                                List listB3 = ny7Var.a().b();
                                listB3.getClass();
                                arrayList4.addAll(listB3);
                                oz1 oz1Var3 = x30Var.a;
                                oz1Var3.getClass();
                                arrayList4.add(oz1Var3);
                                List listUnmodifiableList = Collections.unmodifiableList(arrayList4);
                                if (listUnmodifiableList != null) {
                                }
                            }
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                        break;
                }
                return null;
            }
        });
        final byte b2 = 1;
        this.d = new sw8(new f13(this) { // from class: my7
            public final /* synthetic */ ny7 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:143:0x01db A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
            @Override // defpackage.f13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a() {
                int size;
                int i;
                long j;
                Map map;
                byte b22 = b2;
                ny7 ny7Var = this.Y;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Collection<jl9> collection2 = ny7Var.a;
                        boolean z2 = ny7Var.b;
                        for (jl9 jl9Var : collection2) {
                            jl9Var.getClass();
                            ly7 ly7Var = z2 ? jl9Var.s : jl9Var.t;
                            ly7Var.getClass();
                            arrayList.add(ly7Var);
                            im9 im9Var = jl9Var.h;
                            im9Var.getClass();
                            arrayList2.add(im9Var);
                        }
                        int i2 = 0;
                        if (arrayList.isEmpty()) {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            i30 i30Var2 = cp8.a;
                            ArrayList arrayList32 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    ly7 ly7Var2 = (ly7) obj;
                                    j = 1;
                                    if (!ly7Var2.g.b.X.containsKey(i30Var2) || ly7Var2.b().size() == 1) {
                                        if (ly7Var2.g.b.X.containsKey(i30Var2)) {
                                            int size2 = arrayList.size();
                                            int i3 = 0;
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                ly7 ly7Var3 = (ly7) obj2;
                                                if (((im9) arrayList32.get(i3)).o() == km9.j0) {
                                                    ly7Var3.b().getClass();
                                                    d6.w("MeteringRepeating should contain a surface", !r14.isEmpty());
                                                    linkedHashMap2.put(ly7Var3.b().get(0), 1L);
                                                } else if (ly7Var3.g.b.X.containsKey(i30Var2)) {
                                                    List listB = ly7Var3.b();
                                                    listB.getClass();
                                                    if (!listB.isEmpty()) {
                                                        Object obj3 = ly7Var3.b().get(0);
                                                        Object objD = ly7Var3.g.b.d(i30Var2);
                                                        objD.getClass();
                                                        linkedHashMap2.put(obj3, objD);
                                                    }
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + ly7Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                    }
                                } else {
                                    j = 1;
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap2);
                            }
                            map = linkedHashMap2;
                        } else {
                            int size3 = arrayList.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj4 = arrayList.get(i5);
                                i5++;
                                if (((ly7) obj4).g.c == 5) {
                                    if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    map = he2.X;
                                    j = 1;
                                }
                            }
                            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                            i30 i30Var22 = cp8.a;
                            ArrayList arrayList322 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                            }
                            map = linkedHashMap22;
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size4 = arrayList.size();
                        while (i2 < size4) {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            ly7 ly7Var4 = (ly7) obj5;
                            List<oz1> listB2 = ly7Var4.b();
                            ut0 ut0Var = ly7Var4.g;
                            for (oz1 oz1Var : listB2) {
                                k26 k26Var = ut0Var.b;
                                i30 i30Var3 = hm0.r0;
                                if (!k26Var.X.containsKey(i30Var3) || k26Var.d(i30Var3) == null) {
                                    linkedHashMap3.put(oz1Var, Long.valueOf(tt3.o0(oz1Var.j, MediaCodec.class) ? j : 0L));
                                } else {
                                    Object objD2 = k26Var.d(i30Var3);
                                    objD2.getClass();
                                    linkedHashMap3.put(oz1Var, objD2);
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        for (jl9 jl9Var2 : collection2) {
                            im9 im9Var2 = jl9Var2.h;
                            im9Var2.getClass();
                            Object objA = im9Var2.a(hm0.v0, -1);
                            objA.getClass();
                            int iIntValue = ((Number) objA).intValue();
                            Integer numValueOf = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
                            Integer num = (Integer) im9Var2.a(hm0.t0, null);
                            Long l = (Long) im9Var2.a(hm0.u0, null);
                            Integer num2 = (Integer) im9Var2.a(hm0.y0, null);
                            Set set = Build.VERSION.SDK_INT >= 31 ? (Set) im9Var2.a(hm0.A0, null) : null;
                            ly7 ly7Var5 = z2 ? jl9Var2.s : jl9Var2.t;
                            ly7Var5.getClass();
                            for (oz1 oz1Var2 : ly7Var5.b()) {
                                Long l2 = (Long) map.get(oz1Var2);
                                Long l3 = (Long) linkedHashMap3.get(oz1Var2);
                                if (l2 != null || l3 != null || numValueOf != null || num != null || l != null || num2 != null || set != null) {
                                    linkedHashMap4.put(oz1Var2, new ss8(l2, l3, numValueOf, num, l, num2, set));
                                }
                            }
                        }
                        break;
                    case 1:
                        ky7 ky7Var = new ky7();
                        for (jl9 jl9Var3 : ny7Var.a) {
                            boolean z3 = ny7Var.b;
                            jl9Var3.getClass();
                            ly7 ly7Var6 = z3 ? jl9Var3.s : jl9Var3.t;
                            ly7Var6.getClass();
                            ky7Var.a(ly7Var6);
                        }
                        break;
                    case 2:
                        sw8 sw8Var = ny7Var.d;
                        if (((ky7) sw8Var.getValue()).c()) {
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                    default:
                        if (((ky7) ny7Var.d.getValue()).c()) {
                            x30 x30Var = ny7Var.a().b;
                            if (x30Var != null) {
                                ArrayList arrayList4 = new ArrayList();
                                List listB3 = ny7Var.a().b();
                                listB3.getClass();
                                arrayList4.addAll(listB3);
                                oz1 oz1Var3 = x30Var.a;
                                oz1Var3.getClass();
                                arrayList4.add(oz1Var3);
                                List listUnmodifiableList = Collections.unmodifiableList(arrayList4);
                                if (listUnmodifiableList != null) {
                                }
                            }
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                        break;
                }
                return null;
            }
        });
        final byte b3 = 2;
        this.e = new sw8(new f13(this) { // from class: my7
            public final /* synthetic */ ny7 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:143:0x01db A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
            @Override // defpackage.f13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a() {
                int size;
                int i;
                long j;
                Map map;
                byte b22 = b3;
                ny7 ny7Var = this.Y;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Collection<jl9> collection2 = ny7Var.a;
                        boolean z2 = ny7Var.b;
                        for (jl9 jl9Var : collection2) {
                            jl9Var.getClass();
                            ly7 ly7Var = z2 ? jl9Var.s : jl9Var.t;
                            ly7Var.getClass();
                            arrayList.add(ly7Var);
                            im9 im9Var = jl9Var.h;
                            im9Var.getClass();
                            arrayList2.add(im9Var);
                        }
                        int i2 = 0;
                        if (arrayList.isEmpty()) {
                            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
                            i30 i30Var22 = cp8.a;
                            ArrayList arrayList322 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    ly7 ly7Var2 = (ly7) obj;
                                    j = 1;
                                    if (!ly7Var2.g.b.X.containsKey(i30Var22) || ly7Var2.b().size() == 1) {
                                        if (ly7Var2.g.b.X.containsKey(i30Var22)) {
                                            int size2 = arrayList.size();
                                            int i3 = 0;
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                ly7 ly7Var3 = (ly7) obj2;
                                                if (((im9) arrayList322.get(i3)).o() == km9.j0) {
                                                    ly7Var3.b().getClass();
                                                    d6.w("MeteringRepeating should contain a surface", !r14.isEmpty());
                                                    linkedHashMap22.put(ly7Var3.b().get(0), 1L);
                                                } else if (ly7Var3.g.b.X.containsKey(i30Var22)) {
                                                    List listB = ly7Var3.b();
                                                    listB.getClass();
                                                    if (!listB.isEmpty()) {
                                                        Object obj3 = ly7Var3.b().get(0);
                                                        Object objD = ly7Var3.g.b.d(i30Var22);
                                                        objD.getClass();
                                                        linkedHashMap22.put(obj3, objD);
                                                    }
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + ly7Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                    }
                                } else {
                                    j = 1;
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap22);
                            }
                            map = linkedHashMap22;
                        } else {
                            int size3 = arrayList.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj4 = arrayList.get(i5);
                                i5++;
                                if (((ly7) obj4).g.c == 5) {
                                    if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    map = he2.X;
                                    j = 1;
                                }
                            }
                            LinkedHashMap linkedHashMap222 = new LinkedHashMap();
                            i30 i30Var222 = cp8.a;
                            ArrayList arrayList3222 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                            }
                            map = linkedHashMap222;
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size4 = arrayList.size();
                        while (i2 < size4) {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            ly7 ly7Var4 = (ly7) obj5;
                            List<oz1> listB2 = ly7Var4.b();
                            ut0 ut0Var = ly7Var4.g;
                            for (oz1 oz1Var : listB2) {
                                k26 k26Var = ut0Var.b;
                                i30 i30Var3 = hm0.r0;
                                if (!k26Var.X.containsKey(i30Var3) || k26Var.d(i30Var3) == null) {
                                    linkedHashMap3.put(oz1Var, Long.valueOf(tt3.o0(oz1Var.j, MediaCodec.class) ? j : 0L));
                                } else {
                                    Object objD2 = k26Var.d(i30Var3);
                                    objD2.getClass();
                                    linkedHashMap3.put(oz1Var, objD2);
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        for (jl9 jl9Var2 : collection2) {
                            im9 im9Var2 = jl9Var2.h;
                            im9Var2.getClass();
                            Object objA = im9Var2.a(hm0.v0, -1);
                            objA.getClass();
                            int iIntValue = ((Number) objA).intValue();
                            Integer numValueOf = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
                            Integer num = (Integer) im9Var2.a(hm0.t0, null);
                            Long l = (Long) im9Var2.a(hm0.u0, null);
                            Integer num2 = (Integer) im9Var2.a(hm0.y0, null);
                            Set set = Build.VERSION.SDK_INT >= 31 ? (Set) im9Var2.a(hm0.A0, null) : null;
                            ly7 ly7Var5 = z2 ? jl9Var2.s : jl9Var2.t;
                            ly7Var5.getClass();
                            for (oz1 oz1Var2 : ly7Var5.b()) {
                                Long l2 = (Long) map.get(oz1Var2);
                                Long l3 = (Long) linkedHashMap3.get(oz1Var2);
                                if (l2 != null || l3 != null || numValueOf != null || num != null || l != null || num2 != null || set != null) {
                                    linkedHashMap4.put(oz1Var2, new ss8(l2, l3, numValueOf, num, l, num2, set));
                                }
                            }
                        }
                        break;
                    case 1:
                        ky7 ky7Var = new ky7();
                        for (jl9 jl9Var3 : ny7Var.a) {
                            boolean z3 = ny7Var.b;
                            jl9Var3.getClass();
                            ly7 ly7Var6 = z3 ? jl9Var3.s : jl9Var3.t;
                            ly7Var6.getClass();
                            ky7Var.a(ly7Var6);
                        }
                        break;
                    case 2:
                        sw8 sw8Var = ny7Var.d;
                        if (((ky7) sw8Var.getValue()).c()) {
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                    default:
                        if (((ky7) ny7Var.d.getValue()).c()) {
                            x30 x30Var = ny7Var.a().b;
                            if (x30Var != null) {
                                ArrayList arrayList4 = new ArrayList();
                                List listB3 = ny7Var.a().b();
                                listB3.getClass();
                                arrayList4.addAll(listB3);
                                oz1 oz1Var3 = x30Var.a;
                                oz1Var3.getClass();
                                arrayList4.add(oz1Var3);
                                List listUnmodifiableList = Collections.unmodifiableList(arrayList4);
                                if (listUnmodifiableList != null) {
                                }
                            }
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                        break;
                }
                return null;
            }
        });
        final byte b4 = 3;
        this.f = new sw8(new f13(this) { // from class: my7
            public final /* synthetic */ ny7 Y;

            {
                this.Y = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:143:0x01db A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0116  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
            @Override // defpackage.f13
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a() {
                int size;
                int i;
                long j;
                Map map;
                byte b22 = b4;
                ny7 ny7Var = this.Y;
                switch (b22) {
                    case 0:
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        Collection<jl9> collection2 = ny7Var.a;
                        boolean z2 = ny7Var.b;
                        for (jl9 jl9Var : collection2) {
                            jl9Var.getClass();
                            ly7 ly7Var = z2 ? jl9Var.s : jl9Var.t;
                            ly7Var.getClass();
                            arrayList.add(ly7Var);
                            im9 im9Var = jl9Var.h;
                            im9Var.getClass();
                            arrayList2.add(im9Var);
                        }
                        int i2 = 0;
                        if (arrayList.isEmpty()) {
                            LinkedHashMap linkedHashMap222 = new LinkedHashMap();
                            i30 i30Var222 = cp8.a;
                            ArrayList arrayList3222 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    ly7 ly7Var2 = (ly7) obj;
                                    j = 1;
                                    if (!ly7Var2.g.b.X.containsKey(i30Var222) || ly7Var2.b().size() == 1) {
                                        if (ly7Var2.g.b.X.containsKey(i30Var222)) {
                                            int size2 = arrayList.size();
                                            int i3 = 0;
                                            int i4 = 0;
                                            while (i4 < size2) {
                                                Object obj2 = arrayList.get(i4);
                                                i4++;
                                                ly7 ly7Var3 = (ly7) obj2;
                                                if (((im9) arrayList3222.get(i3)).o() == km9.j0) {
                                                    ly7Var3.b().getClass();
                                                    d6.w("MeteringRepeating should contain a surface", !r14.isEmpty());
                                                    linkedHashMap222.put(ly7Var3.b().get(0), 1L);
                                                } else if (ly7Var3.g.b.X.containsKey(i30Var222)) {
                                                    List listB = ly7Var3.b();
                                                    listB.getClass();
                                                    if (!listB.isEmpty()) {
                                                        Object obj3 = ly7Var3.b().get(0);
                                                        Object objD = ly7Var3.g.b.d(i30Var222);
                                                        objD.getClass();
                                                        linkedHashMap222.put(obj3, objD);
                                                    }
                                                }
                                                i3++;
                                            }
                                        }
                                    } else if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "StreamUseCaseUtil: SessionConfig has stream use case but also contains " + ly7Var2.b().size() + " surfaces, abort populateSurfaceToStreamUseCaseMapping().");
                                    }
                                } else {
                                    j = 1;
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                                Log.d("CXCP", "populateSurfaceToStreamUseCaseMapping() - streamUseCaseMap = " + linkedHashMap222);
                            }
                            map = linkedHashMap222;
                        } else {
                            int size3 = arrayList.size();
                            int i5 = 0;
                            while (i5 < size3) {
                                Object obj4 = arrayList.get(i5);
                                i5++;
                                if (((ly7) obj4).g.c == 5) {
                                    if (o32.P(6, "CXCP")) {
                                        Log.e("CXCP", "ZSL in populateSurfaceToStreamUseCaseMapping()");
                                    }
                                    map = he2.X;
                                    j = 1;
                                }
                            }
                            LinkedHashMap linkedHashMap2222 = new LinkedHashMap();
                            i30 i30Var2222 = cp8.a;
                            ArrayList arrayList32222 = new ArrayList(arrayList2);
                            size = arrayList.size();
                            i = 0;
                            while (true) {
                                if (i >= size) {
                                }
                            }
                            if (o32.P(3, "CXCP")) {
                            }
                            map = linkedHashMap2222;
                        }
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        int size4 = arrayList.size();
                        while (i2 < size4) {
                            Object obj5 = arrayList.get(i2);
                            i2++;
                            ly7 ly7Var4 = (ly7) obj5;
                            List<oz1> listB2 = ly7Var4.b();
                            ut0 ut0Var = ly7Var4.g;
                            for (oz1 oz1Var : listB2) {
                                k26 k26Var = ut0Var.b;
                                i30 i30Var3 = hm0.r0;
                                if (!k26Var.X.containsKey(i30Var3) || k26Var.d(i30Var3) == null) {
                                    linkedHashMap3.put(oz1Var, Long.valueOf(tt3.o0(oz1Var.j, MediaCodec.class) ? j : 0L));
                                } else {
                                    Object objD2 = k26Var.d(i30Var3);
                                    objD2.getClass();
                                    linkedHashMap3.put(oz1Var, objD2);
                                }
                            }
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        for (jl9 jl9Var2 : collection2) {
                            im9 im9Var2 = jl9Var2.h;
                            im9Var2.getClass();
                            Object objA = im9Var2.a(hm0.v0, -1);
                            objA.getClass();
                            int iIntValue = ((Number) objA).intValue();
                            Integer numValueOf = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
                            Integer num = (Integer) im9Var2.a(hm0.t0, null);
                            Long l = (Long) im9Var2.a(hm0.u0, null);
                            Integer num2 = (Integer) im9Var2.a(hm0.y0, null);
                            Set set = Build.VERSION.SDK_INT >= 31 ? (Set) im9Var2.a(hm0.A0, null) : null;
                            ly7 ly7Var5 = z2 ? jl9Var2.s : jl9Var2.t;
                            ly7Var5.getClass();
                            for (oz1 oz1Var2 : ly7Var5.b()) {
                                Long l2 = (Long) map.get(oz1Var2);
                                Long l3 = (Long) linkedHashMap3.get(oz1Var2);
                                if (l2 != null || l3 != null || numValueOf != null || num != null || l != null || num2 != null || set != null) {
                                    linkedHashMap4.put(oz1Var2, new ss8(l2, l3, numValueOf, num, l, num2, set));
                                }
                            }
                        }
                        break;
                    case 1:
                        ky7 ky7Var = new ky7();
                        for (jl9 jl9Var3 : ny7Var.a) {
                            boolean z3 = ny7Var.b;
                            jl9Var3.getClass();
                            ly7 ly7Var6 = z3 ? jl9Var3.s : jl9Var3.t;
                            ly7Var6.getClass();
                            ky7Var.a(ly7Var6);
                        }
                        break;
                    case 2:
                        sw8 sw8Var = ny7Var.d;
                        if (((ky7) sw8Var.getValue()).c()) {
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                    default:
                        if (((ky7) ny7Var.d.getValue()).c()) {
                            x30 x30Var = ny7Var.a().b;
                            if (x30Var != null) {
                                ArrayList arrayList4 = new ArrayList();
                                List listB3 = ny7Var.a().b();
                                listB3.getClass();
                                arrayList4.addAll(listB3);
                                oz1 oz1Var3 = x30Var.a;
                                oz1Var3.getClass();
                                arrayList4.add(oz1Var3);
                                List listUnmodifiableList = Collections.unmodifiableList(arrayList4);
                                if (listUnmodifiableList != null) {
                                }
                            }
                            break;
                        } else {
                            qi0.p("Check failed.");
                            break;
                        }
                        break;
                }
                return null;
            }
        });
    }

    public final ly7 a() {
        Object value = this.e.getValue();
        value.getClass();
        return (ly7) value;
    }

    public final void b(oz1 oz1Var) {
        ek1 ek1Var;
        Object next;
        oz1Var.getClass();
        if (o32.P(3, "CXCP")) {
            Log.d("CXCP", "Unavailable " + oz1Var + ", notify SessionConfig invalid");
        }
        Iterator it = this.a.iterator();
        while (true) {
            ek1Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jl9 jl9Var = (jl9) next;
            jl9Var.getClass();
            ly7 ly7Var = this.b ? jl9Var.s : jl9Var.t;
            ly7Var.getClass();
            if (ly7Var.b().contains(oz1Var)) {
                break;
            }
        }
        jl9 jl9Var2 = (jl9) next;
        ly7 ly7Var2 = jl9Var2 != null ? jl9Var2.s : null;
        px1 px1Var = w32.a;
        rr5.Y(r55.h(q55.a.j0), null, null, new hr((Object) ly7Var2, ek1Var, (byte) 17), 3);
    }
}
