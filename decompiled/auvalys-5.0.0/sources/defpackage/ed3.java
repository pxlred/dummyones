package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class ed3 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ ArrayList Z;

    public /* synthetic */ ed3(String str, ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = arrayList;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        byte b = this.X;
        ArrayList arrayList = this.Z;
        String str = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0(str);
                try {
                    int size = arrayList.size();
                    int i = 0;
                    int i2 = 1;
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        rm7VarZ0.C(i2, (String) obj2);
                        i2++;
                    }
                    int iD = d6.D(rm7VarZ0, "id");
                    int iD2 = d6.D(rm7VarZ0, "name");
                    int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
                    int iD4 = d6.D(rm7VarZ0, "isChannel");
                    int iD5 = d6.D(rm7VarZ0, "followedAt");
                    int iD6 = d6.D(rm7VarZ0, "updatedAt");
                    int iD7 = d6.D(rm7VarZ0, "podcastChannel");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ0.u0()) {
                        arrayList2.add(new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0));
                    }
                    rm7VarZ0.close();
                    return arrayList2;
                } catch (Throwable th) {
                    rm7VarZ0.close();
                    throw th;
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7 rm7VarZ02 = pm7Var2.z0(str);
                try {
                    int i3 = 0;
                    int i4 = 1;
                    for (int size2 = arrayList.size(); i3 < size2; size2 = size2) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        rm7VarZ02.C(i4, (String) obj3);
                        i4++;
                    }
                    int iD8 = d6.D(rm7VarZ02, "id");
                    int iD9 = d6.D(rm7VarZ02, "title");
                    int iD10 = d6.D(rm7VarZ02, "artistNames");
                    int iD11 = d6.D(rm7VarZ02, "artistIds");
                    int iD12 = d6.D(rm7VarZ02, "year");
                    int iD13 = d6.D(rm7VarZ02, "thumbnailUrl");
                    int iD14 = d6.D(rm7VarZ02, "playlistId");
                    int iD15 = d6.D(rm7VarZ02, "songCount");
                    int iD16 = d6.D(rm7VarZ02, "savedAt");
                    int iD17 = d6.D(rm7VarZ02, "updatedAt");
                    int iD18 = d6.D(rm7VarZ02, "uploaded");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ02.u0()) {
                        arrayList3.add(new dc(rm7VarZ02.X(iD8), rm7VarZ02.X(iD9), rm7VarZ02.X(iD10), rm7VarZ02.X(iD11), rm7VarZ02.isNull(iD12) ? null : Integer.valueOf((int) rm7VarZ02.getLong(iD12)), rm7VarZ02.isNull(iD13) ? null : rm7VarZ02.X(iD13), rm7VarZ02.isNull(iD14) ? null : rm7VarZ02.X(iD14), rm7VarZ02.isNull(iD15) ? null : Integer.valueOf((int) rm7VarZ02.getLong(iD15)), rm7VarZ02.isNull(iD16) ? null : Long.valueOf(rm7VarZ02.getLong(iD16)), rm7VarZ02.getLong(iD17), ((int) rm7VarZ02.getLong(iD18)) != 0));
                    }
                    rm7VarZ02.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    rm7VarZ02.close();
                    throw th2;
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7 rm7VarZ03 = pm7Var3.z0(str);
                try {
                    int size3 = arrayList.size();
                    int i5 = 0;
                    int i6 = 1;
                    while (i5 < size3) {
                        Object obj4 = arrayList.get(i5);
                        i5++;
                        rm7VarZ03.C(i6, (String) obj4);
                        i6++;
                    }
                    int iD19 = d6.D(rm7VarZ03, "id");
                    int iD20 = d6.D(rm7VarZ03, "name");
                    int iD21 = d6.D(rm7VarZ03, "thumbnailUrl");
                    int iD22 = d6.D(rm7VarZ03, "isChannel");
                    int iD23 = d6.D(rm7VarZ03, "followedAt");
                    int iD24 = d6.D(rm7VarZ03, "updatedAt");
                    int iD25 = d6.D(rm7VarZ03, "podcastChannel");
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ03.u0()) {
                        arrayList4.add(new bu(rm7VarZ03.X(iD19), rm7VarZ03.X(iD20), rm7VarZ03.isNull(iD21) ? null : rm7VarZ03.X(iD21), ((int) rm7VarZ03.getLong(iD22)) != 0, rm7VarZ03.isNull(iD23) ? null : Long.valueOf(rm7VarZ03.getLong(iD23)), rm7VarZ03.getLong(iD24), ((int) rm7VarZ03.getLong(iD25)) != 0));
                    }
                    rm7VarZ03.close();
                    return arrayList4;
                } catch (Throwable th3) {
                    rm7VarZ03.close();
                    throw th3;
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7 rm7VarZ04 = pm7Var4.z0(str);
                try {
                    int i7 = 0;
                    int i8 = 1;
                    for (int size4 = arrayList.size(); i7 < size4; size4 = size4) {
                        Object obj5 = arrayList.get(i7);
                        i7++;
                        rm7VarZ04.C(i8, (String) obj5);
                        i8++;
                    }
                    int iD26 = d6.D(rm7VarZ04, "id");
                    int iD27 = d6.D(rm7VarZ04, "title");
                    int iD28 = d6.D(rm7VarZ04, "artistNames");
                    int iD29 = d6.D(rm7VarZ04, "artistIds");
                    int iD30 = d6.D(rm7VarZ04, "year");
                    int iD31 = d6.D(rm7VarZ04, "thumbnailUrl");
                    int iD32 = d6.D(rm7VarZ04, "playlistId");
                    int iD33 = d6.D(rm7VarZ04, "songCount");
                    int iD34 = d6.D(rm7VarZ04, "savedAt");
                    int iD35 = d6.D(rm7VarZ04, "updatedAt");
                    int iD36 = d6.D(rm7VarZ04, "uploaded");
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ04.u0()) {
                        arrayList5.add(new dc(rm7VarZ04.X(iD26), rm7VarZ04.X(iD27), rm7VarZ04.X(iD28), rm7VarZ04.X(iD29), rm7VarZ04.isNull(iD30) ? null : Integer.valueOf((int) rm7VarZ04.getLong(iD30)), rm7VarZ04.isNull(iD31) ? null : rm7VarZ04.X(iD31), rm7VarZ04.isNull(iD32) ? null : rm7VarZ04.X(iD32), rm7VarZ04.isNull(iD33) ? null : Integer.valueOf((int) rm7VarZ04.getLong(iD33)), rm7VarZ04.isNull(iD34) ? null : Long.valueOf(rm7VarZ04.getLong(iD34)), rm7VarZ04.getLong(iD35), ((int) rm7VarZ04.getLong(iD36)) != 0));
                    }
                    rm7VarZ04.close();
                    return arrayList5;
                } catch (Throwable th4) {
                    rm7VarZ04.close();
                    throw th4;
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7 rm7VarZ05 = pm7Var5.z0(str);
                try {
                    int size5 = arrayList.size();
                    int i9 = 0;
                    int i10 = 1;
                    while (i9 < size5) {
                        Object obj6 = arrayList.get(i9);
                        i9++;
                        rm7VarZ05.C(i10, (String) obj6);
                        i10++;
                    }
                    int iD37 = d6.D(rm7VarZ05, "songId");
                    int iD38 = d6.D(rm7VarZ05, "source");
                    int iD39 = d6.D(rm7VarZ05, "synced");
                    int iD40 = d6.D(rm7VarZ05, "plain");
                    int iD41 = d6.D(rm7VarZ05, "offsetMs");
                    int iD42 = d6.D(rm7VarZ05, "pinned");
                    int iD43 = d6.D(rm7VarZ05, "fetchedAt");
                    int iD44 = d6.D(rm7VarZ05, "translation");
                    int iD45 = d6.D(rm7VarZ05, "translationLang");
                    int iD46 = d6.D(rm7VarZ05, "translationMode");
                    int iD47 = d6.D(rm7VarZ05, "romanize");
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ05.u0()) {
                        arrayList6.add(new c15(rm7VarZ05.X(iD37), rm7VarZ05.X(iD38), rm7VarZ05.isNull(iD39) ? null : rm7VarZ05.X(iD39), rm7VarZ05.isNull(iD40) ? null : rm7VarZ05.X(iD40), (int) rm7VarZ05.getLong(iD41), ((int) rm7VarZ05.getLong(iD42)) != 0, rm7VarZ05.getLong(iD43), rm7VarZ05.isNull(iD44) ? null : rm7VarZ05.X(iD44), rm7VarZ05.isNull(iD45) ? null : rm7VarZ05.X(iD45), rm7VarZ05.isNull(iD46) ? null : rm7VarZ05.X(iD46), ((int) rm7VarZ05.getLong(iD47)) != 0));
                    }
                    rm7VarZ05.close();
                    return arrayList6;
                } catch (Throwable th5) {
                    rm7VarZ05.close();
                    throw th5;
                }
            default:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7 rm7VarZ06 = pm7Var6.z0(str);
                try {
                    int size6 = arrayList.size();
                    int i11 = 0;
                    int i12 = 1;
                    while (i11 < size6) {
                        Object obj7 = arrayList.get(i11);
                        i11++;
                        rm7VarZ06.C(i12, (String) obj7);
                        i12++;
                    }
                    int iD48 = d6.D(rm7VarZ06, "id");
                    int iD49 = d6.D(rm7VarZ06, "title");
                    int iD50 = d6.D(rm7VarZ06, "author");
                    int iD51 = d6.D(rm7VarZ06, "thumbnailUrl");
                    int iD52 = d6.D(rm7VarZ06, "channelId");
                    int iD53 = d6.D(rm7VarZ06, "savedAt");
                    int iD54 = d6.D(rm7VarZ06, "updatedAt");
                    int iD55 = d6.D(rm7VarZ06, "episodeCount");
                    ArrayList arrayList7 = new ArrayList();
                    while (rm7VarZ06.u0()) {
                        arrayList7.add(new wm6(rm7VarZ06.X(iD48), rm7VarZ06.X(iD49), rm7VarZ06.isNull(iD50) ? null : rm7VarZ06.X(iD50), rm7VarZ06.isNull(iD51) ? null : rm7VarZ06.X(iD51), rm7VarZ06.isNull(iD52) ? null : rm7VarZ06.X(iD52), rm7VarZ06.isNull(iD53) ? null : Long.valueOf(rm7VarZ06.getLong(iD53)), rm7VarZ06.getLong(iD54), rm7VarZ06.isNull(iD55) ? null : Integer.valueOf((int) rm7VarZ06.getLong(iD55))));
                    }
                    rm7VarZ06.close();
                    return arrayList7;
                } catch (Throwable th6) {
                    rm7VarZ06.close();
                    throw th6;
                }
        }
    }
}
