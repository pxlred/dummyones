package kotlin.time;

import com.google.common.base.Splitter;
import io.ktor.client.utils.CIOKt;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;
import kotlin.uuid.UuidKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public abstract class InstantKt {
    public static final int[] POWERS_OF_TEN = {1, 10, 100, CIOKt.DEFAULT_HTTP_POOL_SIZE, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    public static final int[] asciiDigitPositionsInIsoStringAfterYear = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};
    public static final int[] colonsInIsoOffsetString = {3, 6};
    public static final int[] asciiDigitsInIsoOffsetString = {1, 2, 4, 5, 7, 8};

    public static final long addMillisWithoutOverflow(long j, long j2) {
        if (j != 4611686018427387903L && j != -4611686018427387903L) {
            return (j2 == 4611686018427387903L || j2 == -4611686018427387903L) ? j2 : UuidKt.coerceIn(j + j2, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j2 || j2 >= 4611686018427387903L) && (j2 ^ j) < 0) {
            return 9223372036854759646L;
        }
        return j;
    }

    public static final long convertDurationUnitToMilliseconds(long j, DurationUnit durationUnit) {
        long j2;
        int iOrdinal = durationUnit.ordinal();
        if (iOrdinal == 2) {
            j2 = 1;
        } else if (iOrdinal == 3) {
            j2 = 1000;
        } else if (iOrdinal == 4) {
            j2 = 60000;
        } else if (iOrdinal == 5) {
            j2 = 3600000;
        } else {
            if (iOrdinal != 6) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$3(durationUnit, "Wrong unit for millisMultiplier: ");
                return 0L;
            }
            j2 = 86400000;
        }
        if (j == 0) {
            return 0L;
        }
        if (j == 1) {
            if (j2 <= 4611686018427387903L) {
                return j2;
            }
        } else if (j2 != 1) {
            int iNumberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j)) - Long.numberOfLeadingZeros(j2);
            if (iNumberOfLeadingZeros < 63) {
                return j * j2;
            }
            if (iNumberOfLeadingZeros <= 63) {
                long j3 = j * j2;
                if (j3 <= 4611686018427387903L) {
                    return j3;
                }
            }
        } else if (j <= 4611686018427387903L) {
            return j;
        }
        return 4611686018427387903L;
    }

    public static final long durationOfMillis(long j) {
        long j2 = (j << 1) + 1;
        Duration.Companion.getClass();
        int i = DurationJvmKt.$r8$clinit;
        return j2;
    }

    public static final void formatIso$lambda$0$appendTwoDigits(StringBuilder sb, StringBuilder sb2, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb2.append(i);
    }

    public static final long infinityOfSign(long j) {
        if (j < 0) {
            Path.Companion companion = Duration.Companion;
            return Duration.NEG_INFINITE;
        }
        Path.Companion companion2 = Duration.Companion;
        return Duration.INFINITE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x029a, code lost:
    
        okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x029d, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010a, code lost:
    
        r25 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0110, code lost:
    
        if (r5 == r26.length()) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0116, code lost:
    
        if (r2 == '+') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0118, code lost:
    
        if (r2 == '-') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011a, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x011c, code lost:
    
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0120, code lost:
    
        if (r5 == (r23 + r2)) goto L195;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0199 A[LOOP:7: B:106:0x0197->B:107:0x0199, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015c A[LOOP:5: B:95:0x015a->B:96:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long parseDuration$default(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        int iMin;
        int i7;
        int i8;
        int i9;
        int i10;
        double d;
        long jRoundToLong;
        char cCharAt;
        int i11;
        char cCharAt2;
        int i12;
        int i13;
        char cCharAt3;
        if (str.length() == 0) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("The string is empty");
            return 0L;
        }
        char cCharAt4 = str.charAt(0);
        int i14 = 1;
        char c = '-';
        char c2 = '+';
        if (cCharAt4 != '+') {
            i2 = cCharAt4 != '-' ? 0 : 1;
            i = i2;
        } else {
            i = 0;
            i2 = 1;
        }
        if (str.length() <= i2) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("No components");
            return 0L;
        }
        if (str.charAt(i2) != 'P') {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
            return 0L;
        }
        int i15 = i2 + 1;
        if (i15 == str.length()) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
            return 0L;
        }
        int i16 = 0;
        DurationUnit durationUnit = null;
        long jConvertDurationUnitToMilliseconds = 0;
        long j2 = 0;
        while (i15 < str.length()) {
            char cCharAt5 = str.charAt(i15);
            if (cCharAt5 != 'T') {
                LongParser longParser = LongParser.iso;
                int i17 = i14;
                char cCharAt6 = str.charAt(i15);
                if (cCharAt6 == c2) {
                    i3 = i15 + 1;
                } else {
                    if (cCharAt6 == c) {
                        i3 = i15 + 1;
                        i4 = -1;
                        while (i3 < str.length() && str.charAt(i3) == '0') {
                            i3++;
                        }
                        j = 0;
                        while (true) {
                            if (i3 >= str.length()) {
                                char cCharAt7 = str.charAt(i3);
                                i5 = i15;
                                if ('0' <= cCharAt7 && cCharAt7 < ':') {
                                    i12 = cCharAt7 - '0';
                                    i13 = i;
                                    long j3 = longParser.overflowThreshold;
                                    if (j <= j3 && (j != j3 || i12 <= longParser.lastDigitMax)) {
                                        j = (j << 3) + (j << i17) + i12;
                                        i3++;
                                        i15 = i5;
                                        longParser = longParser;
                                        i = i13;
                                    }
                                }
                            } else {
                                i5 = i15;
                            }
                        }
                        int i18 = i13;
                        while (i3 < str.length() && '0' <= (cCharAt3 = str.charAt(i3)) && cCharAt3 < ':') {
                            i3++;
                        }
                        if (i3 != str.length()) {
                            if (i3 != i5 + ((cCharAt5 == '+' || cCharAt5 == '-') ? i17 : 0)) {
                                j = 4611686018427387903L;
                                long j4 = j;
                                char cCharAt8 = str.charAt(i3);
                                DurationUnit durationUnit2 = DurationUnit.SECONDS;
                                if (cCharAt8 == '.') {
                                    int i19 = i3 + 1;
                                    int iMin2 = Math.min(i3 + 7, str.length());
                                    int i20 = 0;
                                    for (int i21 = i19; i21 < iMin2; i21++) {
                                        char cCharAt9 = str.charAt(i21);
                                        if ('0' > cCharAt9 || cCharAt9 >= ':') {
                                            for (i6 = 0; i6 < 6 - (i21 - i19); i6++) {
                                                i20 = (i20 << 1) + (i20 << 3);
                                            }
                                            iMin = Math.min(i21 + 9, str.length());
                                            i7 = i21;
                                            i8 = 0;
                                            while (true) {
                                                if (i7 >= iMin) {
                                                    i11 = iMin;
                                                    cCharAt2 = str.charAt(i7);
                                                    i9 = i7;
                                                    if ('0' <= cCharAt2 && cCharAt2 < ':') {
                                                        i8 = (cCharAt2 - '0') + (i8 << 3) + (i8 << 1);
                                                        i7 = i9 + 1;
                                                        iMin = i11;
                                                    }
                                                } else {
                                                    i9 = i7;
                                                }
                                            }
                                            for (i10 = 0; i10 < 9 - (i9 - i21); i10++) {
                                                i8 = (i8 << 1) + (i8 << 3);
                                            }
                                            i3 = i9;
                                            while (i3 < str.length() && '0' <= (cCharAt = str.charAt(i3)) && cCharAt < ':') {
                                                i3++;
                                            }
                                            if (i3 != i19 || i3 == str.length() || str.charAt(i3) != 'S') {
                                                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                                                return 0L;
                                            }
                                            long j5 = (i20 * 1000000000) + i8;
                                            long j6 = i4;
                                            double d2 = j5;
                                            switch (durationUnit2) {
                                                case NANOSECONDS:
                                                    d = 1.0E-15d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                case MICROSECONDS:
                                                    d = 1.0E-12d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                case MILLISECONDS:
                                                    d = 1.0E-9d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                case SECONDS:
                                                    d = 1.0E-6d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                case MINUTES:
                                                    d = 6.0E-5d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                case HOURS:
                                                    d = 0.0036d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                case DAYS:
                                                    d = 0.0864d;
                                                    jRoundToLong = MathKt.roundToLong(d2 * d);
                                                    break;
                                                default:
                                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$3(durationUnit2, "Unknown unit: ");
                                                    jRoundToLong = 0;
                                                    break;
                                            }
                                            j2 = jRoundToLong * j6;
                                        } else {
                                            i20 = (cCharAt9 - '0') + (i20 << 3) + (i20 << 1);
                                        }
                                    }
                                    while (i6 < 6 - (i21 - i19)) {
                                    }
                                    iMin = Math.min(i21 + 9, str.length());
                                    i7 = i21;
                                    i8 = 0;
                                    while (true) {
                                        if (i7 >= iMin) {
                                        }
                                        i8 = (cCharAt2 - '0') + (i8 << 3) + (i8 << 1);
                                        i7 = i9 + 1;
                                        iMin = i11;
                                    }
                                    while (i10 < 9 - (i9 - i21)) {
                                    }
                                    i3 = i9;
                                    while (i3 < str.length()) {
                                        i3++;
                                    }
                                    if (i3 != i19) {
                                    }
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                                    return 0L;
                                }
                                char cCharAt10 = str.charAt(i3);
                                DurationUnit durationUnit3 = DurationUnit.DAYS;
                                if (cCharAt10 == 'D') {
                                    durationUnit2 = durationUnit3;
                                } else if (cCharAt10 == 'H') {
                                    durationUnit2 = DurationUnit.HOURS;
                                } else if (cCharAt10 == 'M') {
                                    durationUnit2 = DurationUnit.MINUTES;
                                } else if (cCharAt10 != 'S') {
                                    durationUnit2 = null;
                                }
                                if (durationUnit2 == null) {
                                    throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i3));
                                }
                                if (durationUnit != null && durationUnit.compareTo(durationUnit2) <= 0) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Unexpected order of duration components");
                                    return 0L;
                                }
                                if (durationUnit2 == durationUnit3) {
                                    if (i16 != 0) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                                        return 0L;
                                    }
                                    jConvertDurationUnitToMilliseconds = convertDurationUnitToMilliseconds(j4, durationUnit2) * i4;
                                } else {
                                    if (i16 == 0) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                                        return 0L;
                                    }
                                    long jAddMillisWithoutOverflow = addMillisWithoutOverflow(jConvertDurationUnitToMilliseconds, convertDurationUnitToMilliseconds(j4, durationUnit2) * i4);
                                    if (jAddMillisWithoutOverflow == 9223372036854759646L) {
                                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                                        return 0L;
                                    }
                                    jConvertDurationUnitToMilliseconds = jAddMillisWithoutOverflow;
                                }
                                i15 = i3 + 1;
                                durationUnit = durationUnit2;
                                i14 = i17;
                                i = i18;
                                c = '-';
                                c2 = '+';
                            }
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                        return 0L;
                    }
                    i3 = i15;
                }
                i4 = i17;
                while (i3 < str.length()) {
                    i3++;
                }
                j = 0;
                while (true) {
                    if (i3 >= str.length()) {
                    }
                    j = (j << 3) + (j << i17) + i12;
                    i3++;
                    i15 = i5;
                    longParser = longParser;
                    i = i13;
                }
                int i182 = i13;
                while (i3 < str.length()) {
                    i3++;
                }
                if (i3 != str.length()) {
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                return 0L;
            }
            if (i16 != 0 || (i15 = i15 + 1) == str.length()) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$1("");
                return 0L;
            }
            i16 = i14;
        }
        int i22 = i;
        long jM1890plusLRDsOJo = Duration.m1890plusLRDsOJo(toDuration(jConvertDurationUnitToMilliseconds, DurationUnit.MILLISECONDS), toDuration(j2, DurationUnit.NANOSECONDS));
        return (i22 == 0 || jM1890plusLRDsOJo == Duration.INVALID) ? jM1890plusLRDsOJo : Duration.m1892unaryMinusUwyO8pc(jM1890plusLRDsOJo);
    }

    public static final Splitter parseIso$expect(String str, String str2, int i, Function1 function1) {
        char cCharAt = str.charAt(i);
        if (((Boolean) function1.invoke(Character.valueOf(cCharAt))).booleanValue()) {
            return null;
        }
        return parseIso$parseFailure(str, "Expected " + str2 + ", but got '" + cCharAt + "' at position " + i);
    }

    public static final Splitter parseIso$parseFailure(String str, String str2) {
        return new Splitter(str2 + " when parsing an Instant from \"" + truncateForErrorMessage(64, str) + '\"', str, (byte) 11);
    }

    public static final int parseIso$twoDigitNumber(int i, String str) {
        return (str.charAt(i + 1) - '0') + ((str.charAt(i) - '0') * 10);
    }

    public static final long saturatingFiniteDiff(long j, long j2) {
        long j3 = j - j2;
        long j4 = (j3 ^ j) & (~(j3 ^ j2));
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        if (j4 >= 0) {
            return toDuration(j3, durationUnit);
        }
        DurationUnit durationUnit2 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit2) >= 0) {
            return Duration.m1892unaryMinusUwyO8pc(infinityOfSign(j3));
        }
        long j5 = (j / 1000000) - (j2 / 1000000);
        long j6 = (j % 1000000) - (j2 % 1000000);
        Path.Companion companion = Duration.Companion;
        return Duration.m1890plusLRDsOJo(toDuration(j5, durationUnit2), toDuration(j6, durationUnit));
    }

    public static final long toDuration(long j, DurationUnit durationUnit) {
        TimeUnit timeUnit = durationUnit.timeUnit;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-jConvert) <= j && j <= jConvert) {
            long jConvert2 = timeUnit2.convert(j, timeUnit);
            Path.Companion companion = Duration.Companion;
            long j2 = jConvert2 << 1;
            int i = DurationJvmKt.$r8$clinit;
            return j2;
        }
        if (durationUnit.compareTo(DurationUnit.MILLISECONDS) < 0) {
            return durationOfMillis(UuidKt.coerceIn(TimeUnit.MILLISECONDS.convert(j, timeUnit), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j);
        if (j < -9223372036854775807L) {
            j = -9223372036854775807L;
        }
        return durationOfMillis(convertDurationUnitToMilliseconds(Math.abs(j), durationUnit) * jSignum);
    }

    public static final String truncateForErrorMessage(int i, String str) {
        if (str.length() <= i) {
            return str.toString();
        }
        return str.subSequence(0, i).toString() + "...";
    }

    public static final long toDuration(int i, DurationUnit durationUnit) {
        if (durationUnit.compareTo(DurationUnit.SECONDS) <= 0) {
            long jConvert = TimeUnit.NANOSECONDS.convert(i, durationUnit.timeUnit);
            Path.Companion companion = Duration.Companion;
            long j = jConvert << 1;
            int i2 = DurationJvmKt.$r8$clinit;
            return j;
        }
        return toDuration(i, durationUnit);
    }
}
