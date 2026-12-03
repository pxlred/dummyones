package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaMetadataRetriever;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nk9 implements h13 {
    public final /* synthetic */ byte X;

    public /* synthetic */ nk9(byte b) {
        this.X = b;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        String strExtractMetadata;
        Long lQ;
        Integer numO;
        Integer numO2;
        Integer numO3;
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        switch (b) {
            case 0:
                a34 a34Var = (a34) obj;
                a34Var.getClass();
                a34Var.c = true;
                return dj9Var;
            case 1:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 2:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 3:
                return String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(((Byte) obj).byteValue() & 255)}, 1));
            case 4:
                jl9 jl9Var = (jl9) obj;
                jl9Var.getClass();
                return jl9Var.h;
            case 5:
                return dj9Var;
            case 6:
                return new so(((Float) obj).floatValue());
            case 7:
                return new so(((Integer) obj).intValue());
            case 8:
                return Integer.valueOf((int) ((so) obj).a);
            case 9:
                return new so(((d72) obj).X);
            case DictionaryEntry.BASE_FORM /* 10 */:
                return new d72(((so) obj).a);
            case DictionaryEntry.READING /* 11 */:
                g72 g72Var = (g72) obj;
                return new to(g72.a(g72Var.a), g72.b(g72Var.a));
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                to toVar = (to) obj;
                return new g72((Float.floatToRawIntBits(toVar.b) & 4294967295L) | (Float.floatToRawIntBits(toVar.a) << 32));
            case 13:
                f68 f68Var = (f68) obj;
                return new to(Float.intBitsToFloat((int) (f68Var.a >> 32)), Float.intBitsToFloat((int) (f68Var.a & 4294967295L)));
            case 14:
                to toVar2 = (to) obj;
                return new f68((Float.floatToRawIntBits(toVar2.b) & 4294967295L) | (Float.floatToRawIntBits(toVar2.a) << 32));
            case 15:
                dy5 dy5Var = (dy5) obj;
                return new to(Float.intBitsToFloat((int) (dy5Var.a >> 32)), Float.intBitsToFloat((int) (dy5Var.a & 4294967295L)));
            case 16:
                to toVar3 = (to) obj;
                return new dy5((Float.floatToRawIntBits(toVar3.b) & 4294967295L) | (Float.floatToRawIntBits(toVar3.a) << 32));
            case 17:
                long j = ((ms3) obj).a;
                return new to((int) (j >> 32), (int) (j & 4294967295L));
            case 18:
                to toVar4 = (to) obj;
                return new ms3((Math.round(toVar4.b) & 4294967295L) | (Math.round(toVar4.a) << 32));
            case 19:
                long j2 = ((us3) obj).a;
                return new to((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case 20:
                to toVar5 = (to) obj;
                int iRound = Math.round(toVar5.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                return new us3((iRound << 32) | ((Math.round(toVar5.b) >= 0 ? r13 : 0) & 4294967295L));
            case 21:
                qc7 qc7Var = (qc7) obj;
                return new vo(qc7Var.a, qc7Var.b, qc7Var.c, qc7Var.d);
            case 22:
                vo voVar = (vo) obj;
                return new qc7(voVar.a, voVar.b, voVar.c, voVar.d);
            case 23:
                return Float.valueOf(((so) obj).a);
            case 24:
                a34 a34Var2 = (a34) obj;
                a34Var2.getClass();
                a34Var2.c = true;
                return dj9Var;
            case 25:
                ((k42) obj).getClass();
                return new ik((byte) 16);
            case 26:
                z63 z63Var = (z63) obj;
                z63Var.getClass();
                z63Var.q(1.3f);
                z63Var.i(1.3f);
                return dj9Var;
            case 27:
                ts9 ts9Var = (ts9) obj;
                ts9Var.getClass();
                MediaCodecInfo.VideoCapabilities videoCapabilities = ts9Var.b;
                String str = ts9Var.a;
                Comparable upper = videoCapabilities.getSupportedWidths().getUpper();
                Comparable upper2 = videoCapabilities.getSupportedHeights().getUpper();
                int iIntValue = ((Number) videoCapabilities.getBitrateRange().getLower()).intValue() / 1000;
                int iIntValue2 = ((Number) videoCapabilities.getBitrateRange().getUpper()).intValue() / 1000;
                String str2 = ts9Var.c ? " High" : " no High";
                StringBuilder sb = new StringBuilder(str);
                sb.append(" ");
                sb.append(upper);
                sb.append("x");
                sb.append(upper2);
                wl1.s(iIntValue, iIntValue2, " ", "-", sb);
                return u06.s(sb, " kbit/s", str2);
            case 28:
                ur9 ur9Var = (ur9) obj;
                ur9Var.getClass();
                return ur9Var.a;
            default:
                MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) obj;
                mediaMetadataRetriever.getClass();
                if (tt3.o0(mediaMetadataRetriever.extractMetadata(17), "yes") && (strExtractMetadata = mediaMetadataRetriever.extractMetadata(9)) != null && (lQ = zp8.Q(strExtractMetadata)) != null) {
                    long jLongValue = lQ.longValue();
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                    if (strExtractMetadata2 != null && (numO = zp8.O(10, strExtractMetadata2)) != null) {
                        int iIntValue3 = numO.intValue();
                        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                        if (strExtractMetadata3 != null && (numO2 = zp8.O(10, strExtractMetadata3)) != null) {
                            int iIntValue4 = numO2.intValue();
                            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
                            int iIntValue5 = (strExtractMetadata4 == null || (numO3 = zp8.O(10, strExtractMetadata4)) == null) ? 0 : numO3.intValue();
                            boolean zO0 = tt3.o0(mediaMetadataRetriever.extractMetadata(16), "yes");
                            int i = ((iIntValue5 % 360) + 360) % 180 == 90 ? 1 : 0;
                            if (iIntValue3 > 0 && iIntValue4 > 0 && jLongValue > 0) {
                                return new lt9(jLongValue, i != 0 ? iIntValue4 : iIntValue3, i != 0 ? iIntValue3 : iIntValue4, iIntValue5, zO0);
                            }
                        }
                    }
                }
                return null;
        }
    }
}
