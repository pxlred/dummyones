package androidx.media3.common.util;

import android.util.Pair;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.MimeTypes;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import io.ktor.utils.io.ByteChannelKt;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class CodecSpecificDataUtil {
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final String[] HEVC_GENERAL_PROFILE_SPACE_STRINGS = {"", "A", "B", "C"};
    public static final Pattern PROFILE_PATTERN = Pattern.compile("^\\D?(\\d+)$");

    public static String buildHevcCodecString(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        Object[] objArr = {HEVC_GENERAL_PROFILE_SPACE_STRINGS[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(z ? 'H' : 'L'), Integer.valueOf(i4)};
        String str = Util.DEVICE_DEBUG_INFO;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i5 = 0; i5 < length; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x060a A[Catch: NumberFormatException -> 0x0614, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0614, blocks: (B:438:0x05bd, B:440:0x05d1, B:451:0x05ef, B:462:0x060a), top: B:698:0x05bd }] */
    /* JADX WARN: Removed duplicated region for block: B:473:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x08fd  */
    /* JADX WARN: Removed duplicated region for block: B:688:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:690:0x093d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair getCodecProfileAndLevel(Format format) {
        char c;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Integer num;
        Integer numValueOf = 1024;
        String str = format.codecs;
        ColorInfo colorInfo = format.colorInfo;
        String str2 = format.codecs;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(format.sampleMimeType)) {
            if (strArrSplit.length < 3) {
                Format$$ExternalSyntheticOutline0.m("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
                return null;
            }
            Matcher matcher = PROFILE_PATTERN.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                Format$$ExternalSyntheticOutline0.m("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                switch (strGroup) {
                    case "00":
                        num = 1;
                        break;
                    case "01":
                        num = 2;
                        break;
                    case "02":
                        num = 4;
                        break;
                    case "03":
                        num = 8;
                        break;
                    case "04":
                        num = 16;
                        break;
                    case "05":
                        num = 32;
                        break;
                    case "06":
                        num = 64;
                        break;
                    case "07":
                        num = 128;
                        break;
                    case "08":
                        num = 256;
                        break;
                    case "09":
                        num = 512;
                        break;
                    case "10":
                        num = numValueOf;
                        break;
                }
            } else {
                num = null;
            }
            if (num == null) {
                Format$$ExternalSyntheticOutline0.m("Unknown Dolby Vision profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            String str3 = strArrSplit[2];
            if (str3 != null) {
                switch (str3) {
                    case "01":
                        numValueOf = 1;
                        break;
                    case "02":
                        numValueOf = 2;
                        break;
                    case "03":
                        numValueOf = 4;
                        break;
                    case "04":
                        numValueOf = 8;
                        break;
                    case "05":
                        numValueOf = 16;
                        break;
                    case "06":
                        numValueOf = 32;
                        break;
                    case "07":
                        numValueOf = 64;
                        break;
                    case "08":
                        numValueOf = 128;
                        break;
                    case "09":
                        numValueOf = 256;
                        break;
                    case "10":
                        numValueOf = 512;
                        break;
                    case "12":
                        numValueOf = 2048;
                        break;
                    case "13":
                        numValueOf = 4096;
                        break;
                }
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return new Pair(num, numValueOf);
            }
            Format$$ExternalSyntheticOutline0.m("Unknown Dolby Vision level string: ", str3, "CodecSpecificDataUtil");
            return null;
        }
        String str4 = strArrSplit[0];
        str4.getClass();
        switch (str4.hashCode()) {
            case 2986313:
                if (!str4.equals("ac-4")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case 3001066:
                if (str4.equals("apv1")) {
                    c = 1;
                    break;
                }
                break;
            case 3004662:
                if (str4.equals("av01")) {
                    c = 2;
                    break;
                }
                break;
            case 3006243:
                if (str4.equals("avc1")) {
                    c = 3;
                    break;
                }
                break;
            case 3006244:
                if (str4.equals("avc2")) {
                    c = 4;
                    break;
                }
                break;
            case 3199032:
                if (str4.equals("hev1")) {
                    c = 5;
                    break;
                }
                break;
            case 3214780:
                if (str4.equals("hvc1")) {
                    c = 6;
                    break;
                }
                break;
            case 3224753:
                if (str4.equals("iamf")) {
                    c = 7;
                    break;
                }
                break;
            case 3356560:
                if (str4.equals("mp4a")) {
                    c = '\b';
                    break;
                }
                break;
            case 3475740:
                if (str4.equals("s263")) {
                    c = '\t';
                    break;
                }
                break;
            case 3624515:
                if (str4.equals("vp09")) {
                    c = '\n';
                    break;
                }
                break;
            case 3631854:
                if (str4.equals("vvc1")) {
                    c = 11;
                    break;
                }
                break;
            case 3632040:
                if (str4.equals("vvi1")) {
                    c = '\f';
                    break;
                }
                break;
        }
        int i16 = 8192;
        switch (c) {
            case 0:
                if (strArrSplit.length != 4) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i17 = Integer.parseInt(strArrSplit[1]);
                        int i18 = Integer.parseInt(strArrSplit[2]);
                        int i19 = Integer.parseInt(strArrSplit[3]);
                        if (i17 != 0) {
                            if (i17 != 1) {
                                if (i17 == 2) {
                                    i = i18 == 1 ? 1026 : i18 == 2 ? 1028 : -1;
                                }
                            } else if (i18 == 0) {
                                i = 513;
                            } else if (i18 == 1) {
                                i = 514;
                            }
                        } else if (i18 == 0) {
                            i = 257;
                        }
                        if (i == -1) {
                            Log.w("CodecSpecificDataUtil", "Unknown AC-4 profile: " + i17 + "." + i18);
                            break;
                        } else {
                            if (i19 == 0) {
                                i2 = 1;
                            } else if (i19 == 1) {
                                i2 = 2;
                            } else if (i19 == 2) {
                                i2 = 4;
                            } else if (i19 == 3) {
                                i2 = 8;
                            } else if (i19 != 4) {
                                i3 = -1;
                                i2 = -1;
                                if (i2 == i3) {
                                    break;
                                } else {
                                    Format$$ExternalSyntheticOutline0.m(i19, "Unknown AC-4 level: ", "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                i2 = 16;
                            }
                            i3 = -1;
                            if (i2 == i3) {
                            }
                        }
                    } catch (NumberFormatException unused) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
            case 1:
                if (strArrSplit.length < 4) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed APV codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i20 = Integer.parseInt(strArrSplit[1].substring(4));
                        int i21 = Integer.parseInt(strArrSplit[2].substring(4));
                        int i22 = Integer.parseInt(strArrSplit[3].substring(4));
                        if (i20 != 33) {
                            if (i20 != 44) {
                                Format$$ExternalSyntheticOutline0.m(i20, "Ignoring invalid APV profile: ", "CodecSpecificDataUtil");
                                break;
                            }
                        } else {
                            i16 = 1;
                        }
                        int i23 = (i21 / 30) * 2;
                        if (i21 % 30 == 0) {
                            i23--;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        Log.w("CodecSpecificDataUtil", "Ignoring malformed APV codec string: " + str2, e);
                        return null;
                    }
                }
            case 2:
                if (strArrSplit.length < 4) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i24 = Integer.parseInt(strArrSplit[1]);
                        int i25 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                        int i26 = Integer.parseInt(strArrSplit[3]);
                        if (i24 == 0) {
                            int i27 = 8;
                            if (i26 != 8 && i26 != 10) {
                                Format$$ExternalSyntheticOutline0.m(i26, "Unknown AV1 bit depth: ", "CodecSpecificDataUtil");
                                break;
                            } else {
                                int i28 = i26 == 8 ? 1 : (colorInfo == null || !(colorInfo.hdrStaticInfo != null || (i4 = colorInfo.colorTransfer) == 7 || i4 == 6)) ? 2 : 4096;
                                switch (i25) {
                                    case 0:
                                        i27 = 1;
                                        break;
                                    case 1:
                                        i27 = 2;
                                        break;
                                    case 2:
                                        i27 = 4;
                                        break;
                                    case 3:
                                        break;
                                    case 4:
                                        i27 = 16;
                                        break;
                                    case 5:
                                        i27 = 32;
                                        break;
                                    case 6:
                                        i27 = 64;
                                        break;
                                    case 7:
                                        i27 = 128;
                                        break;
                                    case 8:
                                        i27 = 256;
                                        break;
                                    case 9:
                                        i27 = 512;
                                        break;
                                    case 10:
                                        i27 = 1024;
                                        break;
                                    case 11:
                                        i27 = 2048;
                                        break;
                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                        i27 = 4096;
                                        break;
                                    case 13:
                                        i27 = 8192;
                                        break;
                                    case 14:
                                        i27 = 16384;
                                        break;
                                    case 15:
                                        i27 = 32768;
                                        break;
                                    case 16:
                                        i27 = 65536;
                                        break;
                                    case 17:
                                        i27 = 131072;
                                        break;
                                    case 18:
                                        i27 = 262144;
                                        break;
                                    case 19:
                                        i27 = 524288;
                                        break;
                                    case 20:
                                        i27 = ByteChannelKt.CHANNEL_MAX_SIZE;
                                        break;
                                    case 21:
                                        i27 = 2097152;
                                        break;
                                    case 22:
                                        i27 = 4194304;
                                        break;
                                    case 23:
                                        i27 = 8388608;
                                        break;
                                    default:
                                        i27 = -1;
                                        break;
                                }
                                if (i27 != -1) {
                                    break;
                                } else {
                                    Format$$ExternalSyntheticOutline0.m(i25, "Unknown AV1 level: ", "CodecSpecificDataUtil");
                                    break;
                                }
                            }
                        } else {
                            Format$$ExternalSyntheticOutline0.m(i24, "Unknown AV1 profile: ", "CodecSpecificDataUtil");
                            break;
                        }
                    } catch (NumberFormatException unused2) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
                break;
            case 3:
            case 4:
                if (strArrSplit.length < 2) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        if (strArrSplit[1].length() != 6) {
                            i5 = 16;
                            if (strArrSplit.length < 3) {
                                Log.w("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                break;
                            } else {
                                i6 = Integer.parseInt(strArrSplit[1]);
                                i7 = Integer.parseInt(strArrSplit[2]);
                            }
                        } else {
                            i5 = 16;
                            i6 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                            i7 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                        }
                        if (i6 != 66) {
                            if (i6 == 77) {
                                i9 = -1;
                                i8 = 2;
                            } else if (i6 == 88) {
                                i9 = -1;
                                i8 = 4;
                            } else if (i6 == 100) {
                                i9 = -1;
                                i8 = 8;
                            } else if (i6 == 110) {
                                i8 = i5;
                            } else if (i6 == 122) {
                                i9 = -1;
                                i8 = 32;
                            } else if (i6 != 244) {
                                i9 = -1;
                                i8 = -1;
                            } else {
                                i9 = -1;
                                i8 = 64;
                            }
                            if (i8 == i9) {
                                switch (i7) {
                                    case 10:
                                        i5 = 1;
                                        i10 = -1;
                                        break;
                                    case 11:
                                        i10 = -1;
                                        i5 = 4;
                                        break;
                                    case DictionaryEntry.PRONUNCIATION /* 12 */:
                                        i10 = -1;
                                        i5 = 8;
                                        break;
                                    case 13:
                                        i10 = -1;
                                        break;
                                    default:
                                        switch (i7) {
                                            case 20:
                                                i10 = -1;
                                                i5 = 32;
                                                break;
                                            case 21:
                                                i10 = -1;
                                                i5 = 64;
                                                break;
                                            case 22:
                                                i10 = -1;
                                                i5 = 128;
                                                break;
                                            default:
                                                switch (i7) {
                                                    case 30:
                                                        i5 = 256;
                                                        i10 = -1;
                                                        break;
                                                    case 31:
                                                        i10 = -1;
                                                        i5 = 512;
                                                        break;
                                                    case 32:
                                                        i10 = -1;
                                                        i5 = 1024;
                                                        break;
                                                    default:
                                                        switch (i7) {
                                                            case 40:
                                                                i10 = -1;
                                                                i5 = 2048;
                                                                break;
                                                            case 41:
                                                                i10 = -1;
                                                                i5 = 4096;
                                                                break;
                                                            case 42:
                                                                i5 = 8192;
                                                                i10 = -1;
                                                                break;
                                                            default:
                                                                switch (i7) {
                                                                    case 50:
                                                                        i5 = 16384;
                                                                        i10 = -1;
                                                                        break;
                                                                    case 51:
                                                                        i5 = 32768;
                                                                        i10 = -1;
                                                                        break;
                                                                    case 52:
                                                                        i5 = 65536;
                                                                        i10 = -1;
                                                                        break;
                                                                    default:
                                                                        i10 = -1;
                                                                        i5 = -1;
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                                if (i5 != i10) {
                                    break;
                                } else {
                                    Format$$ExternalSyntheticOutline0.m(i7, "Unknown AVC level: ", "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                Format$$ExternalSyntheticOutline0.m(i6, "Unknown AVC profile: ", "CodecSpecificDataUtil");
                                break;
                            }
                        } else {
                            i8 = 1;
                        }
                        i9 = -1;
                        if (i8 == i9) {
                        }
                    } catch (NumberFormatException unused3) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
            case 7:
                if (strArrSplit.length < 4) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed IAMF codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i29 = 1 << (Integer.parseInt(strArrSplit[1]) + 16);
                        String str5 = strArrSplit[3];
                        str5.getClass();
                        switch (str5) {
                            case "Opus":
                                i11 = 1;
                                break;
                            case "fLaC":
                                i11 = 4;
                                break;
                            case "ipcm":
                                i11 = 8;
                                break;
                            case "mp4a":
                                i11 = 2;
                                break;
                            default:
                                Log.w("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + strArrSplit[3]);
                                break;
                        }
                        break;
                    } catch (NumberFormatException e2) {
                        Log.w("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + strArrSplit[1], e2);
                        return null;
                    }
                }
            case '\b':
                if (strArrSplit.length == 3) {
                    try {
                        if ("audio/mp4a-latm".equals(MimeTypes.getMimeTypeFromMp4ObjectType(Integer.parseInt(strArrSplit[1], 16)))) {
                            int i30 = Integer.parseInt(strArrSplit[2]);
                            int i31 = 17;
                            if (i30 == 17) {
                                i12 = -1;
                                if (i31 != i12) {
                                    break;
                                }
                            } else {
                                if (i30 != 20) {
                                    i31 = 23;
                                    if (i30 != 23) {
                                        i31 = 29;
                                        if (i30 != 29) {
                                            i31 = 39;
                                            if (i30 != 39) {
                                                i31 = 42;
                                                if (i30 != 42) {
                                                    switch (i30) {
                                                        case 1:
                                                            i31 = 1;
                                                            break;
                                                        case 2:
                                                            i12 = -1;
                                                            i31 = 2;
                                                            break;
                                                        case 3:
                                                            i31 = 3;
                                                            break;
                                                        case 4:
                                                            i12 = -1;
                                                            i31 = 4;
                                                            break;
                                                        case 5:
                                                            i31 = 5;
                                                            break;
                                                        case 6:
                                                            i12 = -1;
                                                            i31 = 6;
                                                            break;
                                                        default:
                                                            i12 = -1;
                                                            i31 = -1;
                                                            break;
                                                    }
                                                    if (i31 != i12) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    i31 = 20;
                                }
                                i12 = -1;
                                if (i31 != i12) {
                                }
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    }
                } else {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                }
                break;
            case '\t':
                Pair pair = new Pair(1, 1);
                if (strArrSplit.length < 3) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        break;
                    } catch (NumberFormatException unused5) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        return pair;
                    }
                }
            case '\n':
                if (strArrSplit.length < 3) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i32 = Integer.parseInt(strArrSplit[1]);
                        int i33 = Integer.parseInt(strArrSplit[2]);
                        int i34 = i32 != 0 ? i32 != 1 ? i32 != 2 ? i32 != 3 ? -1 : 8 : 4 : 2 : 1;
                        if (i34 == -1) {
                            Format$$ExternalSyntheticOutline0.m(i32, "Unknown VP9 profile: ", "CodecSpecificDataUtil");
                            break;
                        } else {
                            if (i33 != 10) {
                                if (i33 == 11) {
                                    i14 = -1;
                                    i13 = 2;
                                } else if (i33 == 20) {
                                    i14 = -1;
                                    i13 = 4;
                                } else if (i33 == 21) {
                                    i14 = -1;
                                    i13 = 8;
                                } else if (i33 == 30) {
                                    i14 = -1;
                                    i13 = 16;
                                } else if (i33 == 31) {
                                    i14 = -1;
                                    i13 = 32;
                                } else if (i33 == 40) {
                                    i14 = -1;
                                    i13 = 64;
                                } else if (i33 == 41) {
                                    i14 = -1;
                                    i13 = 128;
                                } else if (i33 == 50) {
                                    i13 = 256;
                                } else if (i33 != 51) {
                                    switch (i33) {
                                        case 60:
                                            i14 = -1;
                                            i13 = 2048;
                                            break;
                                        case 61:
                                            i14 = -1;
                                            i13 = 4096;
                                            break;
                                        case 62:
                                            i13 = 8192;
                                            break;
                                        default:
                                            i14 = -1;
                                            i13 = -1;
                                            break;
                                    }
                                } else {
                                    i14 = -1;
                                    i13 = 512;
                                }
                                if (i13 == i14) {
                                    break;
                                } else {
                                    Format$$ExternalSyntheticOutline0.m(i33, "Unknown VP9 level: ", "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                i13 = 1;
                            }
                            i14 = -1;
                            if (i13 == i14) {
                            }
                        }
                    } catch (NumberFormatException unused6) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
            case 11:
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                if (strArrSplit.length < 3) {
                    Format$$ExternalSyntheticOutline0.m("Ignoring malformed VVC codec string: ", str2, "CodecSpecificDataUtil");
                    break;
                } else {
                    try {
                        int i35 = Integer.parseInt(strArrSplit[1]);
                        if (i35 != 1) {
                            if (i35 != 65) {
                                Log.w("CodecSpecificDataUtil", "Unknown VVC profile IDC: " + strArrSplit[1]);
                                break;
                            } else {
                                i15 = 4;
                            }
                        } else {
                            i15 = (colorInfo == null || colorInfo.colorTransfer != 6) ? (colorInfo == null || colorInfo.lumaBitdepth != 8) ? 2 : 1 : 4096;
                        }
                        String str6 = strArrSplit[2];
                        if (str6 != null) {
                            switch (str6) {
                                case "H64":
                                    numValueOf = 64;
                                    break;
                                case "H67":
                                    numValueOf = 256;
                                    break;
                                case "H83":
                                    numValueOf = 4096;
                                    break;
                                case "H86":
                                    numValueOf = 16384;
                                    break;
                                case "H96":
                                    numValueOf = 65536;
                                    break;
                                case "L16":
                                    numValueOf = 1;
                                    break;
                                case "L32":
                                    numValueOf = 2;
                                    break;
                                case "L35":
                                    numValueOf = 4;
                                    break;
                                case "L48":
                                    numValueOf = 8;
                                    break;
                                case "L51":
                                    numValueOf = 16;
                                    break;
                                case "L64":
                                    numValueOf = 32;
                                    break;
                                case "L67":
                                    numValueOf = 128;
                                    break;
                                case "L80":
                                    numValueOf = 512;
                                    break;
                                case "L83":
                                    numValueOf = 2048;
                                    break;
                                case "L86":
                                    numValueOf = 8192;
                                    break;
                                case "L96":
                                    numValueOf = 32768;
                                    break;
                                case "H112":
                                    numValueOf = 262144;
                                    break;
                                case "H128":
                                    numValueOf = Integer.valueOf(ByteChannelKt.CHANNEL_MAX_SIZE);
                                    break;
                                case "H144":
                                    numValueOf = 4194304;
                                    break;
                                case "L112":
                                    numValueOf = 131072;
                                    break;
                                case "L128":
                                    numValueOf = 524288;
                                    break;
                                case "L144":
                                    numValueOf = 2097152;
                                    break;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            break;
                        } else {
                            Format$$ExternalSyntheticOutline0.m("Unknown VVC level string: ", str6, "CodecSpecificDataUtil");
                            break;
                        }
                    } catch (NumberFormatException unused7) {
                        Format$$ExternalSyntheticOutline0.m("Ignoring malformed VVC codec string: ", str2, "CodecSpecificDataUtil");
                        return null;
                    }
                }
        }
        return null;
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair getHevcProfileAndLevel(String str, String[] strArr, ColorInfo colorInfo) {
        int i;
        Integer numValueOf;
        if (strArr.length < 4) {
            Format$$ExternalSyntheticOutline0.m("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = PROFILE_PATTERN.matcher(strArr[1]);
        if (!matcher.matches()) {
            Format$$ExternalSyntheticOutline0.m("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        char c = 6;
        if ("1".equals(strGroup)) {
            i = 1;
        } else if ("2".equals(strGroup)) {
            i = (colorInfo == null || colorInfo.colorTransfer != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(strGroup)) {
                Format$$ExternalSyntheticOutline0.m("Unknown HEVC profile string: ", strGroup, "CodecSpecificDataUtil");
                return null;
            }
            i = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 70821:
                    if (!str2.equals("H30")) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 70914:
                    if (str2.equals("H60")) {
                        c = 1;
                        break;
                    }
                    break;
                case 70917:
                    if (str2.equals("H63")) {
                        c = 2;
                        break;
                    }
                    break;
                case 71007:
                    if (str2.equals("H90")) {
                        c = 3;
                        break;
                    }
                    break;
                case 71010:
                    if (str2.equals("H93")) {
                        c = 4;
                        break;
                    }
                    break;
                case 74665:
                    if (str2.equals("L30")) {
                        c = 5;
                        break;
                    }
                    break;
                case 74758:
                    if (!str2.equals("L60")) {
                    }
                    break;
                case 74761:
                    if (str2.equals("L63")) {
                        c = 7;
                        break;
                    }
                    break;
                case 74851:
                    if (str2.equals("L90")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 74854:
                    if (str2.equals("L93")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 2193639:
                    if (str2.equals("H120")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 2193642:
                    if (str2.equals("H123")) {
                        c = 11;
                        break;
                    }
                    break;
                case 2193732:
                    if (str2.equals("H150")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 2193735:
                    if (str2.equals("H153")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 2193738:
                    if (str2.equals("H156")) {
                        c = 14;
                        break;
                    }
                    break;
                case 2193825:
                    if (str2.equals("H180")) {
                        c = 15;
                        break;
                    }
                    break;
                case 2193828:
                    if (str2.equals("H183")) {
                        c = 16;
                        break;
                    }
                    break;
                case 2193831:
                    if (str2.equals("H186")) {
                        c = 17;
                        break;
                    }
                    break;
                case 2312803:
                    if (str2.equals("L120")) {
                        c = 18;
                        break;
                    }
                    break;
                case 2312806:
                    if (str2.equals("L123")) {
                        c = 19;
                        break;
                    }
                    break;
                case 2312896:
                    if (str2.equals("L150")) {
                        c = 20;
                        break;
                    }
                    break;
                case 2312899:
                    if (str2.equals("L153")) {
                        c = 21;
                        break;
                    }
                    break;
                case 2312902:
                    if (str2.equals("L156")) {
                        c = 22;
                        break;
                    }
                    break;
                case 2312989:
                    if (str2.equals("L180")) {
                        c = 23;
                        break;
                    }
                    break;
                case 2312992:
                    if (str2.equals("L183")) {
                        c = 24;
                        break;
                    }
                    break;
                case 2312995:
                    if (str2.equals("L186")) {
                        c = 25;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    numValueOf = 2;
                    break;
                case 1:
                    numValueOf = 8;
                    break;
                case 2:
                    numValueOf = 32;
                    break;
                case 3:
                    numValueOf = 128;
                    break;
                case 4:
                    numValueOf = 512;
                    break;
                case 5:
                    numValueOf = 1;
                    break;
                case 6:
                    numValueOf = 4;
                    break;
                case 7:
                    numValueOf = 16;
                    break;
                case '\b':
                    numValueOf = 64;
                    break;
                case '\t':
                    numValueOf = 256;
                    break;
                case '\n':
                    numValueOf = 2048;
                    break;
                case 11:
                    numValueOf = 8192;
                    break;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    numValueOf = 32768;
                    break;
                case '\r':
                    numValueOf = 131072;
                    break;
                case 14:
                    numValueOf = 524288;
                    break;
                case 15:
                    numValueOf = 2097152;
                    break;
                case 16:
                    numValueOf = 8388608;
                    break;
                case 17:
                    numValueOf = 33554432;
                    break;
                case 18:
                    numValueOf = 1024;
                    break;
                case 19:
                    numValueOf = 4096;
                    break;
                case 20:
                    numValueOf = 16384;
                    break;
                case 21:
                    numValueOf = 65536;
                    break;
                case 22:
                    numValueOf = 262144;
                    break;
                case 23:
                    numValueOf = Integer.valueOf(ByteChannelKt.CHANNEL_MAX_SIZE);
                    break;
                case 24:
                    numValueOf = 4194304;
                    break;
                case 25:
                    numValueOf = 16777216;
                    break;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new Pair(Integer.valueOf(i), numValueOf);
        }
        Format$$ExternalSyntheticOutline0.m("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
        return null;
    }
}
