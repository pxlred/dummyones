package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class z5 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ List Z;

    public /* synthetic */ z5(String str, List list, byte b) {
        this.X = b;
        this.Y = str;
        this.Z = list;
    }

    private final Object e(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        List list = this.Z;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(this.Y);
        try {
            Iterator it = list.iterator();
            int i3 = 1;
            while (it.hasNext()) {
                rm7VarZ0.C(i3, (String) it.next());
                i3++;
            }
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "albumId");
            int iD6 = d6.D(rm7VarZ0, "albumTitle");
            int iD7 = d6.D(rm7VarZ0, "durationSec");
            int iD8 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD9 = d6.D(rm7VarZ0, "explicit");
            int iD10 = d6.D(rm7VarZ0, "isVideo");
            int iD11 = d6.D(rm7VarZ0, "likedAt");
            int iD12 = d6.D(rm7VarZ0, "addedAt");
            int iD13 = d6.D(rm7VarZ0, "playCount");
            int iD14 = d6.D(rm7VarZ0, "totalPlayMs");
            int iD15 = d6.D(rm7VarZ0, "lastPlayedAt");
            int iD16 = d6.D(rm7VarZ0, "localUri");
            int iD17 = d6.D(rm7VarZ0, "blocked");
            int iD18 = d6.D(rm7VarZ0, "uploaded");
            int iD19 = d6.D(rm7VarZ0, "episode");
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                String strX5 = rm7VarZ0.isNull(iD5) ? null : rm7VarZ0.X(iD5);
                String strX6 = rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6);
                if (rm7VarZ0.isNull(iD7)) {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = null;
                } else {
                    i = iD2;
                    i2 = iD3;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD7));
                }
                String strX7 = rm7VarZ0.isNull(iD8) ? null : rm7VarZ0.X(iD8);
                boolean z = ((int) rm7VarZ0.getLong(iD9)) != 0;
                int i4 = iD4;
                boolean z2 = ((int) rm7VarZ0.getLong(iD10)) != 0;
                Long lValueOf = rm7VarZ0.isNull(iD11) ? null : Long.valueOf(rm7VarZ0.getLong(iD11));
                Long lValueOf2 = rm7VarZ0.isNull(iD12) ? null : Long.valueOf(rm7VarZ0.getLong(iD12));
                int i5 = (int) rm7VarZ0.getLong(iD13);
                long j = rm7VarZ0.getLong(iD14);
                int i6 = iD15;
                Long lValueOf3 = rm7VarZ0.isNull(i6) ? null : Long.valueOf(rm7VarZ0.getLong(i6));
                int i7 = iD;
                int i8 = iD16;
                String strX8 = rm7VarZ0.isNull(i8) ? null : rm7VarZ0.X(i8);
                iD16 = i8;
                int i9 = iD17;
                int i10 = iD18;
                int i11 = iD19;
                int i12 = iD5;
                arrayList.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i5, j, lValueOf3, strX8, ((int) rm7VarZ0.getLong(i9)) != 0, ((int) rm7VarZ0.getLong(i10)) != 0, ((int) rm7VarZ0.getLong(i11)) != 0));
                iD4 = i4;
                iD5 = i12;
                iD17 = i9;
                iD19 = i11;
                iD3 = i2;
                iD = i7;
                iD15 = i6;
                iD18 = i10;
                iD2 = i;
            }
            rm7VarZ0.close();
            return arrayList;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    private final Object g(Object obj) throws Exception {
        List list = this.Z;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(this.Y);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                rm7VarZ0.C(i, (String) it.next());
                i++;
            }
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                arrayList.add(rm7VarZ0.X(0));
            }
            rm7VarZ0.close();
            return arrayList;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    private final Object h(Object obj) throws Exception {
        List list = this.Z;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(this.Y);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                rm7VarZ0.C(i, (String) it.next());
                i++;
            }
            rm7VarZ0.u0();
            rm7VarZ0.close();
            return dj9.a;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    private final Object i(Object obj) throws Exception {
        List list = this.Z;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(this.Y);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                rm7VarZ0.C(i, (String) it.next());
                i++;
            }
            rm7VarZ0.u0();
            rm7VarZ0.close();
            return dj9.a;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    private final Object o(Object obj) throws Exception {
        List list = this.Z;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(this.Y);
        try {
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                rm7VarZ0.C(i, (String) it.next());
                i++;
            }
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "name");
            int iD3 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD4 = d6.D(rm7VarZ0, "isChannel");
            int iD5 = d6.D(rm7VarZ0, "followedAt");
            int iD6 = d6.D(rm7VarZ0, "updatedAt");
            int iD7 = d6.D(rm7VarZ0, "podcastChannel");
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                arrayList.add(new bu(rm7VarZ0.X(iD), rm7VarZ0.X(iD2), rm7VarZ0.isNull(iD3) ? null : rm7VarZ0.X(iD3), ((int) rm7VarZ0.getLong(iD4)) != 0, rm7VarZ0.isNull(iD5) ? null : Long.valueOf(rm7VarZ0.getLong(iD5)), rm7VarZ0.getLong(iD6), ((int) rm7VarZ0.getLong(iD7)) != 0));
            }
            rm7VarZ0.close();
            return arrayList;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    private final Object p(Object obj) throws Exception {
        int i;
        Integer numValueOf;
        List list = this.Z;
        pm7 pm7Var = (pm7) obj;
        pm7Var.getClass();
        rm7 rm7VarZ0 = pm7Var.z0(this.Y);
        try {
            Iterator it = list.iterator();
            int i2 = 1;
            while (it.hasNext()) {
                rm7VarZ0.C(i2, (String) it.next());
                i2++;
            }
            int iD = d6.D(rm7VarZ0, "id");
            int iD2 = d6.D(rm7VarZ0, "title");
            int iD3 = d6.D(rm7VarZ0, "artistNames");
            int iD4 = d6.D(rm7VarZ0, "artistIds");
            int iD5 = d6.D(rm7VarZ0, "year");
            int iD6 = d6.D(rm7VarZ0, "thumbnailUrl");
            int iD7 = d6.D(rm7VarZ0, "playlistId");
            int iD8 = d6.D(rm7VarZ0, "songCount");
            int iD9 = d6.D(rm7VarZ0, "savedAt");
            int iD10 = d6.D(rm7VarZ0, "updatedAt");
            int iD11 = d6.D(rm7VarZ0, "uploaded");
            ArrayList arrayList = new ArrayList();
            while (rm7VarZ0.u0()) {
                String strX = rm7VarZ0.X(iD);
                String strX2 = rm7VarZ0.X(iD2);
                String strX3 = rm7VarZ0.X(iD3);
                String strX4 = rm7VarZ0.X(iD4);
                if (rm7VarZ0.isNull(iD5)) {
                    i = iD;
                    numValueOf = null;
                } else {
                    i = iD;
                    numValueOf = Integer.valueOf((int) rm7VarZ0.getLong(iD5));
                }
                arrayList.add(new dc(strX, strX2, strX3, strX4, numValueOf, rm7VarZ0.isNull(iD6) ? null : rm7VarZ0.X(iD6), rm7VarZ0.isNull(iD7) ? null : rm7VarZ0.X(iD7), rm7VarZ0.isNull(iD8) ? null : Integer.valueOf((int) rm7VarZ0.getLong(iD8)), rm7VarZ0.isNull(iD9) ? null : Long.valueOf(rm7VarZ0.getLong(iD9)), rm7VarZ0.getLong(iD10), ((int) rm7VarZ0.getLong(iD11)) != 0));
                iD = i;
            }
            rm7VarZ0.close();
            return arrayList;
        } catch (Throwable th) {
            rm7VarZ0.close();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.h13
    public final Object b(Object obj) throws Exception {
        int i;
        int i2;
        Integer numValueOf;
        int i3;
        int i4;
        Integer numValueOf2;
        int i5;
        int i6;
        Integer numValueOf3;
        byte b = this.X;
        String str = "totalPlayMs";
        dj9 dj9Var = dj9.a;
        List list = this.Z;
        String str2 = this.Y;
        switch (b) {
            case 0:
                pm7 pm7Var = (pm7) obj;
                pm7Var.getClass();
                rm7 rm7VarZ0 = pm7Var.z0(str2);
                try {
                    Iterator it = list.iterator();
                    int i7 = 1;
                    while (it.hasNext()) {
                        rm7VarZ0.C(i7, (String) it.next());
                        i7++;
                    }
                    rm7VarZ0.u0();
                    rm7VarZ0.close();
                    return dj9Var;
                } catch (Throwable th) {
                    rm7VarZ0.close();
                    throw th;
                }
            case 1:
                pm7 pm7Var2 = (pm7) obj;
                pm7Var2.getClass();
                rm7 rm7VarZ02 = pm7Var2.z0(str2);
                try {
                    Iterator it2 = list.iterator();
                    int i8 = 1;
                    while (it2.hasNext()) {
                        rm7VarZ02.C(i8, (String) it2.next());
                        i8++;
                    }
                    rm7VarZ02.u0();
                    rm7VarZ02.close();
                    return dj9Var;
                } catch (Throwable th2) {
                    rm7VarZ02.close();
                    throw th2;
                }
            case 2:
                pm7 pm7Var3 = (pm7) obj;
                pm7Var3.getClass();
                rm7 rm7VarZ03 = pm7Var3.z0(str2);
                try {
                    Iterator it3 = list.iterator();
                    int i9 = 1;
                    while (it3.hasNext()) {
                        rm7VarZ03.C(i9, (String) it3.next());
                        i9++;
                    }
                    rm7VarZ03.u0();
                    rm7VarZ03.close();
                    return dj9Var;
                } catch (Throwable th3) {
                    rm7VarZ03.close();
                    throw th3;
                }
            case 3:
                pm7 pm7Var4 = (pm7) obj;
                pm7Var4.getClass();
                rm7 rm7VarZ04 = pm7Var4.z0(str2);
                try {
                    Iterator it4 = list.iterator();
                    int i10 = 1;
                    while (it4.hasNext()) {
                        rm7VarZ04.C(i10, (String) it4.next());
                        i10++;
                    }
                    rm7VarZ04.u0();
                    rm7VarZ04.close();
                    return dj9Var;
                } catch (Throwable th4) {
                    rm7VarZ04.close();
                    throw th4;
                }
            case 4:
                pm7 pm7Var5 = (pm7) obj;
                pm7Var5.getClass();
                rm7 rm7VarZ05 = pm7Var5.z0(str2);
                try {
                    Iterator it5 = list.iterator();
                    int i11 = 1;
                    while (it5.hasNext()) {
                        rm7VarZ05.C(i11, (String) it5.next());
                        i11++;
                    }
                    int iD = d6.D(rm7VarZ05, "songId");
                    int iD2 = d6.D(rm7VarZ05, "source");
                    int iD3 = d6.D(rm7VarZ05, "pickedAt");
                    ArrayList arrayList = new ArrayList();
                    while (rm7VarZ05.u0()) {
                        arrayList.add(new l25(rm7VarZ05.getLong(iD3), rm7VarZ05.X(iD), rm7VarZ05.X(iD2)));
                    }
                    rm7VarZ05.close();
                    return arrayList;
                } catch (Throwable th5) {
                    rm7VarZ05.close();
                    throw th5;
                }
            case 5:
                pm7 pm7Var6 = (pm7) obj;
                pm7Var6.getClass();
                rm7 rm7VarZ06 = pm7Var6.z0(str2);
                try {
                    Iterator it6 = list.iterator();
                    int i12 = 1;
                    while (it6.hasNext()) {
                        rm7VarZ06.C(i12, (String) it6.next());
                        i12++;
                    }
                    rm7VarZ06.u0();
                    rm7VarZ06.close();
                    return dj9Var;
                } catch (Throwable th6) {
                    rm7VarZ06.close();
                    throw th6;
                }
            case 6:
                pm7 pm7Var7 = (pm7) obj;
                pm7Var7.getClass();
                rm7 rm7VarZ07 = pm7Var7.z0(str2);
                try {
                    Iterator it7 = list.iterator();
                    int i13 = 1;
                    while (it7.hasNext()) {
                        rm7VarZ07.C(i13, (String) it7.next());
                        i13++;
                    }
                    rm7VarZ07.u0();
                    rm7VarZ07.close();
                    return dj9Var;
                } catch (Throwable th7) {
                    rm7VarZ07.close();
                    throw th7;
                }
            case 7:
                pm7 pm7Var8 = (pm7) obj;
                pm7Var8.getClass();
                rm7 rm7VarZ08 = pm7Var8.z0(str2);
                try {
                    Iterator it8 = list.iterator();
                    int i14 = 1;
                    while (it8.hasNext()) {
                        rm7VarZ08.C(i14, (String) it8.next());
                        i14++;
                        str = str;
                    }
                    String str3 = str;
                    int iD4 = d6.D(rm7VarZ08, "id");
                    int iD5 = d6.D(rm7VarZ08, "title");
                    int iD6 = d6.D(rm7VarZ08, "artistNames");
                    int iD7 = d6.D(rm7VarZ08, "artistIds");
                    int iD8 = d6.D(rm7VarZ08, "albumId");
                    int iD9 = d6.D(rm7VarZ08, "albumTitle");
                    int iD10 = d6.D(rm7VarZ08, "durationSec");
                    int iD11 = d6.D(rm7VarZ08, "thumbnailUrl");
                    int iD12 = d6.D(rm7VarZ08, "explicit");
                    int iD13 = d6.D(rm7VarZ08, "isVideo");
                    int iD14 = d6.D(rm7VarZ08, "likedAt");
                    int iD15 = d6.D(rm7VarZ08, "addedAt");
                    int iD16 = d6.D(rm7VarZ08, "playCount");
                    int iD17 = d6.D(rm7VarZ08, str3);
                    int iD18 = d6.D(rm7VarZ08, "lastPlayedAt");
                    int iD19 = d6.D(rm7VarZ08, "localUri");
                    int iD20 = d6.D(rm7VarZ08, "blocked");
                    int iD21 = d6.D(rm7VarZ08, "uploaded");
                    int iD22 = d6.D(rm7VarZ08, "episode");
                    ArrayList arrayList2 = new ArrayList();
                    while (rm7VarZ08.u0()) {
                        String strX = rm7VarZ08.X(iD4);
                        String strX2 = rm7VarZ08.X(iD5);
                        String strX3 = rm7VarZ08.X(iD6);
                        String strX4 = rm7VarZ08.X(iD7);
                        String strX5 = rm7VarZ08.isNull(iD8) ? null : rm7VarZ08.X(iD8);
                        String strX6 = rm7VarZ08.isNull(iD9) ? null : rm7VarZ08.X(iD9);
                        if (rm7VarZ08.isNull(iD10)) {
                            i = iD4;
                            i2 = iD5;
                            numValueOf = null;
                        } else {
                            i = iD4;
                            i2 = iD5;
                            numValueOf = Integer.valueOf((int) rm7VarZ08.getLong(iD10));
                        }
                        String strX7 = rm7VarZ08.isNull(iD11) ? null : rm7VarZ08.X(iD11);
                        boolean z = ((int) rm7VarZ08.getLong(iD12)) != 0;
                        boolean z2 = ((int) rm7VarZ08.getLong(iD13)) != 0;
                        Long lValueOf = rm7VarZ08.isNull(iD14) ? null : Long.valueOf(rm7VarZ08.getLong(iD14));
                        Long lValueOf2 = rm7VarZ08.isNull(iD15) ? null : Long.valueOf(rm7VarZ08.getLong(iD15));
                        int i15 = (int) rm7VarZ08.getLong(iD16);
                        long j = rm7VarZ08.getLong(iD17);
                        int i16 = iD18;
                        Long lValueOf3 = rm7VarZ08.isNull(i16) ? null : Long.valueOf(rm7VarZ08.getLong(i16));
                        int i17 = iD19;
                        String strX8 = rm7VarZ08.isNull(i17) ? null : rm7VarZ08.X(i17);
                        iD19 = i17;
                        int i18 = iD6;
                        int i19 = iD20;
                        int i20 = iD7;
                        int i21 = iD21;
                        int i22 = iD16;
                        int i23 = iD22;
                        arrayList2.add(new xb8(strX, strX2, strX3, strX4, strX5, strX6, numValueOf, strX7, z, z2, lValueOf, lValueOf2, i15, j, lValueOf3, strX8, ((int) rm7VarZ08.getLong(i19)) != 0, ((int) rm7VarZ08.getLong(i21)) != 0, ((int) rm7VarZ08.getLong(i23)) != 0));
                        iD6 = i18;
                        iD18 = i16;
                        iD20 = i19;
                        iD16 = i22;
                        iD21 = i21;
                        iD22 = i23;
                        iD7 = i20;
                        iD4 = i;
                        iD5 = i2;
                    }
                    rm7VarZ08.close();
                    return arrayList2;
                } catch (Throwable th8) {
                    rm7VarZ08.close();
                    throw th8;
                }
            case 8:
                pm7 pm7Var9 = (pm7) obj;
                pm7Var9.getClass();
                rm7 rm7VarZ09 = pm7Var9.z0(str2);
                try {
                    Iterator it9 = list.iterator();
                    int i24 = 1;
                    while (it9.hasNext()) {
                        rm7VarZ09.C(i24, (String) it9.next());
                        i24++;
                    }
                    rm7VarZ09.u0();
                    rm7VarZ09.close();
                    return dj9Var;
                } catch (Throwable th9) {
                    rm7VarZ09.close();
                    throw th9;
                }
            case 9:
                pm7 pm7Var10 = (pm7) obj;
                pm7Var10.getClass();
                rm7 rm7VarZ010 = pm7Var10.z0(str2);
                try {
                    Iterator it10 = list.iterator();
                    int i25 = 1;
                    while (it10.hasNext()) {
                        rm7VarZ010.C(i25, (String) it10.next());
                        i25++;
                        str = str;
                    }
                    String str4 = str;
                    int iD23 = d6.D(rm7VarZ010, "id");
                    int iD24 = d6.D(rm7VarZ010, "title");
                    int iD25 = d6.D(rm7VarZ010, "artistNames");
                    int iD26 = d6.D(rm7VarZ010, "artistIds");
                    int iD27 = d6.D(rm7VarZ010, "albumId");
                    int iD28 = d6.D(rm7VarZ010, "albumTitle");
                    int iD29 = d6.D(rm7VarZ010, "durationSec");
                    int iD30 = d6.D(rm7VarZ010, "thumbnailUrl");
                    int iD31 = d6.D(rm7VarZ010, "explicit");
                    int iD32 = d6.D(rm7VarZ010, "isVideo");
                    int iD33 = d6.D(rm7VarZ010, "likedAt");
                    int iD34 = d6.D(rm7VarZ010, "addedAt");
                    int iD35 = d6.D(rm7VarZ010, "playCount");
                    int iD36 = d6.D(rm7VarZ010, str4);
                    int iD37 = d6.D(rm7VarZ010, "lastPlayedAt");
                    int iD38 = d6.D(rm7VarZ010, "localUri");
                    int iD39 = d6.D(rm7VarZ010, "blocked");
                    int iD40 = d6.D(rm7VarZ010, "uploaded");
                    int iD41 = d6.D(rm7VarZ010, "episode");
                    ArrayList arrayList3 = new ArrayList();
                    while (rm7VarZ010.u0()) {
                        String strX9 = rm7VarZ010.X(iD23);
                        String strX10 = rm7VarZ010.X(iD24);
                        String strX11 = rm7VarZ010.X(iD25);
                        String strX12 = rm7VarZ010.X(iD26);
                        String strX13 = rm7VarZ010.isNull(iD27) ? null : rm7VarZ010.X(iD27);
                        String strX14 = rm7VarZ010.isNull(iD28) ? null : rm7VarZ010.X(iD28);
                        if (rm7VarZ010.isNull(iD29)) {
                            i3 = iD23;
                            i4 = iD24;
                            numValueOf2 = null;
                        } else {
                            i3 = iD23;
                            i4 = iD24;
                            numValueOf2 = Integer.valueOf((int) rm7VarZ010.getLong(iD29));
                        }
                        String strX15 = rm7VarZ010.isNull(iD30) ? null : rm7VarZ010.X(iD30);
                        boolean z3 = ((int) rm7VarZ010.getLong(iD31)) != 0;
                        boolean z4 = ((int) rm7VarZ010.getLong(iD32)) != 0;
                        Long lValueOf4 = rm7VarZ010.isNull(iD33) ? null : Long.valueOf(rm7VarZ010.getLong(iD33));
                        Long lValueOf5 = rm7VarZ010.isNull(iD34) ? null : Long.valueOf(rm7VarZ010.getLong(iD34));
                        int i26 = (int) rm7VarZ010.getLong(iD35);
                        long j2 = rm7VarZ010.getLong(iD36);
                        int i27 = iD37;
                        Long lValueOf6 = rm7VarZ010.isNull(i27) ? null : Long.valueOf(rm7VarZ010.getLong(i27));
                        int i28 = iD38;
                        String strX16 = rm7VarZ010.isNull(i28) ? null : rm7VarZ010.X(i28);
                        iD38 = i28;
                        int i29 = iD25;
                        int i30 = iD39;
                        int i31 = iD26;
                        int i32 = iD40;
                        int i33 = iD35;
                        int i34 = iD41;
                        arrayList3.add(new xb8(strX9, strX10, strX11, strX12, strX13, strX14, numValueOf2, strX15, z3, z4, lValueOf4, lValueOf5, i26, j2, lValueOf6, strX16, ((int) rm7VarZ010.getLong(i30)) != 0, ((int) rm7VarZ010.getLong(i32)) != 0, ((int) rm7VarZ010.getLong(i34)) != 0));
                        iD25 = i29;
                        iD37 = i27;
                        iD39 = i30;
                        iD35 = i33;
                        iD40 = i32;
                        iD41 = i34;
                        iD26 = i31;
                        iD23 = i3;
                        iD24 = i4;
                    }
                    rm7VarZ010.close();
                    return arrayList3;
                } catch (Throwable th10) {
                    rm7VarZ010.close();
                    throw th10;
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                pm7 pm7Var11 = (pm7) obj;
                pm7Var11.getClass();
                rm7 rm7VarZ011 = pm7Var11.z0(str2);
                try {
                    Iterator it11 = list.iterator();
                    int i35 = 1;
                    while (it11.hasNext()) {
                        rm7VarZ011.C(i35, (String) it11.next());
                        i35++;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    while (rm7VarZ011.u0()) {
                        arrayList4.add(new fj5(rm7VarZ011.X(0), rm7VarZ011.X(1)));
                    }
                    rm7VarZ011.close();
                    return arrayList4;
                } catch (Throwable th11) {
                    rm7VarZ011.close();
                    throw th11;
                }
            case DictionaryEntry.READING /* 11 */:
                pm7 pm7Var12 = (pm7) obj;
                pm7Var12.getClass();
                rm7 rm7VarZ012 = pm7Var12.z0(str2);
                try {
                    Iterator it12 = list.iterator();
                    int i36 = 1;
                    while (it12.hasNext()) {
                        rm7VarZ012.g(i36, ((Number) it12.next()).longValue());
                        i36++;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    while (rm7VarZ012.u0()) {
                        arrayList5.add(new hj5(rm7VarZ012.X(0), rm7VarZ012.getLong(1)));
                    }
                    rm7VarZ012.close();
                    return arrayList5;
                } catch (Throwable th12) {
                    rm7VarZ012.close();
                    throw th12;
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                pm7 pm7Var13 = (pm7) obj;
                pm7Var13.getClass();
                rm7 rm7VarZ013 = pm7Var13.z0(str2);
                try {
                    Iterator it13 = list.iterator();
                    int i37 = 1;
                    while (it13.hasNext()) {
                        rm7VarZ013.C(i37, (String) it13.next());
                        i37++;
                    }
                    ArrayList arrayList6 = new ArrayList();
                    while (rm7VarZ013.u0()) {
                        arrayList6.add(new jj5(rm7VarZ013.X(0), rm7VarZ013.getLong(1)));
                    }
                    rm7VarZ013.close();
                    return arrayList6;
                } catch (Throwable th13) {
                    rm7VarZ013.close();
                    throw th13;
                }
            case 13:
                pm7 pm7Var14 = (pm7) obj;
                pm7Var14.getClass();
                rm7 rm7VarZ014 = pm7Var14.z0(str2);
                try {
                    Iterator it14 = list.iterator();
                    int i38 = 1;
                    while (it14.hasNext()) {
                        rm7VarZ014.C(i38, (String) it14.next());
                        i38++;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    while (rm7VarZ014.u0()) {
                        arrayList7.add(rm7VarZ014.X(0));
                    }
                    rm7VarZ014.close();
                    return arrayList7;
                } catch (Throwable th14) {
                    rm7VarZ014.close();
                    throw th14;
                }
            case 14:
                pm7 pm7Var15 = (pm7) obj;
                pm7Var15.getClass();
                rm7 rm7VarZ015 = pm7Var15.z0(str2);
                try {
                    Iterator it15 = list.iterator();
                    int i39 = 1;
                    while (it15.hasNext()) {
                        rm7VarZ015.C(i39, (String) it15.next());
                        i39++;
                        str = str;
                    }
                    String str5 = str;
                    int iD42 = d6.D(rm7VarZ015, "id");
                    int iD43 = d6.D(rm7VarZ015, "title");
                    int iD44 = d6.D(rm7VarZ015, "artistNames");
                    int iD45 = d6.D(rm7VarZ015, "artistIds");
                    int iD46 = d6.D(rm7VarZ015, "albumId");
                    int iD47 = d6.D(rm7VarZ015, "albumTitle");
                    int iD48 = d6.D(rm7VarZ015, "durationSec");
                    int iD49 = d6.D(rm7VarZ015, "thumbnailUrl");
                    int iD50 = d6.D(rm7VarZ015, "explicit");
                    int iD51 = d6.D(rm7VarZ015, "isVideo");
                    int iD52 = d6.D(rm7VarZ015, "likedAt");
                    int iD53 = d6.D(rm7VarZ015, "addedAt");
                    int iD54 = d6.D(rm7VarZ015, "playCount");
                    int iD55 = d6.D(rm7VarZ015, str5);
                    int iD56 = d6.D(rm7VarZ015, "lastPlayedAt");
                    int iD57 = d6.D(rm7VarZ015, "localUri");
                    int iD58 = d6.D(rm7VarZ015, "blocked");
                    int iD59 = d6.D(rm7VarZ015, "uploaded");
                    int iD60 = d6.D(rm7VarZ015, "episode");
                    ArrayList arrayList8 = new ArrayList();
                    while (rm7VarZ015.u0()) {
                        String strX17 = rm7VarZ015.X(iD42);
                        String strX18 = rm7VarZ015.X(iD43);
                        String strX19 = rm7VarZ015.X(iD44);
                        String strX20 = rm7VarZ015.X(iD45);
                        String strX21 = rm7VarZ015.isNull(iD46) ? null : rm7VarZ015.X(iD46);
                        String strX22 = rm7VarZ015.isNull(iD47) ? null : rm7VarZ015.X(iD47);
                        if (rm7VarZ015.isNull(iD48)) {
                            i5 = iD42;
                            i6 = iD43;
                            numValueOf3 = null;
                        } else {
                            i5 = iD42;
                            i6 = iD43;
                            numValueOf3 = Integer.valueOf((int) rm7VarZ015.getLong(iD48));
                        }
                        String strX23 = rm7VarZ015.isNull(iD49) ? null : rm7VarZ015.X(iD49);
                        boolean z5 = ((int) rm7VarZ015.getLong(iD50)) != 0;
                        boolean z6 = ((int) rm7VarZ015.getLong(iD51)) != 0;
                        Long lValueOf7 = rm7VarZ015.isNull(iD52) ? null : Long.valueOf(rm7VarZ015.getLong(iD52));
                        Long lValueOf8 = rm7VarZ015.isNull(iD53) ? null : Long.valueOf(rm7VarZ015.getLong(iD53));
                        int i40 = (int) rm7VarZ015.getLong(iD54);
                        long j3 = rm7VarZ015.getLong(iD55);
                        int i41 = iD56;
                        Long lValueOf9 = rm7VarZ015.isNull(i41) ? null : Long.valueOf(rm7VarZ015.getLong(i41));
                        int i42 = iD57;
                        String strX24 = rm7VarZ015.isNull(i42) ? null : rm7VarZ015.X(i42);
                        iD57 = i42;
                        int i43 = iD44;
                        int i44 = iD58;
                        int i45 = iD45;
                        int i46 = iD59;
                        int i47 = iD54;
                        int i48 = iD60;
                        arrayList8.add(new xb8(strX17, strX18, strX19, strX20, strX21, strX22, numValueOf3, strX23, z5, z6, lValueOf7, lValueOf8, i40, j3, lValueOf9, strX24, ((int) rm7VarZ015.getLong(i44)) != 0, ((int) rm7VarZ015.getLong(i46)) != 0, ((int) rm7VarZ015.getLong(i48)) != 0));
                        iD44 = i43;
                        iD56 = i41;
                        iD58 = i44;
                        iD54 = i47;
                        iD59 = i46;
                        iD60 = i48;
                        iD45 = i45;
                        iD42 = i5;
                        iD43 = i6;
                    }
                    rm7VarZ015.close();
                    return arrayList8;
                } catch (Throwable th15) {
                    rm7VarZ015.close();
                    throw th15;
                }
            case 15:
                return e(obj);
            case 16:
                return g(obj);
            case 17:
                return h(obj);
            case 18:
                return i(obj);
            case 19:
                return o(obj);
            case 20:
                return p(obj);
            default:
                y34 y34Var = (y34) obj;
                y34Var.getClass();
                s22.b0(y34Var, "playlistId", rp8.m0(str2, "VL"));
                ArrayList arrayList9 = new ArrayList();
                Iterator it16 = list.iterator();
                while (it16.hasNext()) {
                    mq9 mq9Var = new mq9((ek6) it16.next(), (byte) 4);
                    y34 y34Var2 = new y34();
                    mq9Var.b(y34Var2);
                    arrayList9.add(y34Var2.a());
                }
                y34Var.b(new w24(arrayList9), "actions");
                return dj9Var;
        }
    }
}
