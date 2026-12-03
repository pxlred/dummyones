package defpackage;

import android.net.Uri;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bw1 implements gn2 {
    public static final int[] i0 = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final xd5 j0 = new xd5(new ju1((byte) 5));
    public static final xd5 k0 = new xd5(new ju1((byte) 6));
    public jd7 X;
    public ww1 Y = new ww1();
    public boolean Z;
    public boolean h0;

    public final void a(int i, ArrayList arrayList) {
        switch (i) {
            case 0:
                arrayList.add(new p3());
                break;
            case 1:
                arrayList.add(new r3());
                break;
            case 2:
                arrayList.add(new ta());
                break;
            case 3:
                arrayList.add(new ue());
                break;
            case 4:
                dn2 dn2VarO = j0.o(0);
                if (dn2VarO == null) {
                    arrayList.add(new tq2());
                    break;
                } else {
                    arrayList.add(dn2VarO);
                    break;
                }
            case 5:
                arrayList.add(new au2());
                break;
            case 6:
                arrayList.add(new q75(this.Y, 0));
                break;
            case 7:
                arrayList.add(new qn5());
                break;
            case 8:
                arrayList.add(new by2(this.Y, 192));
                arrayList.add(new yn5(this.Y, 0 | 160));
                break;
            case 9:
                arrayList.add(new ly5());
                break;
            case DictionaryEntry.BASE_FORM /* 10 */:
                arrayList.add(new f07());
                break;
            case DictionaryEntry.READING /* 11 */:
                if (this.X == null) {
                    xt2 xt2Var = fm3.Y;
                    this.X = jd7.i0;
                }
                arrayList.add(new ng9(0, this.Y, new ta9(0L), new gv0(this.X)));
                break;
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                arrayList.add(new sw9());
                break;
            case 14:
                arrayList.add(new bx1(this.Z ? 1 : 0));
                break;
            case 15:
                dn2 dn2VarO2 = k0.o(new Object[0]);
                if (dn2VarO2 != null) {
                    arrayList.add(dn2VarO2);
                    break;
                }
                break;
            case 16:
                arrayList.add(new i70(0, this.Y));
                break;
            case 17:
                arrayList.add(new id0((byte) 1));
                break;
            case 18:
                arrayList.add(new l70((byte) 1));
                break;
            case 19:
                arrayList.add(new id0((byte) 0));
                break;
            case 20:
                arrayList.add(new l93(this.h0 ? 1 : 0));
                break;
            case 21:
                arrayList.add(new l70((byte) 0));
                break;
        }
    }

    @Override // defpackage.gn2
    public final synchronized dn2[] f() {
        return h(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0240 A[Catch: all -> 0x0244, TRY_ENTER, TryCatch #0 {all -> 0x0244, blocks: (B:4:0x0003, B:6:0x0019, B:9:0x0020, B:169:0x0240, B:172:0x0246, B:175:0x024e, B:178:0x0254, B:181:0x025a, B:182:0x025d, B:183:0x0260, B:14:0x002d), top: B:188:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0254 A[Catch: all -> 0x0244, TryCatch #0 {all -> 0x0244, blocks: (B:4:0x0003, B:6:0x0019, B:9:0x0020, B:169:0x0240, B:172:0x0246, B:175:0x024e, B:178:0x0254, B:181:0x025a, B:182:0x025d, B:183:0x0260, B:14:0x002d), top: B:188:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    @Override // defpackage.gn2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized dn2[] h(Uri uri, Map map) {
        ArrayList arrayList;
        int i;
        int iK;
        int i2;
        try {
            int[] iArr = i0;
            arrayList = new ArrayList(21);
            List list = (List) map.get("Content-Type");
            String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
            if (str != null) {
                String strK = tj5.k(str);
                strK.getClass();
                i = 20;
                switch (strK) {
                    case "audio/eac3-joc":
                    case "audio/ac3":
                    case "audio/eac3":
                        i = 0;
                        break;
                    case "video/mp2p":
                        i = 10;
                        break;
                    case "video/mp2t":
                        i = 11;
                        break;
                    case "video/webm":
                    case "audio/x-matroska":
                    case "application/webm":
                    case "audio/webm":
                    case "video/x-matroska":
                        i = 6;
                        break;
                    case "audio/amr-wb":
                    case "audio/amr":
                    case "audio/3gpp":
                        i = 3;
                        break;
                    case "image/avif":
                        i = 21;
                        break;
                    case "image/jpeg":
                        i = 14;
                        break;
                    case "image/webp":
                        i = 18;
                        break;
                    case "application/mp4":
                    case "audio/mp4":
                    case "video/mp4":
                        i = 8;
                        break;
                    case "video/x-msvideo":
                        i = 16;
                        break;
                    case "text/vtt":
                        i = 13;
                        break;
                    case "image/bmp":
                        i = 19;
                        break;
                    case "image/png":
                        i = 17;
                        break;
                    case "video/x-flv":
                        i = 5;
                        break;
                    case "audio/ac4":
                        i = 1;
                        break;
                    case "audio/ogg":
                        i = 9;
                        break;
                    case "audio/wav":
                        i = 12;
                        break;
                    case "audio/flac":
                        i = 4;
                        break;
                    case "audio/midi":
                        i = 15;
                        break;
                    case "audio/mpeg":
                        i = 7;
                        break;
                }
                if (i != -1) {
                    a(i, arrayList);
                }
                iK = y32.K(uri);
                if (iK != -1 && iK != i) {
                    a(iK, arrayList);
                }
                for (i2 = 0; i2 < 21; i2++) {
                    int i3 = iArr[i2];
                    if (i3 != i && i3 != iK) {
                        a(i3, arrayList);
                    }
                }
            }
            i = -1;
            if (i != -1) {
            }
            iK = y32.K(uri);
            if (iK != -1) {
                a(iK, arrayList);
            }
            while (i2 < 21) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return (dn2[]) arrayList.toArray(new dn2[0]);
    }
}
