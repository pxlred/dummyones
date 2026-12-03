package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class e65 {
    public final z44 a;

    public e65(f1a f1aVar, f1a f1aVar2, pu6 pu6Var) {
        this.a = new z44(f1aVar, f1aVar2, pu6Var, (byte) 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(z44 z44Var, Object obj, Object obj2) {
        int iJ;
        int size;
        int i;
        f1a f1aVar;
        int size2;
        int i2;
        f1a f1aVar2 = (f1a) z44Var.Y;
        int i3 = io2.c;
        int iJ2 = 1;
        int iH = f71.h(1);
        c1a c1aVar = f1a.h0;
        if (f1aVar2 == c1aVar) {
            iH *= 2;
        }
        switch (f1aVar2.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iJ = 8;
                int i4 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH2 = f71.h(2);
                if (f1aVar == c1aVar) {
                    iH2 *= 2;
                }
                switch (f1aVar.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH2 + i4;
                    case 1:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH2 + i4;
                    case 2:
                        iJ2 = f71.j(((Long) obj2).longValue());
                        return iJ2 + iH2 + i4;
                    case 3:
                        iJ2 = f71.j(((Long) obj2).longValue());
                        return iJ2 + iH2 + i4;
                    case 4:
                        iJ2 = f71.j(((Integer) obj2).intValue());
                        return iJ2 + iH2 + i4;
                    case 5:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH2 + i4;
                    case 6:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH2 + i4;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH2 + i4;
                    case 8:
                        if (!(obj2 instanceof bi0)) {
                            iJ2 = f71.g((String) obj2);
                            return iJ2 + iH2 + i4;
                        }
                        size2 = ((bi0) obj2).size();
                        i2 = f71.i(size2);
                        iJ2 = i2 + size2;
                        return iJ2 + iH2 + i4;
                    case 9:
                        iJ2 = ((l33) ((q2) obj2)).a(null);
                        return iJ2 + iH2 + i4;
                    case DictionaryEntry.BASE_FORM /* 10 */:
                        size2 = ((l33) ((q2) obj2)).a(null);
                        i2 = f71.i(size2);
                        iJ2 = i2 + size2;
                        return iJ2 + iH2 + i4;
                    case DictionaryEntry.READING /* 11 */:
                        if (obj2 instanceof bi0) {
                            size2 = ((bi0) obj2).size();
                            i2 = f71.i(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            i2 = f71.i(size2);
                        }
                        iJ2 = i2 + size2;
                        return iJ2 + iH2 + i4;
                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                        iJ2 = f71.i(((Integer) obj2).intValue());
                        return iJ2 + iH2 + i4;
                    case 13:
                        iJ2 = f71.j(((Integer) obj2).intValue());
                        return iJ2 + iH2 + i4;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH2 + i4;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH2 + i4;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iJ2 = f71.i((iIntValue >> 31) ^ (iIntValue << 1));
                        return iJ2 + iH2 + i4;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iJ2 = f71.j((jLongValue >> 63) ^ (jLongValue << 1));
                        return iJ2 + iH2 + i4;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                iJ = 4;
                int i42 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH22 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 2:
                iJ = f71.j(((Long) obj).longValue());
                int i422 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 3:
                iJ = f71.j(((Long) obj).longValue());
                int i4222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH2222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 4:
                iJ = f71.j(((Integer) obj).intValue());
                int i42222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH22222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 5:
                ((Long) obj).getClass();
                iJ = 8;
                int i422222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 6:
                ((Integer) obj).getClass();
                iJ = 4;
                int i4222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH2222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 7:
                ((Boolean) obj).getClass();
                iJ = 1;
                int i42222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH22222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 8:
                if (obj instanceof bi0) {
                    size = ((bi0) obj).size();
                    i = f71.i(size);
                    iJ = size + i;
                    int i422222222 = iJ + iH;
                    f1aVar = (f1a) z44Var.Z;
                    int iH222222222 = f71.h(2);
                    if (f1aVar == c1aVar) {
                    }
                    switch (f1aVar.ordinal()) {
                    }
                } else {
                    iJ = f71.g((String) obj);
                    int i4222222222 = iJ + iH;
                    f1aVar = (f1a) z44Var.Z;
                    int iH2222222222 = f71.h(2);
                    if (f1aVar == c1aVar) {
                    }
                    switch (f1aVar.ordinal()) {
                    }
                }
            case 9:
                iJ = ((l33) ((q2) obj)).a(null);
                int i42222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH22222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case DictionaryEntry.BASE_FORM /* 10 */:
                size = ((l33) ((q2) obj)).a(null);
                i = f71.i(size);
                iJ = size + i;
                int i422222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case DictionaryEntry.READING /* 11 */:
                if (obj instanceof bi0) {
                    size = ((bi0) obj).size();
                    i = f71.i(size);
                } else {
                    size = ((byte[]) obj).length;
                    i = f71.i(size);
                }
                iJ = size + i;
                int i4222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH2222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                iJ = f71.i(((Integer) obj).intValue());
                int i42222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH22222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 13:
                iJ = f71.j(((Integer) obj).intValue());
                int i422222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH222222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 14:
                ((Integer) obj).getClass();
                iJ = 4;
                int i4222222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH2222222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 15:
                ((Long) obj).getClass();
                iJ = 8;
                int i42222222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH22222222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 16:
                int iIntValue2 = ((Integer) obj).intValue();
                iJ = f71.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                int i422222222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH222222222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            case 17:
                long jLongValue2 = ((Long) obj).longValue();
                iJ = f71.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                int i4222222222222222222 = iJ + iH;
                f1aVar = (f1a) z44Var.Z;
                int iH2222222222222222222 = f71.h(2);
                if (f1aVar == c1aVar) {
                }
                switch (f1aVar.ordinal()) {
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
