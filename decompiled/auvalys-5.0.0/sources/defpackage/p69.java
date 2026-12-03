package defpackage;

import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class p69 extends oi3 {
    public final String b;
    public final fm3 c;

    public p69(String str, String str2, jd7 jd7Var) {
        super(str);
        w02.A(!jd7Var.isEmpty());
        this.b = str2;
        fm3 fm3VarK = fm3.k(jd7Var);
        this.c = fm3VarK;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000f  */
    @Override // defpackage.ji5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(vc5 vc5Var) throws NumberFormatException {
        char c;
        String str = this.a;
        switch (str.hashCode()) {
            case 82815:
                if (!str.equals("TAL")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 21;
                    break;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 22;
                    break;
                }
                break;
        }
        fm3 fm3Var = this.c;
        try {
            switch (c) {
                case 0:
                case DictionaryEntry.BASE_FORM /* 10 */:
                    vc5Var.c = (CharSequence) fm3Var.get(0);
                    break;
                case 1:
                case DictionaryEntry.READING /* 11 */:
                    vc5Var.A = (CharSequence) fm3Var.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) fm3Var.get(0);
                    int i = Integer.parseInt(str2.substring(2, 4));
                    int i2 = Integer.parseInt(str2.substring(0, 2));
                    vc5Var.u = Integer.valueOf(i);
                    vc5Var.v = Integer.valueOf(i2);
                    break;
                case 3:
                case 18:
                    vc5Var.b = (CharSequence) fm3Var.get(0);
                    break;
                case 4:
                case 19:
                    vc5Var.d = (CharSequence) fm3Var.get(0);
                    break;
                case 5:
                case 20:
                    vc5Var.B = (CharSequence) fm3Var.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) fm3Var.get(0);
                    String str4 = ao9.a;
                    String[] strArrSplit = str3.split("/", -1);
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    Integer numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    vc5Var.o = Integer.valueOf(i3);
                    vc5Var.p = numValueOf;
                    break;
                case 7:
                case 17:
                    vc5Var.a = (CharSequence) fm3Var.get(0);
                    break;
                case '\b':
                case 16:
                    vc5Var.z = (CharSequence) fm3Var.get(0);
                    break;
                case '\t':
                case 22:
                    vc5Var.t = Integer.valueOf(Integer.parseInt((String) fm3Var.get(0)));
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    Integer numE0 = i52.e0((String) fm3Var.get(0));
                    if (numE0 != null) {
                        String strA = qi3.a(numE0.intValue());
                        if (strA != null) {
                            vc5Var.E = strA;
                            break;
                        }
                    } else {
                        vc5Var.E = (CharSequence) fm3Var.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList arrayListD = d((String) fm3Var.get(0));
                    int size = arrayListD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                vc5Var.v = (Integer) arrayListD.get(2);
                            }
                        }
                        vc5Var.u = (Integer) arrayListD.get(1);
                    }
                    vc5Var.t = (Integer) arrayListD.get(0);
                    break;
                case 15:
                    ArrayList arrayListD2 = d((String) fm3Var.get(0));
                    int size2 = arrayListD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                vc5Var.y = (Integer) arrayListD2.get(2);
                            }
                        }
                        vc5Var.x = (Integer) arrayListD2.get(1);
                    }
                    vc5Var.w = (Integer) arrayListD2.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p69.class != obj.getClass()) {
            return false;
        }
        p69 p69Var = (p69) obj;
        return this.a.equals(p69Var.a) && Objects.equals(this.b, p69Var.b) && this.c.equals(p69Var.c);
    }

    public final int hashCode() {
        int iC = u06.c(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.oi3
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
