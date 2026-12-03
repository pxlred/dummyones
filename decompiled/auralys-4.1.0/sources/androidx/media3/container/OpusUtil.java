package androidx.media3.container;

import androidx.compose.ui.platform.WeakCache;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.Ac4Util$SyncFrameInfo;
import androidx.media3.extractor.wav.WavFormat;
import coil3.util.UtilsKt;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.google.common.collect.RegularImmutableList;
import com.google.common.math.DoubleMath;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import okhttp3.Dispatcher;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class OpusUtil {
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    public static final Object scratchEscapePositionsLock = new Object();
    public static int[] scratchEscapePositions = new int[10];

    public static ArrayList buildInitializationData(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int findNalUnit(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        UtilsKt.checkState(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            clearPrefixFlags(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            clearPrefixFlags(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            clearPrefixFlags(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    clearPrefixFlags(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static String getNalStructureMimeType(Format format) {
        String str = format.sampleMimeType;
        String str2 = format.codecs;
        if (Objects.equals(str, "video/dolby-vision") && str2 != null) {
            if (str2.startsWith("dva1") || str2.startsWith("dvav")) {
                return "video/avc";
            }
            if (str2.startsWith("dvh1") || str2.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return format.sampleMimeType;
    }

    public static long getPacketDurationUs(byte b, byte b2) {
        int i;
        int i2 = b & 255;
        int i3 = b & 3;
        if (i3 != 0) {
            i = 2;
            if (i3 != 1 && i3 != 2) {
                i = b2 & 63;
            }
        } else {
            i = 1;
        }
        int i4 = i2 >> 3;
        return i * (i4 >= 16 ? 2500 << r6 : i4 >= 12 ? 10000 << (i4 & 1) : (i4 & 3) == 3 ? 60000 : 10000 << r6);
    }

    public static boolean isDependedOn(byte[] bArr, int i, Format format) {
        int i2;
        if (Objects.equals(format.sampleMimeType, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) == 0 && ((i2 = b & 31) == 1 || i2 == 9 || i2 == 14)) {
                return false;
            }
        } else if (Objects.equals(format.sampleMimeType, "video/hevc")) {
            Ac4Util$SyncFrameInfo h265NalHeader = parseH265NalHeader(new WavFormat(bArr, 4, i + 4));
            int i3 = h265NalHeader.sampleRate;
            if (i3 == 35) {
                return false;
            }
            if (i3 <= 14 && i3 % 2 == 0 && h265NalHeader.sampleCount == format.maxSubLayers - 1) {
                return false;
            }
        }
        return true;
    }

    public static int numberOfBytesInNalUnitHeader(Format format) {
        String nalStructureMimeType = getNalStructureMimeType(format);
        if (Objects.equals(nalStructureMimeType, "video/avc")) {
            return 1;
        }
        return (Objects.equals(nalStructureMimeType, "video/hevc") || Objects.equals(nalStructureMimeType, "video/vvc")) ? 2 : 0;
    }

    public static Ac4Util$SyncFrameInfo parseH265NalHeader(WavFormat wavFormat) {
        wavFormat.skipBit();
        return new Ac4Util$SyncFrameInfo(wavFormat.readBits(6), wavFormat.readBits(6), wavFormat.readBits(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static NalUnitUtil$H265ProfileTierLevel parseH265ProfileTierLevel(WavFormat wavFormat, boolean z, int i, NalUnitUtil$H265ProfileTierLevel nalUnitUtil$H265ProfileTierLevel) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean bit;
        int bits;
        int i5;
        int[] iArr2 = new int[6];
        if (z) {
            int bits2 = wavFormat.readBits(2);
            bit = wavFormat.readBit();
            bits = wavFormat.readBits(5);
            i5 = 0;
            for (int i6 = 0; i6 < 32; i6++) {
                if (wavFormat.readBit()) {
                    i5 |= 1 << i6;
                }
            }
            for (int i7 = 0; i7 < 6; i7++) {
                iArr2[i7] = wavFormat.readBits(8);
            }
            i2 = bits2;
        } else {
            if (nalUnitUtil$H265ProfileTierLevel == null) {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
                int bits3 = wavFormat.readBits(8);
                int i8 = 0;
                for (int i9 = 0; i9 < i; i9++) {
                    if (wavFormat.readBit()) {
                        i8 += 88;
                    }
                    if (wavFormat.readBit()) {
                        i8 += 8;
                    }
                }
                wavFormat.skipBits(i8);
                if (i > 0) {
                    wavFormat.skipBits((8 - i) * 2);
                }
                return new NalUnitUtil$H265ProfileTierLevel(i2, z2, i3, i4, iArr, bits3);
            }
            int i10 = nalUnitUtil$H265ProfileTierLevel.generalProfileSpace;
            bit = nalUnitUtil$H265ProfileTierLevel.generalTierFlag;
            bits = nalUnitUtil$H265ProfileTierLevel.generalProfileIdc;
            i5 = nalUnitUtil$H265ProfileTierLevel.generalProfileCompatibilityFlags;
            iArr2 = nalUnitUtil$H265ProfileTierLevel.constraintBytes;
            i2 = i10;
        }
        iArr = iArr2;
        z2 = bit;
        i3 = bits;
        i4 = i5;
        int bits32 = wavFormat.readBits(8);
        int i82 = 0;
        while (i9 < i) {
        }
        wavFormat.skipBits(i82);
        if (i > 0) {
        }
        return new NalUnitUtil$H265ProfileTierLevel(i2, z2, i3, i4, iArr, bits32);
    }

    public static MimeTypes.Mp4aObjectType parseH265Sei3dRefDisplayInfo(byte[] bArr, int i, int i2) {
        byte b;
        int i3 = i + 2;
        do {
            i2--;
            b = bArr[i2];
            if (b != 0) {
                break;
            }
        } while (i2 > i3);
        if (b == 0 || i2 <= i3) {
            return null;
        }
        WavFormat wavFormat = new WavFormat(bArr, i3, i2 + 1);
        while (wavFormat.canReadBits(16)) {
            int bits = wavFormat.readBits(8);
            int i4 = 0;
            while (bits == 255) {
                i4 += 255;
                bits = wavFormat.readBits(8);
            }
            int i5 = i4 + bits;
            int bits2 = wavFormat.readBits(8);
            int i6 = 0;
            while (bits2 == 255) {
                i6 += 255;
                bits2 = wavFormat.readBits(8);
            }
            int i7 = i6 + bits2;
            if (i7 == 0 || !wavFormat.canReadBits(i7)) {
                return null;
            }
            if (i5 == 176) {
                int expGolombCodeNum = wavFormat.readExpGolombCodeNum();
                boolean bit = wavFormat.readBit();
                int expGolombCodeNum2 = bit ? wavFormat.readExpGolombCodeNum() : 0;
                int expGolombCodeNum3 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum4 = -1;
                for (int i8 = 0; i8 <= expGolombCodeNum3; i8++) {
                    expGolombCodeNum4 = wavFormat.readExpGolombCodeNum();
                    wavFormat.readExpGolombCodeNum();
                    int bits3 = wavFormat.readBits(6);
                    if (bits3 == 63) {
                        return null;
                    }
                    wavFormat.readBits(bits3 == 0 ? Math.max(0, expGolombCodeNum - 30) : Math.max(0, (bits3 + expGolombCodeNum) - 31));
                    if (bit) {
                        int bits4 = wavFormat.readBits(6);
                        if (bits4 == 63) {
                            return null;
                        }
                        wavFormat.readBits(bits4 == 0 ? Math.max(0, expGolombCodeNum2 - 30) : Math.max(0, (bits4 + expGolombCodeNum2) - 31));
                    }
                    if (wavFormat.readBit()) {
                        wavFormat.skipBits(10);
                    }
                }
                return new MimeTypes.Mp4aObjectType(expGolombCodeNum4);
            }
            wavFormat.skipBits(i7 * 8);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static NalUnitUtil$H265SpsData parseH265SpsNalUnit(byte[] bArr, int i, int i2, Dispatcher dispatcher) {
        int i3;
        int i4;
        int i5;
        int i6;
        int expGolombCodeNum;
        int i7;
        int expGolombCodeNum2;
        int i8;
        int i9;
        int iMax;
        NalUnitUtil$H265ProfileTierLevel nalUnitUtil$H265ProfileTierLevel;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iIsoColorPrimariesToColorSpace;
        int iIsoTransferCharacteristicsToColorTransfer;
        int i17;
        NalUnitUtil$H265VideoSignalInfosAndIndices nalUnitUtil$H265VideoSignalInfosAndIndices;
        int i18;
        int i19;
        int i20;
        WeakCache weakCache;
        Ac4Util$SyncFrameInfo h265NalHeader = parseH265NalHeader(new WavFormat(bArr, i, i2));
        WavFormat wavFormat = new WavFormat(bArr, i + 2, i2);
        int i21 = 4;
        wavFormat.skipBits(4);
        int bits = wavFormat.readBits(3);
        int i22 = h265NalHeader.frameSize;
        boolean z = i22 != 0 && bits == 7;
        if (dispatcher != null) {
            ImmutableList immutableList = (ImmutableList) dispatcher.executorServiceOrNull;
            i3 = !immutableList.isEmpty() ? ((NalUnitUtil$H265LayerInfo) immutableList.get(Math.min(i22, immutableList.size() - 1))).layerIdInVps : 0;
        }
        NalUnitUtil$H265ProfileTierLevel h265ProfileTierLevel = null;
        if (!z) {
            wavFormat.skipBit();
            h265ProfileTierLevel = parseH265ProfileTierLevel(wavFormat, true, bits, null);
        } else if (dispatcher != null) {
            NalUnitUtil$H265VideoSignalInfosAndIndices nalUnitUtil$H265VideoSignalInfosAndIndices2 = (NalUnitUtil$H265VideoSignalInfosAndIndices) dispatcher.readyAsyncCalls;
            int[] iArr = nalUnitUtil$H265VideoSignalInfosAndIndices2.indices;
            ImmutableList immutableList2 = nalUnitUtil$H265VideoSignalInfosAndIndices2.videoSignalInfos;
            int i23 = iArr[i3];
            if (immutableList2.size() > i23) {
                h265ProfileTierLevel = (NalUnitUtil$H265ProfileTierLevel) immutableList2.get(i23);
            }
        }
        wavFormat.readExpGolombCodeNum();
        if (z) {
            int bits2 = wavFormat.readBit() ? wavFormat.readBits(8) : -1;
            if (dispatcher == null || (weakCache = (WeakCache) dispatcher.runningAsyncCalls) == null) {
                expGolombCodeNum = 0;
                expGolombCodeNum2 = 0;
                i7 = 0;
                i9 = 0;
                i6 = 0;
                i8 = 0;
            } else {
                ImmutableList immutableList3 = (ImmutableList) weakCache.values;
                if (bits2 == -1) {
                    bits2 = ((int[]) weakCache.referenceQueue)[i3];
                }
                if (bits2 != -1 && immutableList3.size() > bits2) {
                    NalUnitUtil$H265RepFormat nalUnitUtil$H265RepFormat = (NalUnitUtil$H265RepFormat) immutableList3.get(bits2);
                    int i24 = nalUnitUtil$H265RepFormat.chromaFormatIdc;
                    i7 = nalUnitUtil$H265RepFormat.width;
                    int i25 = nalUnitUtil$H265RepFormat.height;
                    expGolombCodeNum = nalUnitUtil$H265RepFormat.bitDepthLumaMinus8;
                    expGolombCodeNum2 = nalUnitUtil$H265RepFormat.bitDepthChromaMinus8;
                    i6 = i25;
                    i8 = i6;
                    i9 = i7;
                }
            }
        } else {
            int expGolombCodeNum3 = wavFormat.readExpGolombCodeNum();
            if (expGolombCodeNum3 == 3) {
                wavFormat.skipBit();
            }
            int expGolombCodeNum4 = wavFormat.readExpGolombCodeNum();
            int expGolombCodeNum5 = wavFormat.readExpGolombCodeNum();
            if (wavFormat.readBit()) {
                int expGolombCodeNum6 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum7 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum8 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum9 = wavFormat.readExpGolombCodeNum();
                i4 = expGolombCodeNum4 - ((expGolombCodeNum6 + expGolombCodeNum7) * ((expGolombCodeNum3 == 1 || expGolombCodeNum3 == 2) ? 2 : 1));
                i5 = expGolombCodeNum5 - ((expGolombCodeNum8 + expGolombCodeNum9) * (expGolombCodeNum3 == 1 ? 2 : 1));
            } else {
                i4 = expGolombCodeNum4;
                i5 = expGolombCodeNum5;
            }
            i6 = i5;
            expGolombCodeNum = wavFormat.readExpGolombCodeNum();
            i7 = i4;
            expGolombCodeNum2 = wavFormat.readExpGolombCodeNum();
            i8 = expGolombCodeNum5;
            i9 = expGolombCodeNum4;
        }
        int expGolombCodeNum10 = wavFormat.readExpGolombCodeNum();
        if (z) {
            iMax = -1;
        } else {
            iMax = -1;
            for (int i26 = wavFormat.readBit() ? 0 : bits; i26 <= bits; i26++) {
                wavFormat.readExpGolombCodeNum();
                iMax = Math.max(wavFormat.readExpGolombCodeNum(), iMax);
                wavFormat.readExpGolombCodeNum();
            }
        }
        wavFormat.readExpGolombCodeNum();
        wavFormat.readExpGolombCodeNum();
        wavFormat.readExpGolombCodeNum();
        wavFormat.readExpGolombCodeNum();
        wavFormat.readExpGolombCodeNum();
        wavFormat.readExpGolombCodeNum();
        if (wavFormat.readBit()) {
            int i27 = 6;
            if (z ? wavFormat.readBit() : false) {
                wavFormat.skipBits(6);
            } else if (wavFormat.readBit()) {
                int i28 = 0;
                while (i28 < i21) {
                    int i29 = 0;
                    while (i29 < i27) {
                        if (wavFormat.readBit()) {
                            int iMin = Math.min(64, 1 << ((i28 << 1) + 4));
                            if (i28 > 1) {
                                wavFormat.readSignedExpGolombCodedInt();
                            }
                            for (int i30 = 0; i30 < iMin; i30++) {
                                wavFormat.readSignedExpGolombCodedInt();
                            }
                        } else {
                            wavFormat.readExpGolombCodeNum();
                        }
                        i29 += i28 == 3 ? 3 : 1;
                        i27 = 6;
                    }
                    i28++;
                    i21 = 4;
                    i27 = 6;
                }
            }
        }
        wavFormat.skipBits(2);
        if (wavFormat.readBit()) {
            wavFormat.skipBits(8);
            wavFormat.readExpGolombCodeNum();
            wavFormat.readExpGolombCodeNum();
            wavFormat.skipBit();
        }
        int expGolombCodeNum11 = wavFormat.readExpGolombCodeNum();
        int[] iArr2 = new int[0];
        int[] iArrCopyOf = new int[0];
        int i31 = 0;
        int expGolombCodeNum12 = -1;
        int i32 = -1;
        while (i31 < expGolombCodeNum11) {
            if (i31 == 0 || !wavFormat.readBit()) {
                i18 = expGolombCodeNum11;
                i19 = i3;
                i20 = i31;
                int expGolombCodeNum13 = wavFormat.readExpGolombCodeNum();
                expGolombCodeNum12 = wavFormat.readExpGolombCodeNum();
                int[] iArr3 = new int[expGolombCodeNum13];
                int i33 = 0;
                while (i33 < expGolombCodeNum13) {
                    iArr3[i33] = (i33 > 0 ? iArr3[i33 - 1] : 0) - (wavFormat.readExpGolombCodeNum() + 1);
                    wavFormat.skipBit();
                    i33++;
                }
                int[] iArr4 = new int[expGolombCodeNum12];
                int i34 = 0;
                while (i34 < expGolombCodeNum12) {
                    iArr4[i34] = wavFormat.readExpGolombCodeNum() + 1 + (i34 > 0 ? iArr4[i34 - 1] : 0);
                    wavFormat.skipBit();
                    i34++;
                }
                i32 = expGolombCodeNum13;
                iArr2 = iArr3;
                iArrCopyOf = iArr4;
            } else {
                i18 = expGolombCodeNum11;
                int i35 = i32 + expGolombCodeNum12;
                int expGolombCodeNum14 = (1 - ((wavFormat.readBit() ? 1 : 0) * 2)) * (wavFormat.readExpGolombCodeNum() + 1);
                i19 = i3;
                int i36 = i35 + 1;
                i20 = i31;
                boolean[] zArr = new boolean[i36];
                for (int i37 = 0; i37 <= i35; i37++) {
                    if (wavFormat.readBit()) {
                        zArr[i37] = true;
                    } else {
                        zArr[i37] = wavFormat.readBit();
                    }
                }
                int[] iArr5 = new int[i36];
                int[] iArr6 = new int[i36];
                int i38 = 0;
                for (int i39 = expGolombCodeNum12 - 1; i39 >= 0; i39--) {
                    int i40 = iArrCopyOf[i39] + expGolombCodeNum14;
                    if (i40 < 0 && zArr[i32 + i39]) {
                        iArr5[i38] = i40;
                        i38++;
                    }
                }
                if (expGolombCodeNum14 < 0 && zArr[i35]) {
                    iArr5[i38] = expGolombCodeNum14;
                    i38++;
                }
                int i41 = i38;
                int[] iArr7 = iArr2;
                for (int i42 = 0; i42 < i32; i42++) {
                    int i43 = iArr7[i42] + expGolombCodeNum14;
                    if (i43 < 0 && zArr[i42]) {
                        iArr5[i41] = i43;
                        i41++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr5, i41);
                int i44 = 0;
                for (int i45 = i32 - 1; i45 >= 0; i45--) {
                    int i46 = iArr7[i45] + expGolombCodeNum14;
                    if (i46 > 0 && zArr[i45]) {
                        iArr6[i44] = i46;
                        i44++;
                    }
                }
                if (expGolombCodeNum14 > 0 && zArr[i35]) {
                    iArr6[i44] = expGolombCodeNum14;
                    i44++;
                }
                int i47 = i41;
                int i48 = i44;
                for (int i49 = 0; i49 < expGolombCodeNum12; i49++) {
                    int i50 = iArrCopyOf[i49] + expGolombCodeNum14;
                    if (i50 > 0 && zArr[i32 + i49]) {
                        iArr6[i48] = i50;
                        i48++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr6, i48);
                expGolombCodeNum12 = i48;
                i32 = i47;
                iArr2 = iArrCopyOf2;
            }
            i31 = i20 + 1;
            expGolombCodeNum11 = i18;
            i3 = i19;
        }
        int i51 = i3;
        if (wavFormat.readBit()) {
            int expGolombCodeNum15 = wavFormat.readExpGolombCodeNum();
            for (int i52 = 0; i52 < expGolombCodeNum15; i52++) {
                wavFormat.skipBits(expGolombCodeNum10 + 5);
            }
        }
        wavFormat.skipBits(2);
        float f = 1.0f;
        if (wavFormat.readBit()) {
            if (wavFormat.readBit()) {
                int bits3 = wavFormat.readBits(8);
                if (bits3 == 255) {
                    int bits4 = wavFormat.readBits(16);
                    int bits5 = wavFormat.readBits(16);
                    if (bits4 != 0 && bits5 != 0) {
                        f = bits4 / bits5;
                    }
                } else if (bits3 < 17) {
                    f = ASPECT_RATIO_IDC_VALUES[bits3];
                } else {
                    Format$$ExternalSyntheticOutline0.m(bits3, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                }
            }
            if (wavFormat.readBit()) {
                wavFormat.skipBit();
            }
            if (wavFormat.readBit()) {
                wavFormat.skipBits(3);
                i17 = wavFormat.readBit() ? 1 : 2;
                if (wavFormat.readBit()) {
                    int bits6 = wavFormat.readBits(8);
                    int bits7 = wavFormat.readBits(8);
                    wavFormat.skipBits(8);
                    iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(bits6);
                    iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits7);
                } else {
                    iIsoColorPrimariesToColorSpace = -1;
                    iIsoTransferCharacteristicsToColorTransfer = -1;
                }
            } else if (dispatcher == null || (nalUnitUtil$H265VideoSignalInfosAndIndices = (NalUnitUtil$H265VideoSignalInfosAndIndices) dispatcher.runningSyncCalls) == null) {
                iIsoColorPrimariesToColorSpace = -1;
                iIsoTransferCharacteristicsToColorTransfer = -1;
                i17 = -1;
            } else {
                ImmutableList immutableList4 = nalUnitUtil$H265VideoSignalInfosAndIndices.videoSignalInfos;
                int i53 = nalUnitUtil$H265VideoSignalInfosAndIndices.indices[i51];
                if (immutableList4.size() > i53) {
                    NalUnitUtil$H265VideoSignalInfo nalUnitUtil$H265VideoSignalInfo = (NalUnitUtil$H265VideoSignalInfo) immutableList4.get(i53);
                    int i54 = nalUnitUtil$H265VideoSignalInfo.colorSpace;
                    int i55 = nalUnitUtil$H265VideoSignalInfo.colorRange;
                    iIsoTransferCharacteristicsToColorTransfer = nalUnitUtil$H265VideoSignalInfo.colorTransfer;
                    iIsoColorPrimariesToColorSpace = i54;
                    i17 = i55;
                }
            }
            if (wavFormat.readBit()) {
                wavFormat.readExpGolombCodeNum();
                wavFormat.readExpGolombCodeNum();
            }
            wavFormat.skipBit();
            if (wavFormat.readBit()) {
                i6 *= 2;
            }
            i14 = iIsoColorPrimariesToColorSpace;
            i16 = iIsoTransferCharacteristicsToColorTransfer;
            i15 = i17;
            nalUnitUtil$H265ProfileTierLevel = h265ProfileTierLevel;
            i10 = expGolombCodeNum;
            i11 = i7;
            i12 = i9;
            i13 = i8;
        } else {
            nalUnitUtil$H265ProfileTierLevel = h265ProfileTierLevel;
            i10 = expGolombCodeNum;
            i11 = i7;
            i12 = i9;
            i13 = i8;
            i14 = -1;
            i15 = -1;
            i16 = -1;
        }
        return new NalUnitUtil$H265SpsData(bits, nalUnitUtil$H265ProfileTierLevel, i10, expGolombCodeNum2, i11, i6, i12, i13, f, iMax, i14, i15, i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dispatcher parseH265VpsNalUnit(byte[] bArr, int i, int i2) {
        int[] iArr;
        int[] iArr2;
        NalUnitUtil$H265VideoSignalInfosAndIndices nalUnitUtil$H265VideoSignalInfosAndIndices;
        int bits;
        int bits2;
        int bits3;
        RegularImmutableList regularImmutableList;
        boolean[][] zArr;
        int i3;
        boolean[][] zArr2;
        int[] iArr3;
        int[] iArr4;
        int i4;
        int i5;
        boolean bit;
        int i6;
        int i7;
        int i8;
        boolean bit2;
        int i9;
        int expGolombCodeNum;
        boolean z;
        boolean z2;
        WavFormat wavFormat = new WavFormat(bArr, i, i2);
        parseH265NalHeader(wavFormat);
        wavFormat.skipBits(4);
        boolean bit3 = wavFormat.readBit();
        boolean bit4 = wavFormat.readBit();
        int bits4 = wavFormat.readBits(6);
        int i10 = bits4 + 1;
        int bits5 = wavFormat.readBits(3);
        wavFormat.skipBits(17);
        NalUnitUtil$H265ProfileTierLevel h265ProfileTierLevel = parseH265ProfileTierLevel(wavFormat, true, bits5, null);
        for (int i11 = wavFormat.readBit() ? 0 : bits5; i11 <= bits5; i11++) {
            wavFormat.readExpGolombCodeNum();
            wavFormat.readExpGolombCodeNum();
            wavFormat.readExpGolombCodeNum();
        }
        int bits6 = wavFormat.readBits(6);
        int expGolombCodeNum2 = wavFormat.readExpGolombCodeNum() + 1;
        int i12 = 6;
        NalUnitUtil$H265VideoSignalInfosAndIndices nalUnitUtil$H265VideoSignalInfosAndIndices2 = new NalUnitUtil$H265VideoSignalInfosAndIndices(ImmutableList.of((Object) h265ProfileTierLevel), new int[1], (byte) 1);
        boolean z3 = i10 >= 2 && expGolombCodeNum2 >= 2;
        boolean z4 = bit3 && bit4;
        int i13 = bits6 + 1;
        boolean z5 = i13 >= i10;
        if (!z3 || !z4 || !z5) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, expGolombCodeNum2, i13);
        int i14 = 1;
        int[] iArr6 = new int[expGolombCodeNum2];
        int[] iArr7 = new int[expGolombCodeNum2];
        iArr5[0][0] = 0;
        iArr6[0] = 1;
        iArr7[0] = 0;
        for (int i15 = 1; i15 < expGolombCodeNum2; i15++) {
            int i16 = 0;
            for (int i17 = 0; i17 <= bits6; i17++) {
                if (wavFormat.readBit()) {
                    iArr5[i15][i16] = i17;
                    iArr7[i15] = i17;
                    i16++;
                }
                iArr6[i15] = i16;
            }
        }
        if (wavFormat.readBit()) {
            wavFormat.skipBits(64);
            if (wavFormat.readBit()) {
                wavFormat.readExpGolombCodeNum();
            }
            int expGolombCodeNum3 = wavFormat.readExpGolombCodeNum();
            int i18 = 0;
            while (i18 < expGolombCodeNum3) {
                wavFormat.readExpGolombCodeNum();
                if (i18 == 0 || wavFormat.readBit()) {
                    boolean bit5 = wavFormat.readBit();
                    boolean bit6 = wavFormat.readBit();
                    z2 = bit5;
                    z = bit6;
                    if (bit5 || bit6) {
                        bit = wavFormat.readBit();
                        if (bit) {
                            wavFormat.skipBits(19);
                        }
                        wavFormat.skipBits(8);
                        if (bit) {
                            wavFormat.skipBits(4);
                        }
                        wavFormat.skipBits(15);
                        i7 = bit5;
                        i6 = bit6;
                    }
                    i8 = 0;
                    while (i8 <= bits5) {
                        boolean bit7 = wavFormat.readBit();
                        if (!bit7) {
                            bit7 = wavFormat.readBit();
                        }
                        if (bit7) {
                            wavFormat.readExpGolombCodeNum();
                            bit2 = false;
                        } else {
                            bit2 = wavFormat.readBit();
                        }
                        if (bit2) {
                            i9 = i18;
                            expGolombCodeNum = 0;
                        } else {
                            i9 = i18;
                            expGolombCodeNum = wavFormat.readExpGolombCodeNum();
                        }
                        int[][] iArr8 = iArr5;
                        int i19 = i7 + i6;
                        int[] iArr9 = iArr7;
                        int i20 = 0;
                        while (i20 < i19) {
                            int i21 = i19;
                            for (int i22 = 0; i22 <= expGolombCodeNum; i22++) {
                                wavFormat.readExpGolombCodeNum();
                                wavFormat.readExpGolombCodeNum();
                                if (bit) {
                                    wavFormat.readExpGolombCodeNum();
                                    wavFormat.readExpGolombCodeNum();
                                }
                                wavFormat.skipBit();
                            }
                            i20++;
                            i19 = i21;
                        }
                        i8++;
                        i18 = i9;
                        iArr5 = iArr8;
                        iArr7 = iArr9;
                    }
                    i18++;
                } else {
                    z2 = false;
                    z = false;
                }
                bit = false;
                i7 = z2;
                i6 = z;
                i8 = 0;
                while (i8 <= bits5) {
                }
                i18++;
            }
        }
        int[][] iArr10 = iArr5;
        int[] iArr11 = iArr7;
        if (!wavFormat.readBit()) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int i23 = wavFormat.bitsPerSample;
        if (i23 > 0) {
            wavFormat.skipBits(8 - i23);
        }
        NalUnitUtil$H265ProfileTierLevel h265ProfileTierLevel2 = parseH265ProfileTierLevel(wavFormat, false, bits5, h265ProfileTierLevel);
        boolean bit8 = wavFormat.readBit();
        boolean[] zArr3 = new boolean[16];
        int i24 = 0;
        for (int i25 = 0; i25 < 16; i25++) {
            boolean bit9 = wavFormat.readBit();
            zArr3[i25] = bit9;
            if (bit9) {
                i24++;
            }
        }
        if (i24 == 0 || !zArr3[1]) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int[] iArr12 = new int[i24];
        for (int i26 = 0; i26 < i24 - (bit8 ? 1 : 0); i26++) {
            iArr12[i26] = wavFormat.readBits(3);
        }
        int[] iArr13 = new int[i24 + 1];
        if (bit8) {
            int i27 = 1;
            while (i27 < i24) {
                int[] iArr14 = iArr13;
                for (int i28 = 0; i28 < i27; i28++) {
                    iArr14[i27] = iArr12[i28] + 1 + iArr14[i27];
                }
                i27++;
                iArr13 = iArr14;
            }
            iArr = iArr13;
            iArr[i24] = 6;
        } else {
            iArr = iArr13;
        }
        int[][] iArr15 = (int[][]) Array.newInstance((Class<?>) cls, i10, i24);
        int[] iArr16 = new int[i10];
        iArr16[0] = 0;
        boolean bit10 = wavFormat.readBit();
        int i29 = 1;
        while (i29 < i10) {
            if (bit10) {
                i5 = i29;
                iArr16[i5] = wavFormat.readBits(i12);
            } else {
                i5 = i29;
                iArr16[i5] = i5;
            }
            if (bit8) {
                for (int i30 = 0; i30 < i24; i30++) {
                    iArr15[i5][i30] = (iArr16[i5] & ((1 << iArr[r31]) - 1)) >> iArr[i30];
                }
            } else {
                int i31 = 0;
                while (i31 < i24) {
                    int i32 = i31;
                    iArr15[i5][i32] = wavFormat.readBits(iArr12[i31] + 1);
                    i31 = i32 + 1;
                }
            }
            i29 = i5 + 1;
            i12 = 6;
        }
        int[] iArr17 = new int[i13];
        int i33 = 1;
        int i34 = 0;
        while (i34 < i10) {
            iArr17[iArr16[i34]] = -1;
            int[] iArr18 = iArr17;
            int i35 = 0;
            int i36 = 0;
            while (i35 < 16) {
                if (zArr3[i35]) {
                    if (i35 == i14) {
                        iArr18[iArr16[i34]] = iArr15[i34][i36];
                    }
                    i36++;
                }
                i35++;
                i14 = 1;
            }
            if (i34 > 0) {
                int i37 = 0;
                while (true) {
                    if (i37 >= i34) {
                        i33++;
                        break;
                    }
                    int i38 = i37;
                    if (iArr18[iArr16[i34]] == iArr18[iArr16[i37]]) {
                        break;
                    }
                    i37 = i38 + 1;
                }
            }
            i34++;
            iArr17 = iArr18;
            i14 = 1;
        }
        int[] iArr19 = iArr17;
        int bits7 = wavFormat.readBits(4);
        if (i33 < 2 || bits7 == 0) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int[] iArr20 = new int[i33];
        for (int i39 = 0; i39 < i33; i39++) {
            iArr20[i39] = wavFormat.readBits(bits7);
        }
        int[] iArr21 = new int[i13];
        for (int i40 = 0; i40 < i10; i40++) {
            iArr21[Math.min(iArr16[i40], bits6)] = i40;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int i41 = 0;
        while (i41 <= bits6) {
            int[] iArr22 = iArr21;
            int i42 = i33;
            int iMin = Math.min(iArr19[i41], i42 - 1);
            builder.add((Object) new NalUnitUtil$H265LayerInfo(iArr22[i41], iMin >= 0 ? iArr20[iMin] : -1));
            i41++;
            iArr21 = iArr22;
            iArr16 = iArr16;
            i33 = i42;
        }
        int[] iArr23 = iArr16;
        RegularImmutableList regularImmutableListBuild = builder.build();
        if (((NalUnitUtil$H265LayerInfo) regularImmutableListBuild.get(0)).viewId == -1) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int i43 = 1;
        while (true) {
            if (i43 > bits6) {
                i43 = -1;
                break;
            }
            if (((NalUnitUtil$H265LayerInfo) regularImmutableListBuild.get(i43)).viewId != -1) {
                break;
            }
            i43++;
        }
        if (i43 == -1) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i10, i10);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i10, i10);
        for (int i44 = 1; i44 < i10; i44++) {
            for (int i45 = 0; i45 < i44; i45++) {
                boolean[] zArr6 = zArr4[i44];
                boolean[] zArr7 = zArr5[i44];
                boolean bit11 = wavFormat.readBit();
                zArr7[i45] = bit11;
                zArr6[i45] = bit11;
            }
        }
        for (int i46 = 1; i46 < i10; i46++) {
            int i47 = 0;
            while (i47 < bits4) {
                boolean[][] zArr8 = zArr4;
                int i48 = 0;
                while (true) {
                    if (i48 < i46) {
                        boolean[] zArr9 = zArr5[i46];
                        if (zArr9[i48] && zArr5[i48][i47]) {
                            zArr9[i47] = true;
                            break;
                        }
                        i48++;
                    }
                }
                i47++;
                zArr4 = zArr8;
            }
        }
        boolean[][] zArr10 = zArr4;
        int[] iArr24 = new int[i13];
        for (int i49 = 0; i49 < i10; i49++) {
            int i50 = 0;
            for (int i51 = 0; i51 < i49; i51++) {
                i50 += zArr10[i49][i51] ? 1 : 0;
            }
            iArr24[iArr23[i49]] = i50;
        }
        int i52 = 0;
        for (int i53 = 0; i53 < i10; i53++) {
            if (iArr24[iArr23[i53]] == 0) {
                i52++;
            }
        }
        if (i52 > 1) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int[] iArr25 = new int[i10];
        int[] iArr26 = new int[expGolombCodeNum2];
        if (wavFormat.readBit()) {
            iArr2 = iArr24;
            int i54 = 0;
            while (i54 < i10) {
                int i55 = i54;
                iArr25[i55] = wavFormat.readBits(3);
                i54 = i55 + 1;
            }
        } else {
            iArr2 = iArr24;
            Arrays.fill(iArr25, 0, i10, bits5);
        }
        int i56 = 0;
        while (i56 < expGolombCodeNum2) {
            int i57 = i56;
            boolean[][] zArr11 = zArr5;
            int[] iArr27 = iArr25;
            int iMax = 0;
            for (int i58 = 0; i58 < iArr6[i57]; i58++) {
                iMax = Math.max(iMax, iArr27[((NalUnitUtil$H265LayerInfo) regularImmutableListBuild.get(iArr10[i57][i58])).layerIdInVps]);
            }
            iArr26[i57] = iMax + 1;
            i56 = i57 + 1;
            zArr5 = zArr11;
            iArr25 = iArr27;
        }
        boolean[][] zArr12 = zArr5;
        if (wavFormat.readBit()) {
            int i59 = 0;
            while (i59 < bits4) {
                int i60 = i59 + 1;
                int i61 = i60;
                while (i61 < i10) {
                    if (zArr10[i61][i59]) {
                        i4 = bits4;
                        wavFormat.skipBits(3);
                    } else {
                        i4 = bits4;
                    }
                    i61++;
                    bits4 = i4;
                }
                i59 = i60;
            }
        }
        wavFormat.skipBit();
        int expGolombCodeNum4 = wavFormat.readExpGolombCodeNum() + 1;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        builder2.add((Object) h265ProfileTierLevel);
        if (expGolombCodeNum4 > 1) {
            builder2.add((Object) h265ProfileTierLevel2);
            for (int i62 = 2; i62 < expGolombCodeNum4; i62++) {
                h265ProfileTierLevel2 = parseH265ProfileTierLevel(wavFormat, wavFormat.readBit(), bits5, h265ProfileTierLevel2);
                builder2.add((Object) h265ProfileTierLevel2);
            }
        }
        RegularImmutableList regularImmutableListBuild2 = builder2.build();
        int expGolombCodeNum5 = wavFormat.readExpGolombCodeNum() + expGolombCodeNum2;
        if (expGolombCodeNum5 > expGolombCodeNum2) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int bits8 = wavFormat.readBits(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, expGolombCodeNum5, i13);
        int[] iArr28 = new int[expGolombCodeNum5];
        int i63 = 0;
        int[] iArr29 = new int[expGolombCodeNum5];
        int i64 = 0;
        while (i64 < expGolombCodeNum2) {
            iArr28[i64] = i63;
            iArr29[i64] = iArr11[i64];
            if (bits8 == 0) {
                i3 = i64;
                zArr2 = zArr13;
                iArr3 = iArr28;
                iArr4 = iArr26;
                Arrays.fill(zArr13[i3], i63, iArr6[i3], true);
                iArr3[i3] = iArr6[i3];
            } else {
                i3 = i64;
                zArr2 = zArr13;
                iArr3 = iArr28;
                iArr4 = iArr26;
                if (bits8 == 1) {
                    int i65 = iArr11[i3];
                    for (int i66 = 0; i66 < iArr6[i3]; i66++) {
                        zArr2[i3][i66] = iArr10[i3][i66] == i65;
                    }
                    iArr3[i3] = 1;
                } else {
                    i63 = 0;
                    zArr2[0][0] = true;
                    iArr3[0] = 1;
                    i64 = i3 + 1;
                    zArr13 = zArr2;
                    iArr28 = iArr3;
                    iArr26 = iArr4;
                }
            }
            i63 = 0;
            i64 = i3 + 1;
            zArr13 = zArr2;
            iArr28 = iArr3;
            iArr26 = iArr4;
        }
        boolean[][] zArr14 = zArr13;
        int[] iArr30 = iArr28;
        int[] iArr31 = iArr26;
        int[] iArr32 = new int[i13];
        int i67 = 2;
        int[] iArr33 = new int[2];
        iArr33[1] = i13;
        iArr33[i63] = expGolombCodeNum5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr33);
        int i68 = 1;
        int i69 = 0;
        while (i68 < expGolombCodeNum5) {
            if (bits8 == i67) {
                for (int i70 = 0; i70 < iArr6[i68]; i70++) {
                    zArr14[i68][i70] = wavFormat.readBit();
                    int i71 = iArr30[i68];
                    boolean z6 = zArr14[i68][i70];
                    iArr30[i68] = i71 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr29[i68] = iArr10[i68][i70];
                    }
                }
            }
            if (i69 == 0 && iArr10[i68][0] == 0 && zArr14[i68][0]) {
                for (int i72 = 1; i72 < iArr6[i68]; i72++) {
                    if (iArr10[i68][i72] == i43 && zArr14[i68][i43]) {
                        i69 = i68;
                    }
                }
            }
            int i73 = 0;
            while (i73 < iArr6[i68]) {
                if (expGolombCodeNum4 > 1) {
                    zArr15[i68][i73] = zArr14[i68][i73];
                    regularImmutableList = regularImmutableListBuild2;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iLog2 = DoubleMath.log2(expGolombCodeNum4);
                    if (!zArr[i68][i73]) {
                        int i74 = ((NalUnitUtil$H265LayerInfo) regularImmutableListBuild.get(iArr10[i68][i73])).layerIdInVps;
                        int i75 = 0;
                        while (true) {
                            if (i75 >= i73) {
                                break;
                            }
                            int i76 = i75;
                            if (zArr12[i74][((NalUnitUtil$H265LayerInfo) regularImmutableListBuild.get(iArr10[i68][i76])).layerIdInVps]) {
                                zArr[i68][i73] = true;
                                break;
                            }
                            i75 = i76 + 1;
                        }
                    }
                    if (zArr[i68][i73]) {
                        if (i69 <= 0 || i68 != i69) {
                            wavFormat.skipBits(iLog2);
                        } else {
                            iArr32[i73] = wavFormat.readBits(iLog2);
                        }
                    }
                } else {
                    regularImmutableList = regularImmutableListBuild2;
                    zArr = zArr15;
                }
                i73++;
                regularImmutableListBuild2 = regularImmutableList;
                zArr15 = zArr;
            }
            RegularImmutableList regularImmutableList2 = regularImmutableListBuild2;
            boolean[][] zArr16 = zArr15;
            if (iArr30[i68] == 1 && iArr2[iArr29[i68]] > 0) {
                wavFormat.skipBit();
            }
            i68++;
            regularImmutableListBuild2 = regularImmutableList2;
            zArr15 = zArr16;
            i67 = 2;
        }
        RegularImmutableList regularImmutableList3 = regularImmutableListBuild2;
        boolean[][] zArr17 = zArr15;
        if (i69 == 0) {
            return new Dispatcher((RegularImmutableList) null, nalUnitUtil$H265VideoSignalInfosAndIndices2, (WeakCache) null, (NalUnitUtil$H265VideoSignalInfosAndIndices) null);
        }
        int expGolombCodeNum6 = wavFormat.readExpGolombCodeNum();
        int i77 = expGolombCodeNum6 + 1;
        Maps.checkNonnegative(i77, "expectedSize");
        Maps.checkNonnegative(i77, "initialCapacity");
        int[] iArr34 = new int[i10];
        Object[] objArrCopyOf = new Object[i77];
        int i78 = 0;
        int i79 = 0;
        boolean z7 = false;
        while (i78 < i77) {
            int i80 = i78;
            int bits9 = wavFormat.readBits(16);
            int bits10 = wavFormat.readBits(16);
            boolean z8 = z7;
            if (wavFormat.readBit()) {
                bits = wavFormat.readBits(2);
                if (bits == 3) {
                    wavFormat.skipBit();
                }
                bits2 = wavFormat.readBits(4);
                bits3 = wavFormat.readBits(4);
            } else {
                bits = 0;
                bits2 = 0;
                bits3 = 0;
            }
            if (wavFormat.readBit()) {
                int expGolombCodeNum7 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum8 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum9 = wavFormat.readExpGolombCodeNum();
                int expGolombCodeNum10 = wavFormat.readExpGolombCodeNum();
                bits9 -= (expGolombCodeNum7 + expGolombCodeNum8) * ((bits == 1 || bits == 2) ? 2 : 1);
                bits10 -= (expGolombCodeNum9 + expGolombCodeNum10) * (bits == 1 ? 2 : 1);
            }
            NalUnitUtil$H265RepFormat nalUnitUtil$H265RepFormat = new NalUnitUtil$H265RepFormat(bits, bits2, bits3, bits9, bits10);
            int iExpandedCapacity = ImmutableCollection.Builder.expandedCapacity(objArrCopyOf.length, i79 + 1);
            if (iExpandedCapacity > objArrCopyOf.length || z8) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                z7 = false;
            } else {
                z7 = z8;
            }
            objArrCopyOf[i79] = nalUnitUtil$H265RepFormat;
            i79++;
            i78 = i80 + 1;
        }
        if (i77 <= 1 || !wavFormat.readBit()) {
            for (int i81 = 1; i81 < i10; i81++) {
                iArr34[i81] = Math.min(i81, expGolombCodeNum6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iLog22 = DoubleMath.log2(i77);
            for (int i82 = 1; i82 < i10; i82++) {
                iArr34[i82] = wavFormat.readBits(iLog22);
            }
        }
        WeakCache weakCache = new WeakCache(ImmutableList.asImmutableList(i79, objArrCopyOf), iArr34);
        wavFormat.skipBits(2);
        for (int i83 = 1; i83 < i10; i83++) {
            if (iArr2[iArr23[i83]] == 0) {
                wavFormat.skipBit();
            }
        }
        for (int i84 = 1; i84 < expGolombCodeNum5; i84++) {
            boolean bit12 = wavFormat.readBit();
            int i85 = 0;
            while (i85 < iArr31[i84]) {
                if ((i85 <= 0 || !bit12) ? i85 == 0 : wavFormat.readBit()) {
                    for (int i86 = 0; i86 < iArr6[i84]; i86++) {
                        if (zArr17[i84][i86]) {
                            wavFormat.readExpGolombCodeNum();
                        }
                    }
                    wavFormat.readExpGolombCodeNum();
                    wavFormat.readExpGolombCodeNum();
                }
                i85++;
            }
        }
        int expGolombCodeNum11 = wavFormat.readExpGolombCodeNum() + 2;
        if (wavFormat.readBit()) {
            wavFormat.skipBits(expGolombCodeNum11);
        } else {
            for (int i87 = 1; i87 < i10; i87++) {
                for (int i88 = 0; i88 < i87; i88++) {
                    if (zArr10[i87][i88]) {
                        wavFormat.skipBits(expGolombCodeNum11);
                    }
                }
            }
        }
        int expGolombCodeNum12 = wavFormat.readExpGolombCodeNum();
        for (int i89 = 1; i89 <= expGolombCodeNum12; i89++) {
            wavFormat.skipBits(8);
        }
        if (wavFormat.readBit()) {
            int i90 = wavFormat.bitsPerSample;
            if (i90 > 0) {
                wavFormat.skipBits(8 - i90);
            }
            if (!wavFormat.readBit() ? wavFormat.readBit() : true) {
                wavFormat.skipBit();
            }
            boolean bit13 = wavFormat.readBit();
            boolean bit14 = wavFormat.readBit();
            if (bit13 || bit14) {
                for (int i91 = 0; i91 < expGolombCodeNum2; i91++) {
                    for (int i92 = 0; i92 < iArr31[i91]; i92++) {
                        boolean bit15 = bit13 ? wavFormat.readBit() : false;
                        boolean bit16 = bit14 ? wavFormat.readBit() : false;
                        if (bit15) {
                            wavFormat.skipBits(32);
                        }
                        if (bit16) {
                            wavFormat.skipBits(18);
                        }
                    }
                }
            }
            boolean bit17 = wavFormat.readBit();
            int bits11 = bit17 ? wavFormat.readBits(4) + 1 : i10;
            Maps.checkNonnegative(bits11, "expectedSize");
            Maps.checkNonnegative(bits11, "initialCapacity");
            int[] iArr35 = new int[i10];
            Object[] objArrCopyOf2 = new Object[bits11];
            int i93 = 0;
            int i94 = 0;
            boolean z9 = false;
            while (i93 < bits11) {
                wavFormat.skipBits(3);
                int i95 = wavFormat.readBit() ? 1 : 2;
                int iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(wavFormat.readBits(8));
                boolean z10 = bit17;
                int iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(wavFormat.readBits(8));
                wavFormat.skipBits(8);
                NalUnitUtil$H265VideoSignalInfo nalUnitUtil$H265VideoSignalInfo = new NalUnitUtil$H265VideoSignalInfo(iIsoColorPrimariesToColorSpace, i95, iIsoTransferCharacteristicsToColorTransfer);
                int iExpandedCapacity2 = ImmutableCollection.Builder.expandedCapacity(objArrCopyOf2.length, i94 + 1);
                if (iExpandedCapacity2 > objArrCopyOf2.length || z9) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iExpandedCapacity2);
                    z9 = false;
                }
                objArrCopyOf2[i94] = nalUnitUtil$H265VideoSignalInfo;
                i93++;
                i94++;
                bit17 = z10;
            }
            if (bit17 && bits11 > 1) {
                for (int i96 = 0; i96 < i10; i96++) {
                    iArr35[i96] = wavFormat.readBits(4);
                }
            }
            nalUnitUtil$H265VideoSignalInfosAndIndices = new NalUnitUtil$H265VideoSignalInfosAndIndices(ImmutableList.asImmutableList(i94, objArrCopyOf2), iArr35, (byte) 0);
        } else {
            nalUnitUtil$H265VideoSignalInfosAndIndices = null;
        }
        return new Dispatcher(regularImmutableListBuild, new NalUnitUtil$H265VideoSignalInfosAndIndices(regularImmutableList3, iArr32, (byte) 1), weakCache, nalUnitUtil$H265VideoSignalInfosAndIndices);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static NalUnitUtil$SpsData parseSpsNalUnit(byte[] bArr, int i, int i2) {
        int expGolombCodeNum;
        int expGolombCodeNum2;
        int i3;
        boolean z;
        int i4;
        int i5;
        int i6;
        int i7;
        int expGolombCodeNum3;
        boolean z2;
        boolean bit;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f;
        int i14;
        int i15;
        int iIsoTransferCharacteristicsToColorTransfer;
        boolean bit2;
        boolean bit3;
        int i16;
        WavFormat wavFormat = new WavFormat(bArr, i + 1, i2);
        int bits = wavFormat.readBits(8);
        int bits2 = wavFormat.readBits(8);
        int bits3 = wavFormat.readBits(8);
        int expGolombCodeNum4 = wavFormat.readExpGolombCodeNum();
        if (bits == 100 || bits == 110 || bits == 122 || bits == 244 || bits == 44 || bits == 83 || bits == 86 || bits == 118 || bits == 128 || bits == 138) {
            expGolombCodeNum = wavFormat.readExpGolombCodeNum();
            boolean bit4 = expGolombCodeNum == 3 ? wavFormat.readBit() : false;
            int expGolombCodeNum5 = wavFormat.readExpGolombCodeNum();
            expGolombCodeNum2 = wavFormat.readExpGolombCodeNum();
            wavFormat.skipBit();
            if (wavFormat.readBit()) {
                int i17 = expGolombCodeNum != 3 ? 8 : 12;
                i3 = 16;
                int i18 = 0;
                while (i18 < i17) {
                    if (wavFormat.readBit()) {
                        int i19 = i18 < 6 ? 16 : 64;
                        int signedExpGolombCodedInt = 8;
                        int i20 = 8;
                        for (int i21 = 0; i21 < i19; i21++) {
                            if (signedExpGolombCodedInt != 0) {
                                signedExpGolombCodedInt = ((wavFormat.readSignedExpGolombCodedInt() + i20) + 256) % 256;
                            }
                            if (signedExpGolombCodedInt != 0) {
                                i20 = signedExpGolombCodedInt;
                            }
                        }
                    }
                    i18++;
                }
            } else {
                i3 = 16;
            }
            z = bit4;
            i4 = expGolombCodeNum5;
        } else {
            expGolombCodeNum = 1;
            i3 = 16;
            i4 = 0;
            z = false;
            expGolombCodeNum2 = 0;
        }
        int expGolombCodeNum6 = wavFormat.readExpGolombCodeNum() + 4;
        int expGolombCodeNum7 = wavFormat.readExpGolombCodeNum();
        if (expGolombCodeNum7 == 0) {
            expGolombCodeNum3 = wavFormat.readExpGolombCodeNum() + 4;
            i5 = bits;
            i6 = expGolombCodeNum7;
            i7 = expGolombCodeNum2;
        } else {
            if (expGolombCodeNum7 == 1) {
                boolean bit5 = wavFormat.readBit();
                wavFormat.readSignedExpGolombCodedInt();
                wavFormat.readSignedExpGolombCodedInt();
                i5 = bits;
                long expGolombCodeNum8 = wavFormat.readExpGolombCodeNum();
                i6 = expGolombCodeNum7;
                for (int i22 = 0; i22 < expGolombCodeNum8; i22++) {
                    wavFormat.readExpGolombCodeNum();
                }
                i7 = expGolombCodeNum2;
                z2 = bit5;
                expGolombCodeNum3 = 0;
                wavFormat.readExpGolombCodeNum();
                wavFormat.skipBit();
                int expGolombCodeNum9 = wavFormat.readExpGolombCodeNum() + 1;
                int expGolombCodeNum10 = wavFormat.readExpGolombCodeNum() + 1;
                bit = wavFormat.readBit();
                int i23 = 2 - (bit ? 1 : 0);
                int i24 = expGolombCodeNum10 * i23;
                if (!bit) {
                    wavFormat.skipBit();
                }
                wavFormat.skipBit();
                int i25 = expGolombCodeNum9 * 16;
                int i26 = i24 * 16;
                if (wavFormat.readBit()) {
                    int expGolombCodeNum11 = wavFormat.readExpGolombCodeNum();
                    int expGolombCodeNum12 = wavFormat.readExpGolombCodeNum();
                    int expGolombCodeNum13 = wavFormat.readExpGolombCodeNum();
                    int expGolombCodeNum14 = wavFormat.readExpGolombCodeNum();
                    if (expGolombCodeNum == 0) {
                        i16 = 1;
                    } else {
                        i16 = expGolombCodeNum == 3 ? 1 : 2;
                        i23 *= expGolombCodeNum == 1 ? 2 : 1;
                    }
                    i25 -= (expGolombCodeNum11 + expGolombCodeNum12) * i16;
                    i26 -= (expGolombCodeNum13 + expGolombCodeNum14) * i23;
                }
                int i27 = i26;
                int i28 = i25;
                int i29 = i5;
                int expGolombCodeNum15 = ((i29 != 44 || i29 == 86 || i29 == 100 || i29 == 110 || i29 == 122 || i29 == 244) && (bits2 & 16) != 0) ? 0 : i3;
                int iIsoColorPrimariesToColorSpace = -1;
                float f2 = 1.0f;
                if (wavFormat.readBit()) {
                    i8 = expGolombCodeNum6;
                    i9 = i7;
                    i10 = expGolombCodeNum15;
                    i11 = -1;
                    i12 = -1;
                    i13 = expGolombCodeNum3;
                    f = 1.0f;
                    i14 = -1;
                } else if (wavFormat.readBit()) {
                    int bits4 = wavFormat.readBits(8);
                    if (bits4 == 255) {
                        int i30 = i3;
                        int bits5 = wavFormat.readBits(i30);
                        int bits6 = wavFormat.readBits(i30);
                        if (bits5 != 0 && bits6 != 0) {
                            f2 = bits5 / bits6;
                        }
                    } else if (bits4 < 17) {
                        f2 = ASPECT_RATIO_IDC_VALUES[bits4];
                    } else {
                        i8 = expGolombCodeNum6;
                        Format$$ExternalSyntheticOutline0.m(bits4, "Unexpected aspect_ratio_idc value: ", "NalUnitUtil");
                        if (wavFormat.readBit()) {
                        }
                        if (wavFormat.readBit()) {
                        }
                        if (wavFormat.readBit()) {
                        }
                        if (wavFormat.readBit()) {
                        }
                        bit2 = wavFormat.readBit();
                        if (bit2) {
                        }
                        bit3 = wavFormat.readBit();
                        if (bit3) {
                        }
                        if (bit2) {
                            wavFormat.skipBit();
                            wavFormat.skipBit();
                            if (wavFormat.readBit()) {
                            }
                            int i31 = iIsoColorPrimariesToColorSpace;
                            i13 = expGolombCodeNum3;
                            f = f2;
                            i14 = i31;
                            i11 = i15;
                            i12 = iIsoTransferCharacteristicsToColorTransfer;
                            i9 = i7;
                            i10 = expGolombCodeNum15;
                        }
                    }
                    i8 = expGolombCodeNum6;
                    if (wavFormat.readBit()) {
                    }
                    if (wavFormat.readBit()) {
                    }
                    if (wavFormat.readBit()) {
                    }
                    if (wavFormat.readBit()) {
                    }
                    bit2 = wavFormat.readBit();
                    if (bit2) {
                    }
                    bit3 = wavFormat.readBit();
                    if (bit3) {
                    }
                    if (bit2) {
                    }
                } else {
                    i8 = expGolombCodeNum6;
                    if (wavFormat.readBit()) {
                        wavFormat.skipBit();
                    }
                    if (wavFormat.readBit()) {
                        wavFormat.skipBits(3);
                        i15 = wavFormat.readBit() ? 1 : 2;
                        if (wavFormat.readBit()) {
                            int bits7 = wavFormat.readBits(8);
                            int bits8 = wavFormat.readBits(8);
                            wavFormat.skipBits(8);
                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(bits7);
                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits8);
                        } else {
                            iIsoTransferCharacteristicsToColorTransfer = -1;
                        }
                    } else {
                        i15 = -1;
                        iIsoTransferCharacteristicsToColorTransfer = -1;
                    }
                    if (wavFormat.readBit()) {
                        wavFormat.readExpGolombCodeNum();
                        wavFormat.readExpGolombCodeNum();
                    }
                    if (wavFormat.readBit()) {
                        wavFormat.skipBits(65);
                    }
                    bit2 = wavFormat.readBit();
                    if (bit2) {
                        skipHrdParameters(wavFormat);
                    }
                    bit3 = wavFormat.readBit();
                    if (bit3) {
                        skipHrdParameters(wavFormat);
                    }
                    if (bit2 || bit3) {
                        wavFormat.skipBit();
                    }
                    wavFormat.skipBit();
                    if (wavFormat.readBit()) {
                        wavFormat.skipBit();
                        wavFormat.readExpGolombCodeNum();
                        wavFormat.readExpGolombCodeNum();
                        wavFormat.readExpGolombCodeNum();
                        wavFormat.readExpGolombCodeNum();
                        expGolombCodeNum15 = wavFormat.readExpGolombCodeNum();
                        wavFormat.readExpGolombCodeNum();
                    }
                    int i312 = iIsoColorPrimariesToColorSpace;
                    i13 = expGolombCodeNum3;
                    f = f2;
                    i14 = i312;
                    i11 = i15;
                    i12 = iIsoTransferCharacteristicsToColorTransfer;
                    i9 = i7;
                    i10 = expGolombCodeNum15;
                }
                return new NalUnitUtil$SpsData(i29, bits2, bits3, expGolombCodeNum4, i28, i27, f, i4, i9, z, bit, i8, i6, i13, z2, i14, i11, i12, i10);
            }
            i5 = bits;
            i6 = expGolombCodeNum7;
            i7 = expGolombCodeNum2;
            expGolombCodeNum3 = 0;
        }
        z2 = false;
        wavFormat.readExpGolombCodeNum();
        wavFormat.skipBit();
        int expGolombCodeNum92 = wavFormat.readExpGolombCodeNum() + 1;
        int expGolombCodeNum102 = wavFormat.readExpGolombCodeNum() + 1;
        bit = wavFormat.readBit();
        int i232 = 2 - (bit ? 1 : 0);
        int i242 = expGolombCodeNum102 * i232;
        if (!bit) {
        }
        wavFormat.skipBit();
        int i252 = expGolombCodeNum92 * 16;
        int i262 = i242 * 16;
        if (wavFormat.readBit()) {
        }
        int i272 = i262;
        int i282 = i252;
        int i292 = i5;
        if (i292 != 44) {
        }
        int iIsoColorPrimariesToColorSpace2 = -1;
        float f22 = 1.0f;
        if (wavFormat.readBit()) {
        }
        return new NalUnitUtil$SpsData(i292, bits2, bits3, expGolombCodeNum4, i282, i272, f, i4, i9, z, bit, i8, i6, i13, z2, i14, i11, i12, i10);
    }

    public static void skipHrdParameters(WavFormat wavFormat) {
        int expGolombCodeNum = wavFormat.readExpGolombCodeNum() + 1;
        wavFormat.skipBits(8);
        for (int i = 0; i < expGolombCodeNum; i++) {
            wavFormat.readExpGolombCodeNum();
            wavFormat.readExpGolombCodeNum();
            wavFormat.skipBit();
        }
        wavFormat.skipBits(20);
    }

    public static ArrayList split(ByteBuffer byteBuffer) {
        int iRemaining;
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        ArrayList arrayList = new ArrayList();
        while (byteBufferAsReadOnlyBuffer.hasRemaining()) {
            try {
                byte b = byteBufferAsReadOnlyBuffer.get();
                int i = (b >> 3) & 15;
                if (((b >> 2) & 1) != 0) {
                    byteBufferAsReadOnlyBuffer.get();
                }
                if (((b >> 1) & 1) != 0) {
                    iRemaining = 0;
                    for (int i2 = 0; i2 < 8; i2++) {
                        byte b2 = byteBufferAsReadOnlyBuffer.get();
                        iRemaining |= (b2 & 127) << (i2 * 7);
                        if ((b2 & 128) == 0) {
                            break;
                        }
                    }
                } else {
                    iRemaining = byteBufferAsReadOnlyBuffer.remaining();
                }
                if (byteBufferAsReadOnlyBuffer.position() + iRemaining > byteBufferAsReadOnlyBuffer.limit()) {
                    break;
                }
                ByteBuffer byteBufferDuplicate = byteBufferAsReadOnlyBuffer.duplicate();
                byteBufferDuplicate.limit(byteBufferAsReadOnlyBuffer.position() + iRemaining);
                arrayList.add(new ObuParser$Obu(i, byteBufferDuplicate));
                byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + iRemaining);
            } catch (BufferUnderflowException unused) {
            }
        }
        return arrayList;
    }

    public static int unescapeStream(byte[] bArr, int i) {
        int i2;
        synchronized (scratchEscapePositionsLock) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArrCopyOf = scratchEscapePositions;
                    if (iArrCopyOf.length <= i4) {
                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length * 2);
                        scratchEscapePositions = iArrCopyOf;
                    }
                    iArrCopyOf[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = scratchEscapePositions[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }
}
