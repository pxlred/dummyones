package defpackage;

import android.database.Cursor;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ ArrayList Y;

    public /* synthetic */ sh(ArrayList arrayList, byte b) {
        this.X = b;
        this.Y = arrayList;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        int i = 0;
        dj9 dj9Var = dj9.a;
        ArrayList arrayList = this.Y;
        switch (b) {
            case 0:
                td6 td6Var = (td6) obj;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    td6.C(td6Var, (ud6) arrayList.get(i2), 0, 0);
                }
                return dj9Var;
            case 1:
                td6 td6Var2 = (td6) obj;
                int size2 = arrayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    td6Var2.x((ud6) arrayList.get(i3), 0, 0, 0.0f);
                }
                return dj9Var;
            case 2:
                td6 td6Var3 = (td6) obj;
                int size3 = arrayList.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    td6.C(td6Var3, (ud6) arrayList.get(i4), 0, 0);
                }
                return dj9Var;
            case 3:
                arrayList.add("results/" + ((String) obj));
                return dj9Var;
            case 4:
                arrayList.add((String) obj);
                return dj9Var;
            case 5:
                String str = (String) obj;
                str.getClass();
                arrayList.add(str);
                return dj9Var;
            case 6:
                return ((cu) arrayList.get(((Integer) obj).intValue())).getKey();
            case 7:
                return ((ec) arrayList.get(((Integer) obj).intValue())).getKey();
            case 8:
                td6 td6Var4 = (td6) obj;
                int size4 = arrayList.size();
                int i5 = 0;
                while (i5 < size4) {
                    f85 f85Var = (f85) arrayList.get(i5);
                    List list = f85Var.b;
                    boolean z = f85Var.g;
                    if (f85Var.k == Integer.MIN_VALUE) {
                        jq3.a("position() should be called first");
                    }
                    int size5 = list.size();
                    int i6 = i;
                    while (i6 < size5) {
                        ud6 ud6Var = (ud6) list.get(i6);
                        int[] iArr = f85Var.i;
                        int i7 = i6 * 2;
                        dj9 dj9Var2 = dj9Var;
                        long jD = ms3.d((iArr[i7 + 1] & 4294967295L) | (iArr[i7] << 32), f85Var.c);
                        if (z) {
                            td6.K(td6Var4, ud6Var, jD, null, 6);
                        } else {
                            td6.E(td6Var4, ud6Var, jD);
                        }
                        i6++;
                        dj9Var = dj9Var2;
                    }
                    i5++;
                    i = 0;
                }
                return dj9Var;
            case 9:
                Cursor cursor = (Cursor) obj;
                String strP0 = sd0.p0(cursor, "id");
                if (strP0 == null) {
                    strP0 = "";
                }
                String strP02 = sd0.p0(cursor, "title");
                if (strP02 == null) {
                    strP02 = "";
                }
                String strP03 = sd0.p0(cursor, "author");
                String strP04 = sd0.p0(cursor, "thumbnailUrl");
                String strP05 = sd0.p0(cursor, "remoteId");
                boolean zM = sd0.M(cursor, "editable");
                boolean zM2 = sd0.M(cursor, "pinned");
                Long lS = sd0.S(cursor, "createdAt");
                long jLongValue = lS != null ? lS.longValue() : 0L;
                Long lS2 = sd0.S(cursor, "updatedAt");
                long jLongValue2 = lS2 != null ? lS2.longValue() : 0L;
                String strP06 = sd0.p0(cursor, "importedFrom");
                Long lS3 = sd0.S(cursor, "remoteSongCount");
                arrayList.add(new fk6(strP0, strP02, strP03, strP04, strP05, zM, zM2, jLongValue, jLongValue2, strP06, lS3 != null ? Integer.valueOf((int) lS3.longValue()) : null));
                return dj9Var;
            case DictionaryEntry.BASE_FORM /* 10 */:
                td6 td6Var5 = (td6) obj;
                int size6 = arrayList.size();
                while (i < size6) {
                    td6.D(td6Var5, (ud6) arrayList.get(i), 0, 0, null, 12);
                    i++;
                }
                return dj9Var;
            case DictionaryEntry.READING /* 11 */:
                td6 td6Var6 = (td6) obj;
                int size7 = arrayList.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    td6Var6.x((ud6) arrayList.get(i8), 0, 0, 0.0f);
                }
                return dj9Var;
            default:
                return (al5) arrayList.get(((Integer) obj).intValue());
        }
    }
}
