package androidx.media3.extractor.mp4;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda0;
import androidx.core.app.NotificationCompat$Builder;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.Mp4AlternateGroupData;
import androidx.media3.container.Mp4Box$ContainerBox;
import androidx.media3.container.Mp4Box$LeafBox;
import androidx.media3.container.Mp4LocationData;
import androidx.media3.container.Mp4TimestampData;
import androidx.media3.container.OpusUtil;
import androidx.media3.decoder.Buffer;
import androidx.media3.exoplayer.audio.AudioOffloadSupport;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.metadata.mp4.SmtaMetadataEntry;
import androidx.media3.extractor.mp4.BoxParser;
import androidx.media3.session.MediaNotification$Provider;
import coil3.memory.RealStrongMemoryCache$cache$1;
import coil3.util.UtilsKt;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.FutureCallback;
import com.yalantis.ucrop.view.CropImageView;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.text.StringsKt__IndentKt;
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.http2.Huffman;
import okio.PriorityQueue;
import okio.internal.EocdRecord;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class BoxParser {
    public static final byte[] opusMagic;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ChunkIterator {
        public final ParsableByteArray chunkOffsets;
        public final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        public int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        public int remainingSamplesPerChunkChanges;
        public final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) throws ParserException {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            AacUtil.checkContainerInput("first_chunk must be 1", parsableByteArray.readInt() == 1);
            this.index = -1;
        }

        public final boolean moveNext() {
            int i = this.index + 1;
            this.index = i;
            if (i == this.length) {
                return false;
            }
            boolean z = this.chunkOffsetsAreLongs;
            ParsableByteArray parsableByteArray = this.chunkOffsets;
            this.offset = z ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                ParsableByteArray parsableByteArray2 = this.stsc;
                this.numSamples = parsableByteArray2.readUnsignedIntToInt();
                parsableByteArray2.skipBytes(4);
                int i2 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i2;
                this.nextSamplesPerChunkChangeIndex = i2 > 0 ? parsableByteArray2.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class StriData {
        public boolean eyeViewsReversed;
        public boolean hasLeftEyeView;
        public boolean hasRightEyeView;

        public AudioOffloadSupport build() {
            if (this.hasLeftEyeView || !(this.hasRightEyeView || this.eyeViewsReversed)) {
                return new AudioOffloadSupport(this);
            }
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Secondary offload attribute fields are true but primary isFormatSupported is false");
            return null;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Stz2SampleSizeBox implements SampleSizeBox {
        public short currentByte;
        public final ParsableByteArray data;
        public final int fieldSize;
        public final int sampleCount;
        public int sampleIndex;

        public Stz2SampleSizeBox(Mp4Box$LeafBox mp4Box$LeafBox) {
            ParsableByteArray parsableByteArray = mp4Box$LeafBox.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public final int getFixedSampleSize() {
            return -1;
        }

        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public final int getSampleCount() {
            return this.sampleCount;
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
        @Override // androidx.media3.extractor.mp4.BoxParser.SampleSizeBox
        public final int readNextSampleSize() {
            ParsableByteArray parsableByteArray = this.data;
            int i = this.fieldSize;
            if (i == 8) {
                return parsableByteArray.readUnsignedByte();
            }
            if (i == 16) {
                return parsableByteArray.readUnsignedShort();
            }
            int i2 = this.sampleIndex;
            this.sampleIndex = i2 + 1;
            if (i2 % 2 != 0) {
                return this.currentByte & 15;
            }
            ?? unsignedByte = parsableByteArray.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & 240) >> 4;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class TkhdData {
        public final int alternateGroup;
        public final int height;
        public final int id;
        public final int rotationDegrees;
        public final int width;

        public TkhdData(int i, int i2, int i3, int i4, int i5, long j) {
            this.id = i;
            this.alternateGroup = i2;
            this.rotationDegrees = i3;
            this.width = i4;
            this.height = i5;
        }
    }

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        opusMagic = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void maybeSkipRemainingMetaBoxHeaderBytes(ParsableByteArray parsableByteArray) {
        int i = parsableByteArray.position;
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            i += 4;
        }
        parsableByteArray.setPosition(i);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r38v21 java.util.List), method size: 3200
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static void parseAudioSampleEntry(androidx.media3.common.util.ParsableByteArray r49, int r50, int r51, int r52, int r53, java.lang.String r54, boolean r55, androidx.media3.common.DrmInitData r56, androidx.media3.extractor.mp4.BoxParser.StsdData r57, int r58) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 3200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.BoxParser.parseAudioSampleEntry(androidx.media3.common.util.ParsableByteArray, int, int, int, int, java.lang.String, boolean, androidx.media3.common.DrmInitData, androidx.media3.extractor.mp4.BoxParser$StsdData, int):void");
    }

    public static RealStrongMemoryCache$cache$1 parseEsdsFromParent(int i, ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(i + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedByte());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if ("audio/mpeg".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts".equals(mimeTypeFromMp4ObjectType) || "audio/vnd.dts.hd".equals(mimeTypeFromMp4ObjectType)) {
            return new RealStrongMemoryCache$cache$1(mimeTypeFromMp4ObjectType, null, -1L, -1L);
        }
        parsableByteArray.skipBytes(4);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        long unsignedInt2 = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        long j = unsignedInt2;
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        if (j <= 0) {
            j = -1;
        }
        return new RealStrongMemoryCache$cache$1(mimeTypeFromMp4ObjectType, bArr, j, unsignedInt > 0 ? unsignedInt : -1L);
    }

    public static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i = (i << 7) | (unsignedByte & 127);
        }
        return i;
    }

    public static int parseFullBoxVersion(int i) {
        return (i >> 24) & 255;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008a, code lost:
    
        r9 = r14.readInt();
        r10 = r14.readInt();
        r11 = r11 - 16;
        r12 = new byte[r11];
        r14.readBytes(r12, 0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0099, code lost:
    
        r11 = new androidx.media3.container.MdtaMetadataEntry(r8, r12, r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009f, code lost:
    
        androidx.media3.common.Format$$ExternalSyntheticOutline0.m("Failed to parse metadata entry with key: ", r8, "MetadataUtil");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ac, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Metadata parseMdtaFromMeta(Mp4Box$ContainerBox mp4Box$ContainerBox) {
        MdtaMetadataEntry mdtaMetadataEntry;
        Mp4Box$LeafBox leafBoxOfType = mp4Box$ContainerBox.getLeafBoxOfType(1751411826);
        Mp4Box$LeafBox leafBoxOfType2 = mp4Box$ContainerBox.getLeafBoxOfType(1801812339);
        Mp4Box$LeafBox leafBoxOfType3 = mp4Box$ContainerBox.getLeafBoxOfType(1768715124);
        if (leafBoxOfType == null || leafBoxOfType2 == null || leafBoxOfType3 == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafBoxOfType.data;
        parsableByteArray.setPosition(16);
        if (parsableByteArray.readInt() != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray2 = leafBoxOfType2.data;
        parsableByteArray2.setPosition(12);
        int i = parsableByteArray2.readInt();
        String[] strArr = new String[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = parsableByteArray2.readInt();
            parsableByteArray2.skipBytes(4);
            strArr[i2] = parsableByteArray2.readString(i3 - 8, StandardCharsets.UTF_8);
        }
        ParsableByteArray parsableByteArray3 = leafBoxOfType3.data;
        parsableByteArray3.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray3.bytesLeft() > 8) {
            int i4 = parsableByteArray3.position;
            int i5 = parsableByteArray3.readInt();
            int i6 = parsableByteArray3.readInt() - 1;
            if (i6 < 0 || i6 >= i) {
                Format$$ExternalSyntheticOutline0.m(i6, "Skipped metadata with unknown key index: ", "BoxParsers");
            } else {
                String str = strArr[i6];
                int i7 = i4 + i5;
                while (true) {
                    int i8 = parsableByteArray3.position;
                    if (i8 >= i7) {
                        break;
                    }
                    int i9 = parsableByteArray3.readInt();
                    if (parsableByteArray3.readInt() == 1684108385) {
                        break;
                    }
                    parsableByteArray3.setPosition(i8 + i9);
                }
                if (mdtaMetadataEntry == null) {
                    arrayList.add(mdtaMetadataEntry);
                }
            }
            parsableByteArray3.setPosition(i4 + i5);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Mp4TimestampData parseMvhd(ParsableByteArray parsableByteArray) {
        long unsignedInt;
        long unsignedInt2;
        parsableByteArray.setPosition(8);
        if (parseFullBoxVersion(parsableByteArray.readInt()) == 0) {
            unsignedInt = parsableByteArray.readUnsignedInt();
            unsignedInt2 = parsableByteArray.readUnsignedInt();
        } else {
            unsignedInt = parsableByteArray.readLong();
            unsignedInt2 = parsableByteArray.readLong();
        }
        return new Mp4TimestampData(unsignedInt, unsignedInt2, parsableByteArray.readUnsignedInt());
    }

    public static Pair parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i, int i2) throws ParserException {
        Integer num;
        TrackEncryptionBox trackEncryptionBox;
        Pair pairCreate;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int i5 = parsableByteArray.position;
        while (i5 - i < i2) {
            parsableByteArray.setPosition(i5);
            int i6 = parsableByteArray.readInt();
            AacUtil.checkContainerInput("childAtomSize must be positive", i6 > 0);
            if (parsableByteArray.readInt() == 1936289382) {
                int i7 = i5 + 8;
                int i8 = 0;
                int i9 = -1;
                Integer numValueOf = null;
                String string = null;
                while (i7 - i5 < i6) {
                    parsableByteArray.setPosition(i7);
                    int i10 = parsableByteArray.readInt();
                    int i11 = parsableByteArray.readInt();
                    if (i11 == 1718775137) {
                        numValueOf = Integer.valueOf(parsableByteArray.readInt());
                    } else if (i11 == 1935894637) {
                        parsableByteArray.skipBytes(4);
                        string = parsableByteArray.readString(4, StandardCharsets.UTF_8);
                    } else if (i11 == 1935894633) {
                        i9 = i7;
                        i8 = i10;
                    }
                    i7 += i10;
                }
                byte[] bArr = null;
                if ("cenc".equals(string) || "cbc1".equals(string) || "cens".equals(string) || "cbcs".equals(string)) {
                    AacUtil.checkContainerInput("frma atom is mandatory", numValueOf != null);
                    AacUtil.checkContainerInput("schi atom is mandatory", i9 != -1);
                    int i12 = i9 + 8;
                    while (true) {
                        if (i12 - i9 >= i8) {
                            num = numValueOf;
                            trackEncryptionBox = null;
                            break;
                        }
                        parsableByteArray.setPosition(i12);
                        int i13 = parsableByteArray.readInt();
                        if (parsableByteArray.readInt() == 1952804451) {
                            int fullBoxVersion = parseFullBoxVersion(parsableByteArray.readInt());
                            parsableByteArray.skipBytes(1);
                            if (fullBoxVersion == 0) {
                                parsableByteArray.skipBytes(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int unsignedByte = parsableByteArray.readUnsignedByte();
                                i3 = unsignedByte & 15;
                                i4 = (unsignedByte & 240) >> 4;
                            }
                            if (parsableByteArray.readUnsignedByte() == 1) {
                                num2 = numValueOf;
                                z = true;
                            } else {
                                num2 = numValueOf;
                                z = false;
                            }
                            int unsignedByte2 = parsableByteArray.readUnsignedByte();
                            byte[] bArr2 = new byte[16];
                            parsableByteArray.readBytes(bArr2, 0, 16);
                            if (z && unsignedByte2 == 0) {
                                int unsignedByte3 = parsableByteArray.readUnsignedByte();
                                byte[] bArr3 = new byte[unsignedByte3];
                                parsableByteArray.readBytes(bArr3, 0, unsignedByte3);
                                bArr = bArr3;
                            }
                            num = num2;
                            trackEncryptionBox = new TrackEncryptionBox(z, string, unsignedByte2, bArr2, i4, i3, bArr);
                        } else {
                            i12 += i13;
                        }
                    }
                    AacUtil.checkContainerInput("tenc atom is mandatory", trackEncryptionBox != null);
                    String str = Util.DEVICE_DEBUG_INFO;
                    pairCreate = Pair.create(num, trackEncryptionBox);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += i6;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0988  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static StsdData parseStsd(ParsableByteArray parsableByteArray, TkhdData tkhdData, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        int i;
        int i2;
        DrmInitData drmInitData2;
        int i3;
        int i4;
        int i5;
        String str2;
        String str3;
        String str4;
        int iIsoTransferCharacteristicsToColorTransfer;
        String str5;
        String str6;
        int i6;
        Dispatcher dispatcher;
        int i7;
        byte[] bArr;
        int i8;
        int i9;
        byte[] bArrCopyOfRange;
        int i10;
        int i11;
        int i12;
        int bits;
        int i13;
        int i14;
        int bits2;
        int i15;
        int i16;
        int iIsoTransferCharacteristicsToColorTransfer2;
        ColorInfo colorInfo;
        ColorInfo colorInfo2;
        int i17;
        int i18;
        int i19;
        ConnectionPool connectionPool;
        String str7;
        int i20;
        int unsignedByte;
        int unsignedByte2;
        DrmInitData drmInitDataCopyWithSchemeType;
        int i21;
        String str8;
        RegularImmutableList regularImmutableListOf;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        TkhdData tkhdData2 = tkhdData;
        String str9 = str;
        int i22 = tkhdData2.id;
        parsableByteArray2.setPosition(12);
        int i23 = parsableByteArray2.readInt();
        StsdData stsdData = new StsdData(i23);
        int i24 = 0;
        while (i24 < i23) {
            int i25 = parsableByteArray2.position;
            int i26 = parsableByteArray2.readInt();
            String str10 = "childAtomSize must be positive";
            AacUtil.checkContainerInput("childAtomSize must be positive", i26 > 0);
            int iIntValue = parsableByteArray2.readInt();
            int i27 = 8;
            byte b = 3;
            byte[] bArr2 = null;
            if (iIntValue == 1635148593 || iIntValue == 1635148595 || iIntValue == 1701733238 || iIntValue == 1831958048 || iIntValue == 1836070006 || iIntValue == 1752589105 || iIntValue == 1751479857 || iIntValue == 1987470129 || iIntValue == 1987471665 || iIntValue == 1932670515 || iIntValue == 1211250227 || iIntValue == 1748121139 || iIntValue == 1987063864 || iIntValue == 1987063865 || iIntValue == 1635135537 || iIntValue == 1685479798 || iIntValue == 1685479729 || iIntValue == 1685481573 || iIntValue == 1685481521 || iIntValue == 1634760241 || iIntValue == 1684108849) {
                int i28 = tkhdData2.rotationDegrees;
                parsableByteArray2.setPosition(i25 + 16);
                parsableByteArray2.skipBytes(16);
                int unsignedShort = parsableByteArray2.readUnsignedShort();
                int unsignedShort2 = parsableByteArray2.readUnsignedShort();
                parsableByteArray2.skipBytes(50);
                int i29 = parsableByteArray2.position;
                i = i24;
                if (iIntValue == 1701733238) {
                    Pair sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray2, i25, i26);
                    if (sampleEntryEncryptionData != null) {
                        iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                        if (drmInitData == null) {
                            i2 = i25;
                            drmInitDataCopyWithSchemeType = null;
                        } else {
                            i2 = i25;
                            drmInitDataCopyWithSchemeType = drmInitData.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                        }
                        ((TrackEncryptionBox[]) stsdData.trackEncryptionBoxes)[i] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
                    } else {
                        i2 = i25;
                        drmInitDataCopyWithSchemeType = drmInitData;
                    }
                    parsableByteArray2.setPosition(i29);
                    drmInitData2 = drmInitDataCopyWithSchemeType;
                } else {
                    i2 = i25;
                    drmInitData2 = drmInitData;
                }
                DrmInitData drmInitData3 = drmInitData2;
                i3 = i22;
                i4 = i23;
                int i30 = i29;
                int i31 = 8;
                Dispatcher dispatcher2 = null;
                List listOf = null;
                ByteBuffer byteBuffer = null;
                String string = null;
                byte[] bArr3 = null;
                Joiner joiner = null;
                EocdRecord eocdRecord = null;
                RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$1 = null;
                String str11 = iIntValue == 1831958048 ? "video/mpeg" : iIntValue == 1211250227 ? "video/3gpp" : null;
                float unsignedIntToInt = 1.0f;
                int i32 = -1;
                int i33 = -1;
                int i34 = -1;
                int iIsoColorPrimariesToColorSpace = -1;
                boolean z2 = false;
                int i35 = -1;
                int i36 = -1;
                int i37 = -1;
                int i38 = -1;
                int i39 = 8;
                while (i30 - i2 < i26) {
                    parsableByteArray2.setPosition(i30);
                    int i40 = parsableByteArray2.position;
                    int i41 = i30;
                    int i42 = parsableByteArray2.readInt();
                    if (i42 == 0 && parsableByteArray2.position - i2 == i26) {
                        break;
                    }
                    AacUtil.checkContainerInput(str10, i42 > 0);
                    int i43 = parsableByteArray2.readInt();
                    int i44 = i26;
                    if (i43 == 1635148611) {
                        AacUtil.checkContainerInput(bArr2, str11 == null);
                        parsableByteArray2.setPosition(i40 + 8);
                        AvcConfig avcConfig = AvcConfig.parse(parsableByteArray2);
                        listOf = avcConfig.initializationData;
                        stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                        float f = !z2 ? avcConfig.pixelWidthHeightRatio : unsignedIntToInt;
                        String str12 = avcConfig.codecs;
                        int i45 = avcConfig.maxNumReorderFrames;
                        iIsoColorPrimariesToColorSpace = avcConfig.colorSpace;
                        int i46 = avcConfig.colorRange;
                        int i47 = avcConfig.colorTransfer;
                        int i48 = avcConfig.bitdepthLuma;
                        i31 = avcConfig.bitdepthChroma;
                        i7 = iIntValue;
                        i36 = i45;
                        str5 = str10;
                        iIsoTransferCharacteristicsToColorTransfer = i47;
                        unsignedIntToInt = f;
                        dispatcher = dispatcher2;
                        i6 = i48;
                        str6 = "video/avc";
                        bArr = null;
                        string = str12;
                        i34 = i46;
                        i8 = i27;
                    } else {
                        int i49 = iIntValue;
                        if (i43 == 1752589123) {
                            AacUtil.checkContainerInput(null, str11 == null);
                            parsableByteArray2.setPosition(i40 + 8);
                            HevcConfig impl = HevcConfig.parseImpl(parsableByteArray2, false, null);
                            listOf = impl.initializationData;
                            stsdData.nalUnitLengthFieldLength = impl.nalUnitLengthFieldLength;
                            float f2 = !z2 ? impl.pixelWidthHeightRatio : unsignedIntToInt;
                            int i50 = impl.maxNumReorderPics;
                            int i51 = impl.maxSubLayers;
                            String str13 = impl.codecs;
                            int i52 = impl.stereoMode;
                            if (i52 != -1) {
                                i32 = i52;
                            }
                            int i53 = impl.decodedWidth;
                            int i54 = impl.decodedHeight;
                            iIsoColorPrimariesToColorSpace = impl.colorSpace;
                            int i55 = impl.colorRange;
                            int i56 = i32;
                            int i57 = impl.colorTransfer;
                            int i58 = impl.bitdepthLuma;
                            int i59 = impl.bitdepthChroma;
                            dispatcher = impl.vpsData;
                            i31 = i59;
                            str6 = "video/hevc";
                            str5 = str10;
                            i37 = i54;
                            i38 = i53;
                            unsignedIntToInt = f2;
                            i34 = i55;
                            i8 = i27;
                            i32 = i56;
                            iIsoTransferCharacteristicsToColorTransfer = i57;
                            i6 = i58;
                            i7 = i49;
                            i35 = i51;
                            string = str13;
                            i36 = i50;
                            bArr = null;
                        } else {
                            int i60 = i32;
                            if (i43 == 1818785347) {
                                AacUtil.checkContainerInput("lhvC must follow hvcC atom", "video/hevc".equals(str11));
                                AacUtil.checkContainerInput("must have at least two layers", dispatcher2 != null && ((ImmutableList) dispatcher2.executorServiceOrNull).size() >= 2);
                                parsableByteArray2.setPosition(i40 + 8);
                                dispatcher2.getClass();
                                HevcConfig impl2 = HevcConfig.parseImpl(parsableByteArray2, true, dispatcher2);
                                AacUtil.checkContainerInput("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", stsdData.nalUnitLengthFieldLength == impl2.nalUnitLengthFieldLength);
                                int i61 = impl2.colorSpace;
                                if (i61 != -1) {
                                    AacUtil.checkContainerInput("colorSpace must be the same for both views", iIsoColorPrimariesToColorSpace == i61);
                                }
                                int i62 = impl2.colorRange;
                                if (i62 != -1) {
                                    AacUtil.checkContainerInput("colorRange must be the same for both views", i34 == i62);
                                }
                                int i63 = impl2.colorTransfer;
                                if (i63 != -1) {
                                    AacUtil.checkContainerInput("colorTransfer must be the same for both views", i33 == i63);
                                }
                                AacUtil.checkContainerInput("bitdepthLuma must be the same for both views", i39 == impl2.bitdepthLuma);
                                AacUtil.checkContainerInput("bitdepthChroma must be the same for both views", i31 == impl2.bitdepthChroma);
                                if (listOf != null) {
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    builder.addAll(listOf);
                                    builder.addAll(impl2.initializationData);
                                    listOf = builder.build();
                                } else {
                                    AacUtil.checkContainerInput("initializationData must be already set from hvcC atom", false);
                                }
                                string = impl2.codecs;
                                str6 = "video/mv-hevc";
                                iIsoTransferCharacteristicsToColorTransfer = i33;
                                str5 = str10;
                                i6 = i39;
                                dispatcher = dispatcher2;
                                i8 = i27;
                                i7 = i49;
                                i32 = i60;
                                bArr = null;
                            } else {
                                int i64 = 7;
                                if (i43 == 1987470147) {
                                    AacUtil.checkContainerInput(null, str11 == null);
                                    parsableByteArray2.setPosition(i40 + 8);
                                    try {
                                        if (parsableByteArray2.readInt() != 0) {
                                            throw ParserException.createForMalformedContainer(null, "Unsupported VVC version");
                                        }
                                        int unsignedByte3 = parsableByteArray2.readUnsignedByte();
                                        int i65 = (unsignedByte3 >> 1) & 3;
                                        boolean z3 = (unsignedByte3 & 1) != 0;
                                        int i66 = i65 + 1;
                                        str7 = "L";
                                        if (z3) {
                                            parsableByteArray2.skipBytes(1);
                                            int unsignedByte4 = (parsableByteArray2.readUnsignedByte() >> 4) & 7;
                                            unsignedByte = (parsableByteArray2.readUnsignedByte() >> 5) & 7;
                                            int unsignedByte5 = parsableByteArray2.readUnsignedByte() & 63;
                                            int unsignedByte6 = parsableByteArray2.readUnsignedByte();
                                            int i67 = (unsignedByte6 >> 1) & 127;
                                            str7 = (unsignedByte6 & 1) != 0 ? "H" : "L";
                                            unsignedByte2 = parsableByteArray2.readUnsignedByte();
                                            parsableByteArray2.skipBytes(unsignedByte5);
                                            int i68 = 1;
                                            if (unsignedByte4 > 1) {
                                                int unsignedByte7 = parsableByteArray2.readUnsignedByte();
                                                int i69 = 0;
                                                while (i69 < unsignedByte4 - 1) {
                                                    if (((unsignedByte7 >> (7 - i69)) & i68) != 0) {
                                                        parsableByteArray2.skipBytes(i68);
                                                    }
                                                    i69++;
                                                    i68 = 1;
                                                }
                                            }
                                            parsableByteArray2.skipBytes(parsableByteArray2.readUnsignedByte() * 4);
                                            parsableByteArray2.skipBytes(6);
                                            i20 = i67;
                                        } else {
                                            i20 = 0;
                                            unsignedByte = 0;
                                            unsignedByte2 = 0;
                                        }
                                        int unsignedByte8 = parsableByteArray2.readUnsignedByte();
                                        int i70 = parsableByteArray2.position;
                                        int i71 = unsignedByte;
                                        int i72 = 0;
                                        int i73 = 0;
                                        while (i73 < unsignedByte8) {
                                            int i74 = i34;
                                            int unsignedByte9 = parsableByteArray2.readUnsignedByte() & 31;
                                            int i75 = i73;
                                            int unsignedShort3 = (unsignedByte9 == 13 || unsignedByte9 == 12) ? 1 : parsableByteArray2.readUnsignedShort();
                                            int i76 = 0;
                                            while (i76 < unsignedShort3) {
                                                int i77 = i72;
                                                int unsignedShort4 = parsableByteArray2.readUnsignedShort();
                                                parsableByteArray2.skipBytes(unsignedShort4);
                                                i76++;
                                                i72 = unsignedShort4 + 4 + i77;
                                            }
                                            i73 = i75 + 1;
                                            i34 = i74;
                                        }
                                        int i78 = i34;
                                        parsableByteArray2.setPosition(i70);
                                        byte[] bArr4 = new byte[i72];
                                        int i79 = 0;
                                        int i80 = 0;
                                        while (i79 < unsignedByte8) {
                                            int unsignedByte10 = parsableByteArray2.readUnsignedByte() & 31;
                                            int i81 = unsignedByte8;
                                            int unsignedShort5 = (unsignedByte10 == 13 || unsignedByte10 == 12) ? 1 : parsableByteArray2.readUnsignedShort();
                                            int i82 = 0;
                                            while (i82 < unsignedShort5) {
                                                int i83 = unsignedShort5;
                                                int unsignedShort6 = parsableByteArray2.readUnsignedShort();
                                                System.arraycopy(OpusUtil.NAL_START_CODE, 0, bArr4, i80, 4);
                                                int i84 = i80 + 4;
                                                parsableByteArray2.readBytes(bArr4, i84, unsignedShort6);
                                                i80 = i84 + unsignedShort6;
                                                i82++;
                                                unsignedShort5 = i83;
                                                i79 = i79;
                                                i33 = i33;
                                            }
                                            i79++;
                                            unsignedByte8 = i81;
                                        }
                                        iIsoTransferCharacteristicsToColorTransfer = i33;
                                        Locale locale = Locale.US;
                                        String str14 = "vvc1." + i20 + "." + str7 + unsignedByte2;
                                        listOf = ImmutableList.of((Object) bArr4);
                                        int i85 = i71 + 8;
                                        stsdData.nalUnitLengthFieldLength = i66;
                                        string = str14;
                                        str6 = "video/vvc";
                                        str5 = str10;
                                        i31 = i85;
                                        i6 = i31;
                                        dispatcher = dispatcher2;
                                        i8 = i27;
                                        i7 = i49;
                                        i32 = i60;
                                        i34 = i78;
                                        bArr = null;
                                        i36 = 16;
                                    } catch (ArrayIndexOutOfBoundsException e) {
                                        throw ParserException.createForMalformedContainer(e, "Error parsing VVC configuration");
                                    }
                                } else {
                                    iIsoTransferCharacteristicsToColorTransfer = i33;
                                    int i86 = i34;
                                    if (i43 == 1986361461) {
                                        parsableByteArray2.setPosition(i40 + 8);
                                        int i87 = parsableByteArray2.position;
                                        ConnectionPool connectionPool2 = null;
                                        while (i87 - i40 < i42) {
                                            parsableByteArray2.setPosition(i87);
                                            int i88 = parsableByteArray2.readInt();
                                            AacUtil.checkContainerInput(str10, i88 > 0);
                                            if (parsableByteArray2.readInt() == 1702454643) {
                                                parsableByteArray2.setPosition(i87 + 8);
                                                int i89 = parsableByteArray2.position;
                                                while (true) {
                                                    if (i89 - i87 >= i88) {
                                                        i18 = i31;
                                                        i19 = i87;
                                                        connectionPool = null;
                                                        break;
                                                    }
                                                    parsableByteArray2.setPosition(i89);
                                                    int i90 = parsableByteArray2.readInt();
                                                    AacUtil.checkContainerInput(str10, i90 > 0);
                                                    if (parsableByteArray2.readInt() == 1937011305) {
                                                        parsableByteArray2.skipBytes(4);
                                                        int unsignedByte11 = parsableByteArray2.readUnsignedByte();
                                                        i18 = i31;
                                                        boolean z4 = (unsignedByte11 & 1) == 1;
                                                        i19 = i87;
                                                        boolean z5 = (unsignedByte11 & 2) == 2;
                                                        boolean z6 = (unsignedByte11 & 8) == i27;
                                                        StriData striData = new StriData();
                                                        striData.hasLeftEyeView = z4;
                                                        striData.hasRightEyeView = z5;
                                                        striData.eyeViewsReversed = z6;
                                                        connectionPool = new ConnectionPool(striData);
                                                    } else {
                                                        i89 += i90;
                                                        i27 = 8;
                                                    }
                                                }
                                                connectionPool2 = connectionPool;
                                            } else {
                                                i18 = i31;
                                                i19 = i87;
                                            }
                                            i87 = i19 + i88;
                                            i31 = i18;
                                            i27 = 8;
                                        }
                                        int i91 = i31;
                                        ConnectionPool connectionPool3 = connectionPool2 == null ? null : new ConnectionPool(connectionPool2);
                                        if (connectionPool3 != null) {
                                            StriData striData2 = (StriData) ((ConnectionPool) connectionPool3.delegate).delegate;
                                            boolean z7 = striData2.eyeViewsReversed;
                                            if (dispatcher2 == null || ((ImmutableList) dispatcher2.executorServiceOrNull).size() < 2) {
                                                i17 = i60;
                                                if (i17 == -1) {
                                                    i32 = z7 ? 5 : 4;
                                                } else {
                                                    i32 = i17;
                                                }
                                                str5 = str10;
                                                str6 = str11;
                                                i6 = i39;
                                                dispatcher = dispatcher2;
                                                i7 = i49;
                                                i34 = i86;
                                                i31 = i91;
                                                bArr = null;
                                            } else {
                                                AacUtil.checkContainerInput("both eye views must be marked as available", striData2.hasLeftEyeView && striData2.hasRightEyeView);
                                                AacUtil.checkContainerInput("for MV-HEVC, eye_views_reversed must be set to false", !z7);
                                                i17 = i60;
                                                i32 = i17;
                                                str5 = str10;
                                                str6 = str11;
                                                i6 = i39;
                                                dispatcher = dispatcher2;
                                                i7 = i49;
                                                i34 = i86;
                                                i31 = i91;
                                                bArr = null;
                                            }
                                        } else {
                                            i17 = i60;
                                            i32 = i17;
                                            str5 = str10;
                                            str6 = str11;
                                            i6 = i39;
                                            dispatcher = dispatcher2;
                                            i7 = i49;
                                            i34 = i86;
                                            i31 = i91;
                                            bArr = null;
                                        }
                                    } else {
                                        int i92 = i31;
                                        int i93 = i60;
                                        if (i43 == 1685480259 || i43 == 1685485123 || i43 == 1685485379) {
                                            str5 = str10;
                                            str6 = str11;
                                            i6 = i39;
                                            dispatcher = dispatcher2;
                                            i7 = i49;
                                            bArr = null;
                                            i8 = 8;
                                            iIsoTransferCharacteristicsToColorTransfer = iIsoTransferCharacteristicsToColorTransfer;
                                            joiner = Joiner.parse(parsableByteArray2);
                                        } else if (i43 == 1987076931) {
                                            AacUtil.checkContainerInput(null, str11 == null);
                                            String str15 = i49 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                            parsableByteArray2.setPosition(i40 + 12);
                                            byte unsignedByte12 = (byte) parsableByteArray2.readUnsignedByte();
                                            byte unsignedByte13 = (byte) parsableByteArray2.readUnsignedByte();
                                            int unsignedByte14 = parsableByteArray2.readUnsignedByte();
                                            int i94 = unsignedByte14 >> 4;
                                            byte b2 = (byte) ((unsignedByte14 >> 1) & 7);
                                            if (str15.equals("video/x-vnd.on2.vp9")) {
                                                byte[] bArr5 = CodecSpecificDataUtil.NAL_START_CODE;
                                                byte[] bArr6 = new byte[12];
                                                bArr6[0] = 1;
                                                bArr6[1] = 1;
                                                bArr6[2] = unsignedByte12;
                                                bArr6[b] = 2;
                                                bArr6[4] = 1;
                                                bArr6[5] = unsignedByte13;
                                                bArr6[6] = b;
                                                bArr6[7] = 1;
                                                bArr6[8] = (byte) i94;
                                                bArr6[9] = 4;
                                                bArr6[10] = 1;
                                                bArr6[11] = b2;
                                                listOf = ImmutableList.of((Object) bArr6);
                                            }
                                            boolean z8 = (unsignedByte14 & 1) != 0;
                                            int unsignedByte15 = parsableByteArray2.readUnsignedByte();
                                            int unsignedByte16 = parsableByteArray2.readUnsignedByte();
                                            iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedByte15);
                                            int i95 = z8 ? 1 : 2;
                                            iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedByte16);
                                            i6 = i94;
                                            i7 = i49;
                                            str5 = str10;
                                            str6 = str15;
                                            dispatcher = dispatcher2;
                                            i34 = i95;
                                            bArr = null;
                                            i8 = 8;
                                            i32 = i93;
                                            i31 = i6;
                                        } else {
                                            int i96 = 11;
                                            if (i43 == 1635135811) {
                                                int i97 = i42 - 8;
                                                byte[] bArr7 = new byte[i97];
                                                parsableByteArray2.readBytes(bArr7, 0, i97);
                                                listOf = ImmutableList.of((Object) bArr7);
                                                parsableByteArray2.setPosition(i40 + 8);
                                                byte[] bArr8 = parsableByteArray2.data;
                                                VorbisBitArray vorbisBitArray = new VorbisBitArray(bArr8, bArr8.length);
                                                vorbisBitArray.setPosition(parsableByteArray2.position * 8);
                                                vorbisBitArray.skipBytes(1);
                                                int bits3 = vorbisBitArray.readBits(b);
                                                vorbisBitArray.skipBits(6);
                                                boolean bit = vorbisBitArray.readBit();
                                                boolean bit2 = vorbisBitArray.readBit();
                                                int i98 = -1;
                                                if (bits3 == 2 && bit) {
                                                    int i99 = bit2 ? 12 : 10;
                                                    i12 = bit2 ? 12 : 10;
                                                    i10 = i99;
                                                } else if (bits3 <= 2) {
                                                    int i100 = bit ? 10 : 8;
                                                    i12 = bit ? 10 : 8;
                                                    i10 = i100;
                                                } else {
                                                    i10 = -1;
                                                    i11 = -1;
                                                    vorbisBitArray.skipBits(13);
                                                    vorbisBitArray.skipBit();
                                                    bits = vorbisBitArray.readBits(4);
                                                    if (bits == 1) {
                                                        Log.i("BoxParsers", "Unsupported obu_type: " + bits);
                                                        colorInfo2 = new ColorInfo(-1, -1, -1, null, i10, i11);
                                                    } else if (vorbisBitArray.readBit()) {
                                                        Log.i("BoxParsers", "Unsupported obu_extension_flag");
                                                        colorInfo2 = new ColorInfo(-1, -1, -1, null, i10, i11);
                                                    } else {
                                                        boolean bit3 = vorbisBitArray.readBit();
                                                        vorbisBitArray.skipBit();
                                                        if (!bit3 || vorbisBitArray.readBits(8) <= 127) {
                                                            int bits4 = vorbisBitArray.readBits(3);
                                                            vorbisBitArray.skipBit();
                                                            if (vorbisBitArray.readBit()) {
                                                                Log.i("BoxParsers", "Unsupported reduced_still_picture_header");
                                                                colorInfo2 = new ColorInfo(-1, -1, -1, null, i10, i11);
                                                            } else if (vorbisBitArray.readBit()) {
                                                                Log.i("BoxParsers", "Unsupported timing_info_present_flag");
                                                                colorInfo2 = new ColorInfo(-1, -1, -1, null, i10, i11);
                                                            } else if (vorbisBitArray.readBit()) {
                                                                Log.i("BoxParsers", "Unsupported initial_display_delay_present_flag");
                                                                colorInfo2 = new ColorInfo(-1, -1, -1, null, i10, i11);
                                                            } else {
                                                                int i101 = 5;
                                                                int bits5 = vorbisBitArray.readBits(5);
                                                                int i102 = 0;
                                                                while (i102 <= bits5) {
                                                                    vorbisBitArray.skipBits(12);
                                                                    if (vorbisBitArray.readBits(i101) > i64) {
                                                                        vorbisBitArray.skipBit();
                                                                    }
                                                                    i102++;
                                                                    i101 = 5;
                                                                    i64 = 7;
                                                                }
                                                                int bits6 = vorbisBitArray.readBits(4);
                                                                int bits7 = vorbisBitArray.readBits(4);
                                                                vorbisBitArray.skipBits(bits6 + 1);
                                                                vorbisBitArray.skipBits(bits7 + 1);
                                                                if (vorbisBitArray.readBit()) {
                                                                    i13 = 7;
                                                                    vorbisBitArray.skipBits(7);
                                                                } else {
                                                                    i13 = 7;
                                                                }
                                                                vorbisBitArray.skipBits(i13);
                                                                boolean bit4 = vorbisBitArray.readBit();
                                                                if (bit4) {
                                                                    vorbisBitArray.skipBits(2);
                                                                }
                                                                if (vorbisBitArray.readBit()) {
                                                                    bits2 = 2;
                                                                    i14 = 1;
                                                                } else {
                                                                    i14 = 1;
                                                                    bits2 = vorbisBitArray.readBits(1);
                                                                }
                                                                if (bits2 > 0 && !vorbisBitArray.readBit()) {
                                                                    vorbisBitArray.skipBits(i14);
                                                                }
                                                                if (bit4) {
                                                                    vorbisBitArray.skipBits(3);
                                                                }
                                                                vorbisBitArray.skipBits(3);
                                                                boolean bit5 = vorbisBitArray.readBit();
                                                                if (bits4 == 2 && bit5) {
                                                                    vorbisBitArray.skipBit();
                                                                }
                                                                boolean z9 = bits4 != 1 && vorbisBitArray.readBit();
                                                                if (vorbisBitArray.readBit()) {
                                                                    int bits8 = vorbisBitArray.readBits(8);
                                                                    int bits9 = vorbisBitArray.readBits(8);
                                                                    int bits10 = (!z9 && bits8 == 1 && bits9 == 13 && vorbisBitArray.readBits(8) == 0) ? 1 : vorbisBitArray.readBits(1);
                                                                    int iIsoColorPrimariesToColorSpace2 = ColorInfo.isoColorPrimariesToColorSpace(bits8);
                                                                    int i103 = bits10 == 1 ? 1 : 2;
                                                                    i15 = iIsoColorPrimariesToColorSpace2;
                                                                    i16 = i10;
                                                                    iIsoTransferCharacteristicsToColorTransfer2 = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits9);
                                                                    i98 = i103;
                                                                } else {
                                                                    i15 = -1;
                                                                    i16 = i10;
                                                                    iIsoTransferCharacteristicsToColorTransfer2 = -1;
                                                                }
                                                                colorInfo = new ColorInfo(i15, i98, iIsoTransferCharacteristicsToColorTransfer2, null, i16, i11);
                                                                int i104 = colorInfo.lumaBitdepth;
                                                                int i105 = colorInfo.chromaBitdepth;
                                                                iIsoColorPrimariesToColorSpace = colorInfo.colorSpace;
                                                                int i106 = colorInfo.colorRange;
                                                                iIsoTransferCharacteristicsToColorTransfer = colorInfo.colorTransfer;
                                                                str6 = "video/av01";
                                                                i7 = i49;
                                                                str5 = str10;
                                                                i34 = i106;
                                                                i6 = i104;
                                                                dispatcher = dispatcher2;
                                                                bArr = null;
                                                                i8 = 8;
                                                                i32 = i93;
                                                                i31 = i105;
                                                            }
                                                        } else {
                                                            Log.i("BoxParsers", "Excessive obu_size");
                                                            colorInfo2 = new ColorInfo(-1, -1, -1, null, i10, i11);
                                                        }
                                                    }
                                                    colorInfo = colorInfo2;
                                                    int i1042 = colorInfo.lumaBitdepth;
                                                    int i1052 = colorInfo.chromaBitdepth;
                                                    iIsoColorPrimariesToColorSpace = colorInfo.colorSpace;
                                                    int i1062 = colorInfo.colorRange;
                                                    iIsoTransferCharacteristicsToColorTransfer = colorInfo.colorTransfer;
                                                    str6 = "video/av01";
                                                    i7 = i49;
                                                    str5 = str10;
                                                    i34 = i1062;
                                                    i6 = i1042;
                                                    dispatcher = dispatcher2;
                                                    bArr = null;
                                                    i8 = 8;
                                                    i32 = i93;
                                                    i31 = i1052;
                                                }
                                                i11 = i12;
                                                vorbisBitArray.skipBits(13);
                                                vorbisBitArray.skipBit();
                                                bits = vorbisBitArray.readBits(4);
                                                if (bits == 1) {
                                                }
                                                colorInfo = colorInfo2;
                                                int i10422 = colorInfo.lumaBitdepth;
                                                int i10522 = colorInfo.chromaBitdepth;
                                                iIsoColorPrimariesToColorSpace = colorInfo.colorSpace;
                                                int i10622 = colorInfo.colorRange;
                                                iIsoTransferCharacteristicsToColorTransfer = colorInfo.colorTransfer;
                                                str6 = "video/av01";
                                                i7 = i49;
                                                str5 = str10;
                                                i34 = i10622;
                                                i6 = i10422;
                                                dispatcher = dispatcher2;
                                                bArr = null;
                                                i8 = 8;
                                                i32 = i93;
                                                i31 = i10522;
                                            } else {
                                                if (i43 == 1668050025) {
                                                    ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    byteBufferOrder.position(21);
                                                    byteBufferOrder.putShort(parsableByteArray2.readShort());
                                                    byteBufferOrder.putShort(parsableByteArray2.readShort());
                                                    byteBuffer = byteBufferOrder;
                                                    i7 = i49;
                                                    str5 = str10;
                                                    str6 = str11;
                                                    i6 = i39;
                                                    dispatcher = dispatcher2;
                                                } else if (i43 == 1835295606) {
                                                    ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    short s = parsableByteArray2.readShort();
                                                    short s2 = parsableByteArray2.readShort();
                                                    short s3 = parsableByteArray2.readShort();
                                                    short s4 = parsableByteArray2.readShort();
                                                    i7 = i49;
                                                    short s5 = parsableByteArray2.readShort();
                                                    str5 = str10;
                                                    short s6 = parsableByteArray2.readShort();
                                                    str6 = str11;
                                                    short s7 = parsableByteArray2.readShort();
                                                    i6 = i39;
                                                    short s8 = parsableByteArray2.readShort();
                                                    long unsignedInt = parsableByteArray2.readUnsignedInt();
                                                    long unsignedInt2 = parsableByteArray2.readUnsignedInt();
                                                    dispatcher = dispatcher2;
                                                    byteBufferOrder2.position(1);
                                                    byteBufferOrder2.putShort(s5);
                                                    byteBufferOrder2.putShort(s6);
                                                    byteBufferOrder2.putShort(s);
                                                    byteBufferOrder2.putShort(s2);
                                                    byteBufferOrder2.putShort(s3);
                                                    byteBufferOrder2.putShort(s4);
                                                    byteBufferOrder2.putShort(s7);
                                                    byteBufferOrder2.putShort(s8);
                                                    byteBufferOrder2.putShort((short) (unsignedInt / 10000));
                                                    byteBufferOrder2.putShort((short) (unsignedInt2 / 10000));
                                                    byteBuffer = byteBufferOrder2;
                                                } else {
                                                    i7 = i49;
                                                    str5 = str10;
                                                    str6 = str11;
                                                    i6 = i39;
                                                    dispatcher = dispatcher2;
                                                    if (i43 == 1681012275) {
                                                        bArr = null;
                                                        AacUtil.checkContainerInput(null, str6 == null);
                                                        i32 = i93;
                                                        str6 = "video/3gpp";
                                                        i34 = i86;
                                                        i31 = i92;
                                                    } else {
                                                        bArr = null;
                                                        if (i43 == 1702061171) {
                                                            AacUtil.checkContainerInput(null, str6 == null);
                                                            RealStrongMemoryCache$cache$1 esdsFromParent = parseEsdsFromParent(i40, parsableByteArray2);
                                                            String str16 = (String) esdsFromParent.map;
                                                            byte[] bArr9 = (byte[]) esdsFromParent.this$0;
                                                            if (bArr9 != null) {
                                                                listOf = ImmutableList.of((Object) bArr9);
                                                            }
                                                            realStrongMemoryCache$cache$1 = esdsFromParent;
                                                            str6 = str16;
                                                        } else {
                                                            if (i43 == 1651798644) {
                                                                parsableByteArray2.setPosition(i40 + 8);
                                                                parsableByteArray2.skipBytes(4);
                                                                i32 = i93;
                                                                eocdRecord = new EocdRecord(parsableByteArray2.readUnsignedInt(), parsableByteArray2.readUnsignedInt());
                                                            } else {
                                                                if (i43 == 1885434736) {
                                                                    parsableByteArray2.setPosition(i40 + 8);
                                                                    unsignedIntToInt = parsableByteArray2.readUnsignedIntToInt() / parsableByteArray2.readUnsignedIntToInt();
                                                                    i34 = i86;
                                                                    i8 = 8;
                                                                    z2 = true;
                                                                } else if (i43 == 1937126244) {
                                                                    int i107 = i40 + 8;
                                                                    while (true) {
                                                                        if (i107 - i40 >= i42) {
                                                                            bArrCopyOfRange = null;
                                                                            break;
                                                                        }
                                                                        parsableByteArray2.setPosition(i107);
                                                                        int i108 = parsableByteArray2.readInt();
                                                                        if (parsableByteArray2.readInt() == 1886547818) {
                                                                            bArrCopyOfRange = Arrays.copyOfRange(parsableByteArray2.data, i107, i108 + i107);
                                                                            break;
                                                                        }
                                                                        i107 += i108;
                                                                    }
                                                                    bArr3 = bArrCopyOfRange;
                                                                } else if (i43 == 1936995172) {
                                                                    int unsignedByte17 = parsableByteArray2.readUnsignedByte();
                                                                    parsableByteArray2.skipBytes(3);
                                                                    if (unsignedByte17 == 0) {
                                                                        int unsignedByte18 = parsableByteArray2.readUnsignedByte();
                                                                        if (unsignedByte18 == 0) {
                                                                            i93 = 0;
                                                                        } else if (unsignedByte18 == 1) {
                                                                            i93 = 1;
                                                                        } else if (unsignedByte18 == 2) {
                                                                            i93 = 2;
                                                                        } else if (unsignedByte18 == 3) {
                                                                            i93 = 3;
                                                                        }
                                                                    }
                                                                    i32 = i93;
                                                                } else if (i43 == 1634760259) {
                                                                    int i109 = i42 - 12;
                                                                    byte[] bArr10 = new byte[i109];
                                                                    parsableByteArray2.setPosition(i40 + 12);
                                                                    parsableByteArray2.readBytes(bArr10, 0, i109);
                                                                    byte[] bArr11 = CodecSpecificDataUtil.NAL_START_CODE;
                                                                    UtilsKt.checkArgument("Invalid APV CSD length: %s", i109, i109 >= 17);
                                                                    byte b3 = bArr10[0];
                                                                    UtilsKt.checkArgument("Invalid APV CSD version: %s", b3, b3 == 1);
                                                                    int unsignedInt3 = Byte.toUnsignedInt(bArr10[5]);
                                                                    int unsignedInt4 = Byte.toUnsignedInt(bArr10[6]);
                                                                    int unsignedInt5 = Byte.toUnsignedInt(bArr10[7]);
                                                                    String str17 = Util.DEVICE_DEBUG_INFO;
                                                                    Locale locale2 = Locale.US;
                                                                    StringBuilder sbM3m = IntIntPair$$ExternalSyntheticOutline0.m3m(unsignedInt3, "apv1.apvf", ".apvl", unsignedInt4, ".apvb");
                                                                    sbM3m.append(unsignedInt5);
                                                                    string = sbM3m.toString();
                                                                    listOf = ImmutableList.of((Object) bArr10);
                                                                    ParsableByteArray parsableByteArray3 = new ParsableByteArray(bArr10);
                                                                    VorbisBitArray vorbisBitArray2 = new VorbisBitArray(bArr10, i109);
                                                                    i8 = 8;
                                                                    vorbisBitArray2.setPosition(parsableByteArray3.position * 8);
                                                                    vorbisBitArray2.skipBytes(1);
                                                                    int bits11 = vorbisBitArray2.readBits(8);
                                                                    int i110 = 0;
                                                                    int i111 = -1;
                                                                    int i112 = -1;
                                                                    int i113 = -1;
                                                                    int i114 = -1;
                                                                    int i115 = -1;
                                                                    while (i110 < bits11) {
                                                                        vorbisBitArray2.skipBytes(1);
                                                                        int bits12 = vorbisBitArray2.readBits(8);
                                                                        int i116 = i115;
                                                                        int i117 = i114;
                                                                        int bits13 = i113;
                                                                        int iIsoTransferCharacteristicsToColorTransfer3 = i112;
                                                                        int i118 = i111;
                                                                        int i119 = 0;
                                                                        while (i119 < bits12) {
                                                                            vorbisBitArray2.skipBits(6);
                                                                            boolean bit6 = vorbisBitArray2.readBit();
                                                                            vorbisBitArray2.skipBit();
                                                                            vorbisBitArray2.skipBytes(i96);
                                                                            vorbisBitArray2.skipBits(4);
                                                                            bits13 = vorbisBitArray2.readBits(4) + 8;
                                                                            vorbisBitArray2.skipBytes(1);
                                                                            if (bit6) {
                                                                                int bits14 = vorbisBitArray2.readBits(8);
                                                                                int bits15 = vorbisBitArray2.readBits(8);
                                                                                vorbisBitArray2.skipBytes(1);
                                                                                boolean bit7 = vorbisBitArray2.readBit();
                                                                                int iIsoColorPrimariesToColorSpace3 = ColorInfo.isoColorPrimariesToColorSpace(bits14);
                                                                                i117 = bit7 ? 1 : 2;
                                                                                iIsoTransferCharacteristicsToColorTransfer3 = ColorInfo.isoTransferCharacteristicsToColorTransfer(bits15);
                                                                                i116 = iIsoColorPrimariesToColorSpace3;
                                                                            }
                                                                            i119++;
                                                                            i118 = bits13;
                                                                            i96 = 11;
                                                                        }
                                                                        i110++;
                                                                        i111 = i118;
                                                                        i112 = iIsoTransferCharacteristicsToColorTransfer3;
                                                                        i113 = bits13;
                                                                        i114 = i117;
                                                                        i115 = i116;
                                                                        i96 = 11;
                                                                    }
                                                                    str6 = "video/apv";
                                                                    iIsoTransferCharacteristicsToColorTransfer = i112;
                                                                    i6 = i113;
                                                                    i34 = i114;
                                                                    iIsoColorPrimariesToColorSpace = i115;
                                                                    i32 = i93;
                                                                    i31 = i111;
                                                                } else {
                                                                    i8 = 8;
                                                                    if (i43 == 1668246642) {
                                                                        i9 = iIsoTransferCharacteristicsToColorTransfer;
                                                                        if (iIsoColorPrimariesToColorSpace == -1 && i9 == -1) {
                                                                            int i120 = parsableByteArray2.readInt();
                                                                            if (i120 == 1852009592 || i120 == 1852009571) {
                                                                                int unsignedShort7 = parsableByteArray2.readUnsignedShort();
                                                                                int unsignedShort8 = parsableByteArray2.readUnsignedShort();
                                                                                parsableByteArray2.skipBytes(2);
                                                                                boolean z10 = i42 == 19 && (parsableByteArray2.readUnsignedByte() & 128) != 0;
                                                                                iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort7);
                                                                                i34 = z10 ? 1 : 2;
                                                                                iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort8);
                                                                            } else {
                                                                                Log.w("BoxParsers", "Unsupported color type: ".concat(Buffer.getBoxTypeString(i120)));
                                                                            }
                                                                        }
                                                                    } else {
                                                                        i9 = iIsoTransferCharacteristicsToColorTransfer;
                                                                    }
                                                                    iIsoTransferCharacteristicsToColorTransfer = i9;
                                                                }
                                                                i32 = i93;
                                                                i31 = i92;
                                                            }
                                                            i34 = i86;
                                                            i31 = i92;
                                                            i8 = 8;
                                                        }
                                                        i34 = i86;
                                                        i8 = 8;
                                                        i32 = i93;
                                                        i31 = i92;
                                                    }
                                                }
                                                i34 = i86;
                                                bArr = null;
                                                i8 = 8;
                                                i32 = i93;
                                                i31 = i92;
                                            }
                                        }
                                        i34 = i86;
                                        i32 = i93;
                                        i31 = i92;
                                    }
                                    i8 = 8;
                                }
                            }
                        }
                    }
                    i30 = i41 + i42;
                    bArr2 = bArr;
                    i27 = i8;
                    iIntValue = i7;
                    i26 = i44;
                    str10 = str5;
                    str11 = str6;
                    i33 = iIsoTransferCharacteristicsToColorTransfer;
                    i39 = i6;
                    dispatcher2 = dispatcher;
                    b = 3;
                }
                int i121 = i31;
                int i122 = i32;
                i5 = i26;
                int i123 = i33;
                String str18 = str11;
                int i124 = i39;
                int i125 = i34;
                byte[] bArr12 = bArr2;
                if (joiner != null) {
                    str2 = joiner.separator;
                    str3 = "video/dolby-vision";
                } else {
                    str2 = string;
                    str3 = str18;
                }
                if (str3 == null) {
                    str4 = str;
                } else {
                    Format.Builder builder2 = new Format.Builder();
                    builder2.id = Integer.toString(i3);
                    builder2.sampleMimeType = MimeTypes.normalizeMimeType(str3);
                    builder2.codecs = str2;
                    builder2.width = unsignedShort;
                    builder2.height = unsignedShort2;
                    builder2.decodedWidth = i38;
                    builder2.decodedHeight = i37;
                    builder2.pixelWidthHeightRatio = unsignedIntToInt;
                    builder2.rotationDegrees = i28;
                    builder2.projectionData = bArr3;
                    builder2.stereoMode = i122;
                    builder2.initializationData = listOf;
                    builder2.maxNumReorderSamples = i36;
                    builder2.maxSubLayers = i35;
                    builder2.drmInitData = drmInitData3;
                    str4 = str;
                    builder2.language = str4;
                    builder2.colorInfo = new ColorInfo(iIsoColorPrimariesToColorSpace, i125, i123, byteBuffer != null ? byteBuffer.array() : bArr12, i124, i121);
                    EocdRecord eocdRecord2 = eocdRecord;
                    if (eocdRecord2 != null) {
                        builder2.averageBitrate = StringsKt__IndentKt.saturatedCast(eocdRecord2.entryCount);
                        builder2.peakBitrate = StringsKt__IndentKt.saturatedCast(eocdRecord2.centralDirectoryOffset);
                    } else {
                        RealStrongMemoryCache$cache$1 realStrongMemoryCache$cache$12 = realStrongMemoryCache$cache$1;
                        if (realStrongMemoryCache$cache$12 != null) {
                            builder2.averageBitrate = StringsKt__IndentKt.saturatedCast(realStrongMemoryCache$cache$12.maxSize);
                            builder2.peakBitrate = StringsKt__IndentKt.saturatedCast(realStrongMemoryCache$cache$12.size);
                        }
                    }
                    stsdData.format = new Format(builder2);
                }
            } else {
                if (iIntValue == 1836069985 || iIntValue == 1701733217 || iIntValue == 1633889587 || iIntValue == 1700998451 || iIntValue == 1633889588 || iIntValue == 1835823201 || iIntValue == 1685353315 || iIntValue == 1685353317 || iIntValue == 1685353320 || iIntValue == 1685353324 || iIntValue == 1685353336 || iIntValue == 1935764850 || iIntValue == 1935767394 || iIntValue == 1819304813 || iIntValue == 1936684916 || iIntValue == 1953984371 || iIntValue == 778924082 || iIntValue == 778924083 || iIntValue == 1835557169 || iIntValue == 1835560241 || iIntValue == 1634492771 || iIntValue == 1634492791 || iIntValue == 1970037111 || iIntValue == 1332770163 || iIntValue == 1716281667 || iIntValue == 1767992678 || iIntValue == 1768973165 || iIntValue == 1718641517) {
                    parsableByteArray2 = parsableByteArray;
                    parseAudioSampleEntry(parsableByteArray2, iIntValue, i25, i26, tkhdData2.id, str9, z, drmInitData, stsdData, i24);
                    str4 = str;
                    i2 = i25;
                    i5 = i26;
                } else if (iIntValue == 1414810956 || iIntValue == 1954034535 || iIntValue == 2004251764 || iIntValue == 1937010800 || iIntValue == 1664495672 || iIntValue == 1836070003) {
                    parsableByteArray2.setPosition(i25 + 16);
                    String str19 = "application/ttml+xml";
                    long j = Long.MAX_VALUE;
                    if (iIntValue != 1414810956) {
                        if (iIntValue == 1954034535) {
                            int i126 = i26 - 16;
                            byte[] bArr13 = new byte[i126];
                            parsableByteArray2.readBytes(bArr13, 0, i126);
                            regularImmutableListOf = ImmutableList.of((Object) bArr13);
                            str19 = "application/x-quicktime-tx3g";
                            i21 = i25;
                        } else {
                            if (iIntValue == 2004251764) {
                                str19 = "application/x-mp4-vtt";
                            } else if (iIntValue == 1937010800) {
                                j = 0;
                            } else if (iIntValue == 1664495672) {
                                stsdData.requiredSampleTransformation = true;
                                str19 = "application/x-mp4-cea-608";
                            } else {
                                if (iIntValue != 1836070003) {
                                    _UtilJvmKt$$ExternalSyntheticLambda0.m();
                                    return null;
                                }
                                int i127 = parsableByteArray2.position;
                                parsableByteArray2.skipBytes(4);
                                if (parsableByteArray2.readInt() == 1702061171) {
                                    byte[] bArr14 = (byte[]) parseEsdsFromParent(i127, parsableByteArray2).this$0;
                                    if (bArr14 == null || bArr14.length != 64) {
                                        i21 = i25;
                                        parsableByteArray2 = parsableByteArray;
                                        i5 = i26;
                                        str4 = str9;
                                        i = i24;
                                        i3 = i22;
                                        i4 = i23;
                                        i2 = i21;
                                    } else {
                                        int i128 = tkhdData2.width;
                                        int i129 = tkhdData2.height;
                                        UtilsKt.checkState(bArr14.length == 64);
                                        ArrayList arrayList = new ArrayList(16);
                                        int i130 = 0;
                                        while (i130 < bArr14.length - 3) {
                                            byte[] bArr15 = bArr14;
                                            int iFromBytes = StringsKt__IndentKt.fromBytes(bArr14[i130], bArr14[i130 + 1], bArr14[i130 + 2], bArr15[i130 + 3]);
                                            int i131 = (iFromBytes >> 16) & 255;
                                            int i132 = ((iFromBytes >> 8) & 255) - 128;
                                            int i133 = (iFromBytes & 255) - 128;
                                            arrayList.add(String.format("%06x", Integer.valueOf(Util.constrainValue(((i133 * 17790) / 10000) + i131, 0, 255) | (Util.constrainValue((i131 - ((i133 * 3455) / 10000)) - ((i132 * 7169) / 10000), 0, 255) << 8) | (Util.constrainValue(((i132 * 14075) / 10000) + i131, 0, 255) << 16))));
                                            i130 += 4;
                                            bArr14 = bArr15;
                                            i25 = i25;
                                        }
                                        i21 = i25;
                                        StringBuilder sbM3m2 = IntIntPair$$ExternalSyntheticOutline0.m3m(i128, "size: ", "x", i129, "\npalette: ");
                                        Joiner joiner2 = new Joiner(", ");
                                        Iterator it = arrayList.iterator();
                                        StringBuilder sb = new StringBuilder();
                                        joiner2.appendTo(sb, it);
                                        sbM3m2.append(sb.toString());
                                        sbM3m2.append("\n");
                                        String string2 = sbM3m2.toString();
                                        String str20 = Util.DEVICE_DEBUG_INFO;
                                        regularImmutableListOf = ImmutableList.of((Object) string2.getBytes(StandardCharsets.UTF_8));
                                        str8 = "application/vobsub";
                                    }
                                } else {
                                    i21 = i25;
                                    str8 = null;
                                    regularImmutableListOf = null;
                                }
                                str19 = str8;
                            }
                            i21 = i25;
                            regularImmutableListOf = null;
                        }
                        long j2 = j;
                        if (str19 != null) {
                            Format.Builder builder3 = new Format.Builder();
                            builder3.id = Integer.toString(i22);
                            builder3.sampleMimeType = MimeTypes.normalizeMimeType(str19);
                            builder3.language = str9;
                            builder3.subsampleOffsetUs = j2;
                            builder3.initializationData = regularImmutableListOf;
                            stsdData.format = new Format(builder3);
                        }
                        parsableByteArray2 = parsableByteArray;
                        i5 = i26;
                        str4 = str9;
                        i = i24;
                        i3 = i22;
                        i4 = i23;
                        i2 = i21;
                    } else {
                        i21 = i25;
                        regularImmutableListOf = null;
                        long j22 = j;
                        if (str19 != null) {
                        }
                        parsableByteArray2 = parsableByteArray;
                        i5 = i26;
                        str4 = str9;
                        i = i24;
                        i3 = i22;
                        i4 = i23;
                        i2 = i21;
                    }
                } else {
                    if (iIntValue == 1835365492) {
                        parsableByteArray2.setPosition(i25 + 16);
                        if (iIntValue == 1835365492) {
                            parsableByteArray2.readNullTerminatedString();
                            String nullTerminatedString = parsableByteArray2.readNullTerminatedString();
                            if (nullTerminatedString != null) {
                                Format.Builder builder4 = new Format.Builder();
                                builder4.id = Integer.toString(i22);
                                builder4.sampleMimeType = MimeTypes.normalizeMimeType(nullTerminatedString);
                                stsdData.format = new Format(builder4);
                            }
                        }
                    } else if (iIntValue == 1667329389) {
                        Format.Builder builder5 = new Format.Builder();
                        builder5.id = Integer.toString(i22);
                        builder5.sampleMimeType = MimeTypes.normalizeMimeType("application/x-camera-motion");
                        stsdData.format = new Format(builder5);
                    }
                    i2 = i25;
                    i5 = i26;
                    str4 = str9;
                }
                i = i24;
                i3 = i22;
                i4 = i23;
            }
            parsableByteArray2.setPosition(i2 + i5);
            i24 = i + 1;
            tkhdData2 = tkhdData;
            str9 = str4;
            i22 = i3;
            i23 = i4;
        }
        return stsdData;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e8, code lost:
    
        r26 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x01fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList parseTraks(Mp4Box$ContainerBox mp4Box$ContainerBox, GaplessInfoHolder gaplessInfoHolder, long j, DrmInitData drmInitData, boolean z, boolean z2, Function function, boolean z3) {
        int i;
        long j2;
        long jScaleLargeValue;
        long j3;
        int i2;
        int i3;
        long j4;
        long j5;
        long jScaleLargeValue2;
        int i4;
        int i5;
        int i6;
        String str;
        Mp4Box$LeafBox leafBoxOfType;
        long[] jArr;
        long[] jArr2;
        Format format;
        Format format2;
        Function function2;
        Track track;
        Mp4Box$ContainerBox containerBoxOfType;
        Pair pairCreate;
        SampleSizeBox stz2SampleSizeBox;
        boolean z4;
        ArrayList arrayList;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        boolean z5;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long[] jArr3;
        long[] jArr4;
        int[] iArrCopyOf;
        int i7;
        boolean z6;
        int i8;
        int[] iArr;
        int i9;
        long j6;
        long j7;
        int i10;
        int[] iArr2;
        ArrayList arrayList4;
        long j8;
        long[] jArr5;
        long j9;
        long j10;
        TrackSampleTable trackSampleTable;
        ArrayList arrayList5;
        boolean z7;
        int[] iArr3;
        int i11;
        int i12;
        TrackSampleTable trackSampleTable2;
        long jScaleLargeValue3;
        Mp4Box$ContainerBox mp4Box$ContainerBox2 = mp4Box$ContainerBox;
        ArrayList arrayList6 = mp4Box$ContainerBox2.containerChildren;
        ArrayList arrayList7 = new ArrayList();
        int i13 = 0;
        while (i13 < arrayList6.size()) {
            Mp4Box$ContainerBox mp4Box$ContainerBox3 = (Mp4Box$ContainerBox) arrayList6.get(i13);
            if (mp4Box$ContainerBox3.flags != 1953653099) {
                arrayList = arrayList6;
                arrayList5 = arrayList7;
                i = i13;
            } else {
                Mp4Box$LeafBox leafBoxOfType2 = mp4Box$ContainerBox2.getLeafBoxOfType(1836476516);
                leafBoxOfType2.getClass();
                Mp4Box$ContainerBox containerBoxOfType2 = mp4Box$ContainerBox3.getContainerBoxOfType(1835297121);
                containerBoxOfType2.getClass();
                Mp4Box$LeafBox leafBoxOfType3 = containerBoxOfType2.getLeafBoxOfType(1751411826);
                leafBoxOfType3.getClass();
                ParsableByteArray parsableByteArray = leafBoxOfType3.data;
                parsableByteArray.setPosition(16);
                int i14 = parsableByteArray.readInt();
                int i15 = i14 == 1936684398 ? 1 : i14 == 1986618469 ? 2 : (i14 == 1952807028 || i14 == 1935832172 || i14 == 1937072756 || i14 == 1668047728 || i14 == 1937072752) ? 3 : i14 == 1835365473 ? 5 : -1;
                int i16 = 1;
                i = i13;
                if (i15 == -1) {
                    function2 = function;
                    track = null;
                    j2 = 0;
                } else {
                    j2 = 0;
                    Mp4Box$LeafBox leafBoxOfType4 = mp4Box$ContainerBox3.getLeafBoxOfType(1953196132);
                    leafBoxOfType4.getClass();
                    ParsableByteArray parsableByteArray2 = leafBoxOfType4.data;
                    parsableByteArray2.setPosition(8);
                    int fullBoxVersion = parseFullBoxVersion(parsableByteArray2.readInt());
                    parsableByteArray2.skipBytes(fullBoxVersion != 0 ? 16 : 8);
                    int i17 = parsableByteArray2.readInt();
                    parsableByteArray2.skipBytes(4);
                    int i18 = parsableByteArray2.position;
                    int i19 = fullBoxVersion == 0 ? 4 : 8;
                    int i20 = 0;
                    while (true) {
                        jScaleLargeValue = -9223372036854775807L;
                        if (i20 >= i19) {
                            parsableByteArray2.skipBytes(i19);
                            break;
                        }
                        if (parsableByteArray2.data[i18 + i20] != -1) {
                            long unsignedInt = fullBoxVersion == 0 ? parsableByteArray2.readUnsignedInt() : parsableByteArray2.readUnsignedLongToLong();
                            if (unsignedInt == 0) {
                                break;
                            }
                            j3 = unsignedInt;
                        } else {
                            i20++;
                        }
                    }
                    parsableByteArray2.skipBytes(10);
                    int unsignedShort = parsableByteArray2.readUnsignedShort();
                    parsableByteArray2.skipBytes(4);
                    int i21 = parsableByteArray2.readInt();
                    int i22 = parsableByteArray2.readInt();
                    parsableByteArray2.skipBytes(4);
                    int i23 = parsableByteArray2.readInt();
                    int i24 = parsableByteArray2.readInt();
                    if (i21 == 0 && i22 == 65536 && ((i23 == -65536 || i23 == 65536) && i24 == 0)) {
                        i2 = 90;
                    } else if (i21 == 0 && i22 == -65536 && ((i23 == 65536 || i23 == -65536) && i24 == 0)) {
                        i2 = 270;
                    } else if ((i21 == -65536 || i21 == 65536) && i22 == 0 && i23 == 0 && i24 == -65536) {
                        i2 = 180;
                    } else {
                        i3 = 0;
                        parsableByteArray2.skipBytes(16);
                        short s = parsableByteArray2.readShort();
                        parsableByteArray2.skipBytes(2);
                        TkhdData tkhdData = new TkhdData(i17, unsignedShort, i3, s, parsableByteArray2.readShort(), j3);
                        j4 = j != -9223372036854775807L ? j3 : j;
                        long j11 = parseMvhd(leafBoxOfType2.data).timescale;
                        if (j4 != -9223372036854775807L) {
                            j5 = j11;
                            jScaleLargeValue2 = -9223372036854775807L;
                        } else {
                            String str2 = Util.DEVICE_DEBUG_INFO;
                            j5 = j11;
                            jScaleLargeValue2 = Util.scaleLargeValue(j4, 1000000L, j5, RoundingMode.DOWN);
                        }
                        Mp4Box$ContainerBox containerBoxOfType3 = containerBoxOfType2.getContainerBoxOfType(1835626086);
                        containerBoxOfType3.getClass();
                        Mp4Box$ContainerBox containerBoxOfType4 = containerBoxOfType3.getContainerBoxOfType(1937007212);
                        containerBoxOfType4.getClass();
                        Mp4Box$LeafBox leafBoxOfType5 = containerBoxOfType2.getLeafBoxOfType(1835296868);
                        leafBoxOfType5.getClass();
                        ParsableByteArray parsableByteArray3 = leafBoxOfType5.data;
                        parsableByteArray3.setPosition(8);
                        int fullBoxVersion2 = parseFullBoxVersion(parsableByteArray3.readInt());
                        parsableByteArray3.skipBytes(fullBoxVersion2 != 0 ? 8 : 16);
                        long unsignedInt2 = parsableByteArray3.readUnsignedInt();
                        int i25 = parsableByteArray3.position;
                        i4 = fullBoxVersion2 != 0 ? 4 : 8;
                        i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                parsableByteArray3.skipBytes(i4);
                                break;
                            }
                            if (parsableByteArray3.data[i25 + i5] != -1) {
                                long unsignedInt3 = fullBoxVersion2 == 0 ? parsableByteArray3.readUnsignedInt() : parsableByteArray3.readUnsignedLongToLong();
                                if (unsignedInt3 != 0) {
                                    String str3 = Util.DEVICE_DEBUG_INFO;
                                    jScaleLargeValue = Util.scaleLargeValue(unsignedInt3, 1000000L, unsignedInt2, RoundingMode.DOWN);
                                }
                            } else {
                                i5++;
                            }
                        }
                        long j12 = jScaleLargeValue;
                        int unsignedShort2 = parsableByteArray3.readUnsignedShort();
                        char[] cArr = {(char) (((unsignedShort2 >> 10) & 31) + 96), (char) (((unsignedShort2 >> 5) & 31) + 96), (char) ((unsignedShort2 & 31) + 96)};
                        for (i6 = 0; i6 < 3; i6++) {
                            char c = cArr[i6];
                            if (c < 'a' || c > 'z') {
                                str = null;
                                break;
                            }
                        }
                        str = new String(cArr);
                        leafBoxOfType = containerBoxOfType4.getLeafBoxOfType(1937011556);
                        if (leafBoxOfType != null) {
                            Log.w("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        } else {
                            StsdData stsd = parseStsd(leafBoxOfType.data, tkhdData, str, drmInitData, z2);
                            if (z || (containerBoxOfType = mp4Box$ContainerBox3.getContainerBoxOfType(1701082227)) == null) {
                                jArr = null;
                                jArr2 = null;
                                format = (Format) stsd.format;
                                if (format == null) {
                                    int i26 = tkhdData.alternateGroup;
                                    if (i26 != 0) {
                                        Mp4AlternateGroupData mp4AlternateGroupData = new Mp4AlternateGroupData(i26);
                                        Format.Builder builderBuildUpon = format.buildUpon();
                                        Metadata metadata = ((Format) stsd.format).metadata;
                                        builderBuildUpon.metadata = metadata != null ? metadata.copyWithAppendedEntries(mp4AlternateGroupData) : new Metadata(mp4AlternateGroupData);
                                        format2 = new Format(builderBuildUpon);
                                    } else {
                                        format2 = format;
                                    }
                                    function2 = function;
                                    track = new Track(tkhdData.id, i15, unsignedInt2, j5, jScaleLargeValue2, j12, format2, stsd.requiredSampleTransformation ? 1 : 0, (TrackEncryptionBox[]) stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
                                }
                            } else {
                                Mp4Box$LeafBox leafBoxOfType6 = containerBoxOfType.getLeafBoxOfType(1701606260);
                                if (leafBoxOfType6 == null) {
                                    pairCreate = null;
                                } else {
                                    ParsableByteArray parsableByteArray4 = leafBoxOfType6.data;
                                    parsableByteArray4.setPosition(8);
                                    int fullBoxVersion3 = parseFullBoxVersion(parsableByteArray4.readInt());
                                    int unsignedIntToInt4 = parsableByteArray4.readUnsignedIntToInt();
                                    long[] jArr6 = new long[unsignedIntToInt4];
                                    long[] jArr7 = new long[unsignedIntToInt4];
                                    int i27 = 0;
                                    while (i27 < unsignedIntToInt4) {
                                        int i28 = i27;
                                        int i29 = i16;
                                        jArr6[i28] = fullBoxVersion3 == i29 ? parsableByteArray4.readUnsignedLongToLong() : parsableByteArray4.readUnsignedInt();
                                        jArr7[i28] = fullBoxVersion3 == i29 ? parsableByteArray4.readLong() : parsableByteArray4.readInt();
                                        if (parsableByteArray4.readShort() != 1) {
                                            _UtilJvmKt$$ExternalSyntheticLambda0.m$1("Unsupported media rate.");
                                            return null;
                                        }
                                        parsableByteArray4.skipBytes(2);
                                        i27 = i28 + 1;
                                        i16 = 1;
                                    }
                                    pairCreate = Pair.create(jArr6, jArr7);
                                }
                                if (pairCreate != null) {
                                    long[] jArr8 = (long[]) pairCreate.first;
                                    jArr2 = (long[]) pairCreate.second;
                                    jArr = jArr8;
                                }
                                format = (Format) stsd.format;
                                if (format == null) {
                                }
                            }
                        }
                        function2 = function;
                        track = null;
                    }
                    i3 = i2;
                    parsableByteArray2.skipBytes(16);
                    short s2 = parsableByteArray2.readShort();
                    parsableByteArray2.skipBytes(2);
                    TkhdData tkhdData2 = new TkhdData(i17, unsignedShort, i3, s2, parsableByteArray2.readShort(), j3);
                    if (j != -9223372036854775807L) {
                    }
                    long j112 = parseMvhd(leafBoxOfType2.data).timescale;
                    if (j4 != -9223372036854775807L) {
                    }
                    Mp4Box$ContainerBox containerBoxOfType32 = containerBoxOfType2.getContainerBoxOfType(1835626086);
                    containerBoxOfType32.getClass();
                    Mp4Box$ContainerBox containerBoxOfType42 = containerBoxOfType32.getContainerBoxOfType(1937007212);
                    containerBoxOfType42.getClass();
                    Mp4Box$LeafBox leafBoxOfType52 = containerBoxOfType2.getLeafBoxOfType(1835296868);
                    leafBoxOfType52.getClass();
                    ParsableByteArray parsableByteArray32 = leafBoxOfType52.data;
                    parsableByteArray32.setPosition(8);
                    int fullBoxVersion22 = parseFullBoxVersion(parsableByteArray32.readInt());
                    parsableByteArray32.skipBytes(fullBoxVersion22 != 0 ? 8 : 16);
                    long unsignedInt22 = parsableByteArray32.readUnsignedInt();
                    int i252 = parsableByteArray32.position;
                    if (fullBoxVersion22 != 0) {
                    }
                    i5 = 0;
                    while (true) {
                        if (i5 < i4) {
                        }
                        i5++;
                    }
                    long j122 = jScaleLargeValue;
                    int unsignedShort22 = parsableByteArray32.readUnsignedShort();
                    char[] cArr2 = {(char) (((unsignedShort22 >> 10) & 31) + 96), (char) (((unsignedShort22 >> 5) & 31) + 96), (char) ((unsignedShort22 & 31) + 96)};
                    while (i6 < 3) {
                    }
                    str = new String(cArr2);
                    leafBoxOfType = containerBoxOfType42.getLeafBoxOfType(1937011556);
                    if (leafBoxOfType != null) {
                    }
                    function2 = function;
                    track = null;
                }
                Track trackCopyWithFormat = (Track) function2.apply(track);
                if (trackCopyWithFormat == null) {
                    arrayList = arrayList6;
                    arrayList5 = arrayList7;
                } else {
                    Format format3 = trackCopyWithFormat.format;
                    Mp4Box$ContainerBox containerBoxOfType5 = mp4Box$ContainerBox3.getContainerBoxOfType(1835297121);
                    containerBoxOfType5.getClass();
                    Mp4Box$ContainerBox containerBoxOfType6 = containerBoxOfType5.getContainerBoxOfType(1835626086);
                    containerBoxOfType6.getClass();
                    Mp4Box$ContainerBox containerBoxOfType7 = containerBoxOfType6.getContainerBoxOfType(1937007212);
                    containerBoxOfType7.getClass();
                    Mp4Box$LeafBox leafBoxOfType7 = containerBoxOfType7.getLeafBoxOfType(1937011578);
                    if (leafBoxOfType7 != null) {
                        stz2SampleSizeBox = new Huffman.Node(leafBoxOfType7, format3);
                    } else {
                        Mp4Box$LeafBox leafBoxOfType8 = containerBoxOfType7.getLeafBoxOfType(1937013298);
                        if (leafBoxOfType8 == null) {
                            throw ParserException.createForMalformedContainer(null, "Track has no sample table size information");
                        }
                        stz2SampleSizeBox = new Stz2SampleSizeBox(leafBoxOfType8);
                    }
                    int sampleCount = stz2SampleSizeBox.getSampleCount();
                    if (sampleCount == 0) {
                        arrayList5 = arrayList7;
                        trackSampleTable = new TrackSampleTable(trackCopyWithFormat, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                        arrayList = arrayList6;
                    } else {
                        if (trackCopyWithFormat.type == 2) {
                            long j13 = trackCopyWithFormat.mediaDurationUs;
                            if (j13 > j2) {
                                Format.Builder builderBuildUpon2 = format3.buildUpon();
                                builderBuildUpon2.frameRate = sampleCount / (j13 / 1000000.0f);
                                trackCopyWithFormat = trackCopyWithFormat.copyWithFormat(new Format(builderBuildUpon2));
                            }
                        }
                        Format format4 = trackCopyWithFormat.format;
                        Mp4Box$LeafBox leafBoxOfType9 = containerBoxOfType7.getLeafBoxOfType(1937007471);
                        if (leafBoxOfType9 == null) {
                            leafBoxOfType9 = containerBoxOfType7.getLeafBoxOfType(1668232756);
                            leafBoxOfType9.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ParsableByteArray parsableByteArray5 = leafBoxOfType9.data;
                        Mp4Box$LeafBox leafBoxOfType10 = containerBoxOfType7.getLeafBoxOfType(1937011555);
                        leafBoxOfType10.getClass();
                        ParsableByteArray parsableByteArray6 = leafBoxOfType10.data;
                        Mp4Box$LeafBox leafBoxOfType11 = containerBoxOfType7.getLeafBoxOfType(1937011827);
                        leafBoxOfType11.getClass();
                        ParsableByteArray parsableByteArray7 = leafBoxOfType11.data;
                        Mp4Box$LeafBox leafBoxOfType12 = containerBoxOfType7.getLeafBoxOfType(1937011571);
                        ParsableByteArray parsableByteArray8 = leafBoxOfType12 != null ? leafBoxOfType12.data : null;
                        Mp4Box$LeafBox leafBoxOfType13 = containerBoxOfType7.getLeafBoxOfType(1668576371);
                        ParsableByteArray parsableByteArray9 = leafBoxOfType13 != null ? leafBoxOfType13.data : null;
                        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray6, parsableByteArray5, z4);
                        parsableByteArray7.setPosition(12);
                        int unsignedIntToInt5 = parsableByteArray7.readUnsignedIntToInt() - 1;
                        int unsignedIntToInt6 = parsableByteArray7.readUnsignedIntToInt();
                        arrayList = arrayList6;
                        int unsignedIntToInt7 = parsableByteArray7.readUnsignedIntToInt();
                        if (parsableByteArray9 != null) {
                            parsableByteArray9.setPosition(12);
                            unsignedIntToInt = parsableByteArray9.readUnsignedIntToInt();
                        } else {
                            unsignedIntToInt = 0;
                        }
                        if (parsableByteArray8 != null) {
                            parsableByteArray8.setPosition(12);
                            unsignedIntToInt2 = parsableByteArray8.readUnsignedIntToInt();
                            if (unsignedIntToInt2 > 0) {
                                unsignedIntToInt3 = parsableByteArray8.readUnsignedIntToInt() - 1;
                                int fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
                                ParsableByteArray parsableByteArray10 = parsableByteArray9;
                                String str4 = format4.sampleMimeType;
                                z5 = fixedSampleSize == -1 && ("audio/raw".equals(str4) || "audio/g711-mlaw".equals(str4) || "audio/g711-alaw".equals(str4)) && unsignedIntToInt5 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0;
                                ArrayList arrayList8 = new ArrayList();
                                boolean z8 = parsableByteArray8 != null;
                                if (z5) {
                                    long[] jArr9 = z3 ? new long[0] : new long[sampleCount];
                                    int[] iArrCopyOf2 = z3 ? new int[0] : new int[sampleCount];
                                    SampleSizeBox sampleSizeBox = stz2SampleSizeBox;
                                    long[] jArr10 = z3 ? new long[0] : new long[sampleCount];
                                    int i30 = unsignedIntToInt2;
                                    int[] iArr4 = z3 ? new int[0] : new int[sampleCount];
                                    arrayList2 = arrayList7;
                                    int i31 = unsignedIntToInt5;
                                    int i32 = unsignedIntToInt;
                                    int i33 = unsignedIntToInt7;
                                    int i34 = i30;
                                    long j14 = j2;
                                    long j15 = j14;
                                    long j16 = j15;
                                    int i35 = 0;
                                    int i36 = 0;
                                    int i37 = 0;
                                    int unsignedIntToInt8 = 0;
                                    int i38 = unsignedIntToInt6;
                                    int unsignedIntToInt9 = unsignedIntToInt3;
                                    ParsableByteArray parsableByteArray11 = parsableByteArray8;
                                    int i39 = 0;
                                    while (true) {
                                        if (i39 >= sampleCount) {
                                            arrayList3 = arrayList8;
                                            jArr3 = jArr9;
                                            jArr4 = jArr10;
                                            iArrCopyOf = iArr4;
                                            i7 = i37;
                                            break;
                                        }
                                        boolean zMoveNext = true;
                                        while (i37 == 0) {
                                            zMoveNext = chunkIterator.moveNext();
                                            if (!zMoveNext) {
                                                break;
                                            }
                                            j16 = chunkIterator.offset;
                                            i37 = chunkIterator.numSamples;
                                            arrayList8 = arrayList8;
                                            i33 = i33;
                                        }
                                        int i40 = i33;
                                        ArrayList arrayList9 = arrayList8;
                                        if (zMoveNext) {
                                            if (parsableByteArray10 != null) {
                                                while (unsignedIntToInt8 == 0 && i32 > 0) {
                                                    unsignedIntToInt8 = parsableByteArray10.readUnsignedIntToInt();
                                                    i36 = parsableByteArray10.readInt();
                                                    i32--;
                                                }
                                                unsignedIntToInt8--;
                                            }
                                            int nextSampleSize = sampleSizeBox.readNextSampleSize();
                                            int i41 = sampleCount;
                                            long j17 = nextSampleSize;
                                            j15 += j17;
                                            if (nextSampleSize > i35) {
                                                i35 = nextSampleSize;
                                            }
                                            if (z3) {
                                                i10 = i35;
                                                iArr2 = iArrCopyOf2;
                                            } else {
                                                jArr9[i39] = j16;
                                                iArrCopyOf2[i39] = nextSampleSize;
                                                i10 = i35;
                                                iArr2 = iArrCopyOf2;
                                                jArr10[i39] = j14 + i36;
                                                iArr4[i39] = parsableByteArray11 == null ? 1 : 0;
                                                if (i39 == unsignedIntToInt9) {
                                                    iArr4[i39] = 1;
                                                    arrayList4 = arrayList9;
                                                    arrayList4.add(Integer.valueOf(i39));
                                                }
                                                if (parsableByteArray11 != null && i39 == unsignedIntToInt9 && i34 - 1 > 0) {
                                                    unsignedIntToInt9 = parsableByteArray11.readUnsignedIntToInt() - 1;
                                                }
                                                int i42 = i36;
                                                int i43 = i40;
                                                ArrayList arrayList10 = arrayList4;
                                                j14 += i43;
                                                i38--;
                                                if (i38 != 0 && i31 > 0) {
                                                    int unsignedIntToInt10 = parsableByteArray7.readUnsignedIntToInt();
                                                    int i44 = parsableByteArray7.readInt();
                                                    i31--;
                                                    i38 = unsignedIntToInt10;
                                                    i43 = i44;
                                                }
                                                j16 += j17;
                                                i37--;
                                                i39++;
                                                iArrCopyOf2 = iArr2;
                                                sampleCount = i41;
                                                i36 = i42;
                                                arrayList8 = arrayList10;
                                                i33 = i43;
                                                i35 = i10;
                                            }
                                            arrayList4 = arrayList9;
                                            if (parsableByteArray11 != null) {
                                                unsignedIntToInt9 = parsableByteArray11.readUnsignedIntToInt() - 1;
                                            }
                                            int i422 = i36;
                                            int i432 = i40;
                                            ArrayList arrayList102 = arrayList4;
                                            j14 += i432;
                                            i38--;
                                            if (i38 != 0) {
                                            }
                                            j16 += j17;
                                            i37--;
                                            i39++;
                                            iArrCopyOf2 = iArr2;
                                            sampleCount = i41;
                                            i36 = i422;
                                            arrayList8 = arrayList102;
                                            i33 = i432;
                                            i35 = i10;
                                        } else {
                                            Log.w("BoxParsers", "Unexpected end of chunk data");
                                            if (z3) {
                                                jArr3 = jArr9;
                                                iArrCopyOf = iArr4;
                                                sampleCount = i39;
                                                i7 = i37;
                                                arrayList3 = arrayList9;
                                                jArr4 = jArr10;
                                            } else {
                                                long[] jArrCopyOf = Arrays.copyOf(jArr9, i39);
                                                iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i39);
                                                long[] jArrCopyOf2 = Arrays.copyOf(jArr10, i39);
                                                jArr3 = jArrCopyOf;
                                                iArrCopyOf = Arrays.copyOf(iArr4, i39);
                                                sampleCount = i39;
                                                i7 = i37;
                                                arrayList3 = arrayList9;
                                                jArr4 = jArrCopyOf2;
                                            }
                                        }
                                    }
                                    long j18 = j14 + i36;
                                    if (parsableByteArray10 != null) {
                                        while (i32 > 0) {
                                            if (parsableByteArray10.readUnsignedIntToInt() != 0) {
                                                z6 = false;
                                                break;
                                            }
                                            parsableByteArray10.readInt();
                                            i32--;
                                        }
                                        z6 = true;
                                        if (i34 == 0 || i38 != 0 || i7 != 0 || i31 != 0 || unsignedIntToInt8 != 0 || !z6) {
                                            StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                            sb.append(trackCopyWithFormat.id);
                                            sb.append(": remainingSynchronizationSamples ");
                                            sb.append(i34);
                                            sb.append(", remainingSamplesAtTimestampDelta ");
                                            sb.append(i38);
                                            sb.append(", remainingSamplesInChunk ");
                                            sb.append(i7);
                                            sb.append(", remainingTimestampDeltaChanges ");
                                            sb.append(i31);
                                            sb.append(", remainingSamplesAtTimestampOffset ");
                                            sb.append(unsignedIntToInt8);
                                            sb.append(z6 ? ", ctts invalid" : "");
                                            Log.w("BoxParsers", sb.toString());
                                        }
                                        i8 = i35;
                                        iArr = iArrCopyOf2;
                                        i9 = sampleCount;
                                        j6 = j18;
                                        j7 = j15;
                                    } else {
                                        z6 = true;
                                        if (i34 == 0) {
                                            StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                            sb2.append(trackCopyWithFormat.id);
                                            sb2.append(": remainingSynchronizationSamples ");
                                            sb2.append(i34);
                                            sb2.append(", remainingSamplesAtTimestampDelta ");
                                            sb2.append(i38);
                                            sb2.append(", remainingSamplesInChunk ");
                                            sb2.append(i7);
                                            sb2.append(", remainingTimestampDeltaChanges ");
                                            sb2.append(i31);
                                            sb2.append(", remainingSamplesAtTimestampOffset ");
                                            sb2.append(unsignedIntToInt8);
                                            sb2.append(z6 ? ", ctts invalid" : "");
                                            Log.w("BoxParsers", sb2.toString());
                                            i8 = i35;
                                            iArr = iArrCopyOf2;
                                            i9 = sampleCount;
                                            j6 = j18;
                                            j7 = j15;
                                        }
                                    }
                                } else {
                                    int i45 = chunkIterator.length;
                                    long[] jArr11 = new long[i45];
                                    int[] iArr5 = new int[i45];
                                    while (chunkIterator.moveNext()) {
                                        int i46 = chunkIterator.index;
                                        jArr11[i46] = chunkIterator.offset;
                                        iArr5[i46] = chunkIterator.numSamples;
                                    }
                                    long j19 = unsignedIntToInt7;
                                    int i47 = 8192 / fixedSampleSize;
                                    int iCeilDivide = 0;
                                    for (int i48 = 0; i48 < i45; i48++) {
                                        iCeilDivide += Util.ceilDivide(iArr5[i48], i47);
                                    }
                                    jArr3 = new long[iCeilDivide];
                                    int[] iArr6 = new int[iCeilDivide];
                                    jArr4 = new long[iCeilDivide];
                                    iArrCopyOf = new int[iCeilDivide];
                                    int i49 = 0;
                                    int i50 = 0;
                                    int i51 = 0;
                                    int i52 = 0;
                                    int i53 = 0;
                                    while (i49 < i45) {
                                        int i54 = iArr5[i49];
                                        long j20 = jArr11[i49];
                                        int i55 = i53;
                                        int i56 = i49;
                                        int i57 = i52;
                                        int i58 = i55;
                                        int i59 = i45;
                                        int i60 = i54;
                                        while (i60 > 0) {
                                            int iMin = Math.min(i47, i60);
                                            jArr3[i58] = j20;
                                            int i61 = i47;
                                            int i62 = fixedSampleSize * iMin;
                                            iArr6[i58] = i62;
                                            i51 += i62;
                                            int iMax = Math.max(i57, i62);
                                            jArr4[i58] = i50 * j19;
                                            iArrCopyOf[i58] = 1;
                                            j20 += iArr6[i58];
                                            i50 += iMin;
                                            i60 -= iMin;
                                            i58++;
                                            i47 = i61;
                                            i57 = iMax;
                                        }
                                        int i63 = i47;
                                        int i64 = i56 + 1;
                                        i53 = i58;
                                        i45 = i59;
                                        i52 = i57;
                                        i49 = i64;
                                        i47 = i63;
                                    }
                                    long j21 = j19 * i50;
                                    j7 = i51;
                                    if (z3) {
                                        jArr3 = new long[0];
                                    }
                                    if (z3) {
                                        iArr6 = new int[0];
                                    }
                                    if (z3) {
                                        jArr4 = new long[0];
                                    }
                                    if (z3) {
                                        iArrCopyOf = new int[0];
                                    }
                                    arrayList2 = arrayList7;
                                    arrayList3 = arrayList8;
                                    j6 = j21;
                                    i9 = iCeilDivide;
                                    iArr = iArr6;
                                    i8 = i52;
                                }
                                long[] jArr12 = jArr3;
                                int[] iArr7 = iArrCopyOf;
                                j8 = trackCopyWithFormat.mediaDurationUs;
                                if (j8 > j2) {
                                    long jScaleLargeValue4 = Util.scaleLargeValue(j7 * 8, 1000000L, j8, RoundingMode.HALF_DOWN);
                                    if (jScaleLargeValue4 > j2 && jScaleLargeValue4 < 2147483647L) {
                                        Format.Builder builderBuildUpon3 = format4.buildUpon();
                                        builderBuildUpon3.averageBitrate = (int) jScaleLargeValue4;
                                        trackCopyWithFormat = trackCopyWithFormat.copyWithFormat(new Format(builderBuildUpon3));
                                    }
                                }
                                int i65 = trackCopyWithFormat.type;
                                long j22 = trackCopyWithFormat.timescale;
                                Format format5 = trackCopyWithFormat.format;
                                long[] jArr13 = trackCopyWithFormat.editListMediaTimes;
                                jArr5 = trackCopyWithFormat.editListDurations;
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jScaleLargeValue5 = Util.scaleLargeValue(j6, 1000000L, j22, roundingMode);
                                int[] array = StringsKt__IndentKt.toArray(arrayList3);
                                if (jArr5 != null) {
                                    if (!z3) {
                                        Util.scaleLargeTimestampsInPlace(jArr4, j22);
                                    }
                                    trackSampleTable2 = new TrackSampleTable(trackCopyWithFormat, jArr12, iArr, i8, jArr4, iArr7, array, z8, jScaleLargeValue5, i9);
                                } else {
                                    long[] jArr14 = jArr4;
                                    if (z3) {
                                        jArr13.getClass();
                                        if (jArr5.length == 1 && jArr5[0] == j2) {
                                            jScaleLargeValue3 = Util.scaleLargeValue(j6 - jArr13[0], 1000000L, trackCopyWithFormat.timescale, roundingMode);
                                        } else {
                                            for (int i66 = 0; i66 < jArr5.length; i66++) {
                                                if (jArr13[i66] != -1) {
                                                    j2 += jArr5[i66];
                                                }
                                            }
                                            jScaleLargeValue3 = Util.scaleLargeValue(j2, 1000000L, trackCopyWithFormat.movieTimescale, RoundingMode.DOWN);
                                        }
                                        trackSampleTable2 = new TrackSampleTable(trackCopyWithFormat, jArr12, iArr, i8, jArr14, iArr7, array, z8, jScaleLargeValue3, i9);
                                    } else {
                                        if (jArr5.length == 1 && i65 == 1 && jArr14.length >= 2) {
                                            jArr13.getClass();
                                            long j23 = jArr13[0];
                                            j10 = -1;
                                            long jScaleLargeValue6 = j23 + Util.scaleLargeValue(jArr5[0], trackCopyWithFormat.timescale, trackCopyWithFormat.movieTimescale, roundingMode);
                                            int length = jArr14.length - 1;
                                            int iConstrainValue = Util.constrainValue(4, 0, length);
                                            int iConstrainValue2 = Util.constrainValue(jArr14.length - 4, 0, length);
                                            if (jArr14[0] > j23 || j23 >= jArr14[iConstrainValue] || jArr14[iConstrainValue2] >= jScaleLargeValue6 || jScaleLargeValue6 > 2 + j6) {
                                                j9 = j6;
                                            } else {
                                                long jMax = Math.max(j2, j6 - jScaleLargeValue6);
                                                j9 = j6;
                                                long jScaleLargeValue7 = Util.scaleLargeValue(j23 - jArr14[0], format5.sampleRate, trackCopyWithFormat.timescale, roundingMode);
                                                long jScaleLargeValue8 = Util.scaleLargeValue(jMax, format5.sampleRate, trackCopyWithFormat.timescale, roundingMode);
                                                if ((jScaleLargeValue7 != j2 || jScaleLargeValue8 != j2) && jScaleLargeValue7 <= 2147483647L && jScaleLargeValue8 <= 2147483647L) {
                                                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeValue7;
                                                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeValue8;
                                                    Util.scaleLargeTimestampsInPlace(jArr14, j22);
                                                    trackSampleTable2 = new TrackSampleTable(trackCopyWithFormat, jArr12, iArr, i8, jArr14, iArr7, array, z8, Util.scaleLargeValue(jArr5[0], 1000000L, trackCopyWithFormat.movieTimescale, roundingMode), i9);
                                                }
                                            }
                                        } else {
                                            j9 = j6;
                                            j10 = -1;
                                        }
                                        int i67 = 1;
                                        if (jArr5.length == 1) {
                                            if (jArr5[0] == 0) {
                                                jArr13.getClass();
                                                long j24 = jArr13[0];
                                                for (int i68 = 0; i68 < jArr14.length; i68++) {
                                                    jArr14[i68] = Util.scaleLargeValue(jArr14[i68] - j24, 1000000L, trackCopyWithFormat.timescale, RoundingMode.DOWN);
                                                }
                                                trackSampleTable2 = new TrackSampleTable(trackCopyWithFormat, jArr12, iArr, i8, jArr14, iArr7, array, z8, Util.scaleLargeValue(j9 - j24, 1000000L, trackCopyWithFormat.timescale, RoundingMode.DOWN), i9);
                                            } else {
                                                i67 = 1;
                                            }
                                        }
                                        int[] iArr8 = iArr;
                                        int i69 = i9;
                                        boolean z9 = i65 == i67;
                                        int[] iArr9 = new int[jArr5.length];
                                        int[] iArr10 = new int[jArr5.length];
                                        jArr13.getClass();
                                        int i70 = 0;
                                        int i71 = 0;
                                        boolean z10 = false;
                                        int i72 = 0;
                                        while (i71 < jArr5.length) {
                                            int[] iArr11 = iArr9;
                                            long j25 = jArr13[i71];
                                            if (j25 != j10) {
                                                iArr3 = iArr10;
                                                i11 = i71;
                                                long jScaleLargeValue9 = Util.scaleLargeValue(jArr5[i71], trackCopyWithFormat.timescale, trackCopyWithFormat.movieTimescale, RoundingMode.DOWN) + j25;
                                                boolean z11 = z10;
                                                iArr11[i11] = Util.binarySearchFloor(jArr14, j25, true);
                                                int iBinarySearchCeil = Util.binarySearchCeil(jArr14, jScaleLargeValue9, z9);
                                                z7 = z9;
                                                int i73 = iBinarySearchCeil - 1;
                                                int i74 = 0;
                                                while (iBinarySearchCeil < jArr14.length) {
                                                    if (jArr14[iBinarySearchCeil] >= jScaleLargeValue9) {
                                                        i74++;
                                                        if (i74 > format5.maxNumReorderSamples) {
                                                            break;
                                                        }
                                                    } else {
                                                        i73 = iBinarySearchCeil;
                                                    }
                                                    iBinarySearchCeil++;
                                                }
                                                iArr3[i11] = i73 + 1;
                                                int i75 = iArr11[i11];
                                                while (true) {
                                                    i12 = iArr11[i11];
                                                    if (i12 <= 0 || (iArr7[i12] & 1) != 0) {
                                                        break;
                                                    }
                                                    iArr11[i11] = i12 - 1;
                                                }
                                                if (i12 == 0 && (iArr7[0] & 1) == 0) {
                                                    iArr11[i11] = i75;
                                                    while (true) {
                                                        int i76 = iArr11[i11];
                                                        if (i76 >= iArr3[i11] || (iArr7[i76] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr11[i11] = i76 + 1;
                                                    }
                                                }
                                                int i77 = iArr3[i11];
                                                int i78 = iArr11[i11];
                                                int i79 = (i77 - i78) + i72;
                                                z10 = z11 | (i70 != i78);
                                                i72 = i79;
                                                i70 = i77;
                                            } else {
                                                z7 = z9;
                                                iArr3 = iArr10;
                                                i11 = i71;
                                            }
                                            i71 = i11 + 1;
                                            iArr9 = iArr11;
                                            iArr10 = iArr3;
                                            z9 = z7;
                                        }
                                        int[] iArr12 = iArr9;
                                        int[] iArr13 = iArr10;
                                        boolean z12 = z10 | (i72 != i69);
                                        long[] jArr15 = z12 ? new long[i72] : jArr12;
                                        int[] iArr14 = z12 ? new int[i72] : iArr8;
                                        if (z12) {
                                            i8 = 0;
                                        }
                                        int[] iArr15 = z12 ? new int[i72] : iArr7;
                                        ArrayList arrayList11 = z12 ? new ArrayList() : arrayList3;
                                        long[] jArr16 = new long[i72];
                                        int i80 = 0;
                                        boolean z13 = false;
                                        int i81 = 0;
                                        int i82 = i8;
                                        long j26 = 0;
                                        while (i80 < jArr5.length) {
                                            long j27 = jArr13[i80];
                                            int i83 = iArr12[i80];
                                            Format format6 = format5;
                                            int i84 = iArr13[i80];
                                            long[] jArr17 = jArr5;
                                            if (z12) {
                                                int i85 = i84 - i83;
                                                System.arraycopy(jArr12, i83, jArr15, i81, i85);
                                                System.arraycopy(iArr8, i83, iArr14, i81, i85);
                                                System.arraycopy(iArr7, i83, iArr15, i81, i85);
                                            }
                                            int i86 = i82;
                                            while (i83 < i84) {
                                                int i87 = i83;
                                                int i88 = i84;
                                                long j28 = trackCopyWithFormat.movieTimescale;
                                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                long jScaleLargeValue10 = Util.scaleLargeValue(j26, 1000000L, j28, roundingMode2);
                                                long jScaleLargeValue11 = Util.scaleLargeValue(jArr14[i87] - j27, 1000000L, trackCopyWithFormat.timescale, roundingMode2);
                                                if (jScaleLargeValue11 < 0) {
                                                    z13 = true;
                                                }
                                                jArr16[i81] = jScaleLargeValue10 + jScaleLargeValue11;
                                                if (z12 && iArr14[i81] > i86) {
                                                    i86 = iArr8[i87];
                                                }
                                                if (z12 && !z8 && (iArr15[i81] & 1) != 0) {
                                                    arrayList11.add(Integer.valueOf(i81));
                                                }
                                                i81++;
                                                i83 = i87 + 1;
                                                i84 = i88;
                                            }
                                            j26 += jArr17[i80];
                                            i80++;
                                            i82 = i86;
                                            format5 = format6;
                                            jArr5 = jArr17;
                                        }
                                        Format format7 = format5;
                                        long jScaleLargeValue12 = Util.scaleLargeValue(j26, 1000000L, trackCopyWithFormat.movieTimescale, RoundingMode.DOWN);
                                        if (z13) {
                                            Format.Builder builderBuildUpon4 = format7.buildUpon();
                                            builderBuildUpon4.hasPrerollSamples = true;
                                            trackCopyWithFormat = trackCopyWithFormat.copyWithFormat(new Format(builderBuildUpon4));
                                        }
                                        trackSampleTable = new TrackSampleTable(trackCopyWithFormat, jArr15, iArr14, i82, jArr16, iArr15, StringsKt__IndentKt.toArray(arrayList11), z8, jScaleLargeValue12, jArr15.length);
                                        arrayList5 = arrayList2;
                                    }
                                }
                                trackSampleTable = trackSampleTable2;
                                arrayList5 = arrayList2;
                            } else {
                                parsableByteArray8 = null;
                            }
                        } else {
                            unsignedIntToInt2 = 0;
                        }
                        unsignedIntToInt3 = -1;
                        int fixedSampleSize2 = stz2SampleSizeBox.getFixedSampleSize();
                        ParsableByteArray parsableByteArray102 = parsableByteArray9;
                        String str42 = format4.sampleMimeType;
                        if (fixedSampleSize2 == -1) {
                            ArrayList arrayList82 = new ArrayList();
                            if (parsableByteArray8 != null) {
                            }
                            if (z5) {
                            }
                            long[] jArr122 = jArr3;
                            int[] iArr72 = iArrCopyOf;
                            j8 = trackCopyWithFormat.mediaDurationUs;
                            if (j8 > j2) {
                            }
                            int i652 = trackCopyWithFormat.type;
                            long j222 = trackCopyWithFormat.timescale;
                            Format format52 = trackCopyWithFormat.format;
                            long[] jArr132 = trackCopyWithFormat.editListMediaTimes;
                            jArr5 = trackCopyWithFormat.editListDurations;
                            RoundingMode roundingMode3 = RoundingMode.DOWN;
                            long jScaleLargeValue52 = Util.scaleLargeValue(j6, 1000000L, j222, roundingMode3);
                            int[] array2 = StringsKt__IndentKt.toArray(arrayList3);
                            if (jArr5 != null) {
                            }
                            trackSampleTable = trackSampleTable2;
                            arrayList5 = arrayList2;
                        }
                    }
                    arrayList5.add(trackSampleTable);
                }
            }
            i13 = i + 1;
            mp4Box$ContainerBox2 = mp4Box$ContainerBox;
            arrayList7 = arrayList5;
            arrayList6 = arrayList;
        }
        return arrayList7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b1, code lost:
    
        r1.setPosition(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b9, code lost:
    
        r0 = 16777215 & r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01c0, code lost:
    
        if (r0 != 6516084) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c2, code lost:
    
        r0 = r1.readInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01cd, code lost:
    
        if (r1.readInt() != 1684108385) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01cf, code lost:
    
        r1.skipBytes(8);
        r0 = r1.readNullTerminatedString(r0 - 16);
        r8 = new androidx.media3.extractor.metadata.id3.CommentFrame("und", r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01e5, code lost:
    
        androidx.media3.common.util.Log.w("MetadataUtil", "Failed to parse comment attribute: ".concat(androidx.media3.decoder.Buffer.getBoxTypeString(r13)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01f6, code lost:
    
        if (r0 == 7233901) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01fb, code lost:
    
        if (r0 != 7631467) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0202, code lost:
    
        if (r0 == 6516589) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0207, code lost:
    
        if (r0 != 7828084) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x020e, code lost:
    
        if (r0 != 6578553) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0210, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x021a, code lost:
    
        if (r0 != 4280916) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x021c, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0226, code lost:
    
        if (r0 != 7630703) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0228, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0232, code lost:
    
        if (r0 != 6384738) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0234, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        r1.setPosition(r7);
        r7 = r7 + r13;
        r1.skipBytes(r0);
        r6 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x023f, code lost:
    
        if (r0 != 7108978) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0241, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x024c, code lost:
    
        if (r0 != 6776174) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x024e, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0257, code lost:
    
        if (r0 != 6779504) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0259, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0050, code lost:
    
        r13 = r1.position;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0264, code lost:
    
        if (r0 != 7173742) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0266, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "MVNM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0271, code lost:
    
        if (r0 != 7173737) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0273, code lost:
    
        r0 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r13, "MVIN", r1, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x027a, code lost:
    
        r1.setPosition(r15);
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x027f, code lost:
    
        androidx.media3.common.util.Log.d("Skipped unknown metadata entry: ".concat(androidx.media3.decoder.Buffer.getBoxTypeString(r13)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x028a, code lost:
    
        r1.setPosition(r15);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x028f, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0297, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r13 >= r7) goto L237;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x029f, code lost:
    
        if (r8 == null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02a1, code lost:
    
        r6.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02a4, code lost:
    
        r3 = false;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02aa, code lost:
    
        r1.setPosition(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ad, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02b2, code lost:
    
        if (r6.isEmpty() == false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02b4, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02b6, code lost:
    
        r12 = new androidx.media3.common.Metadata(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        r15 = r1.readInt() + r13;
        r13 = r1.readInt();
        r0 = (r13 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
    
        if (r0 == 169) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        if (r0 != 253) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0075, code lost:
    
        if (r13 != 1735291493) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        r0 = androidx.media3.extractor.metadata.id3.Id3Util.resolveV1Genre(androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r1) - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0080, code lost:
    
        if (r0 == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        r8 = new androidx.media3.extractor.metadata.id3.TextInformationFrame("TCON", r12, com.google.common.collect.ImmutableList.of((java.lang.Object) r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
    
        androidx.media3.common.util.Log.w("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        r1.setPosition(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        if (r13 != 1684632427) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseIndexAndCountAttribute(r13, r1, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        if (r13 != 1953655662) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ac, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseIndexAndCountAttribute(r13, r1, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b6, code lost:
    
        if (r13 != 1953329263) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b8, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r13, "TBPM", r1, true, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c2, code lost:
    
        if (r13 != 1668311404) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c4, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r13, "TCMP", r1, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        if (r13 != 1668249202) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d0, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseCoverArt(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
    
        if (r13 != 1631670868) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e4, code lost:
    
        if (r13 != 1936682605) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e6, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
    
        if (r13 != 1936679276) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fc, code lost:
    
        if (r13 != 1936679282) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fe, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0108, code lost:
    
        if (r13 != 1936679265) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010a, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0114, code lost:
    
        if (r13 != 1936679791) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0116, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0121, code lost:
    
        if (r13 != 1920233063) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0123, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r13, "ITUNESADVISORY", r1, r3, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012e, code lost:
    
        if (r13 != 1885823344) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0130, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseIntegerAttribute(r13, "ITUNESGAPLESS", r1, r3, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x013b, code lost:
    
        if (r13 != 1936683886) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x013d, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0148, code lost:
    
        if (r13 != 1953919848) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014a, code lost:
    
        r8 = androidx.media3.extractor.mp4.Sniffer.parseTextAttribute(r13, r1, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0155, code lost:
    
        if (r13 != 757935405) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0157, code lost:
    
        r0 = r12;
        r8 = r0;
        r9 = -1;
        r10 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015b, code lost:
    
        r13 = r1.position;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015d, code lost:
    
        if (r13 >= r15) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x015f, code lost:
    
        r14 = r1.readInt();
        r12 = r1.readInt();
        r1.skipBytes(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016e, code lost:
    
        if (r12 != 1835360622) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0170, code lost:
    
        r0 = r1.readNullTerminatedString(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
    
        if (r12 != 1851878757) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017c, code lost:
    
        r8 = r1.readNullTerminatedString(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0186, code lost:
    
        if (r12 != 1684108385) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0188, code lost:
    
        r9 = r13;
        r10 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x018a, code lost:
    
        r1.skipBytes(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0192, code lost:
    
        if (r0 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0194, code lost:
    
        if (r8 == null) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0197, code lost:
    
        if (r9 != (-1)) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019a, code lost:
    
        r1.setPosition(r9);
        r1.skipBytes(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01ad, code lost:
    
        r8 = new androidx.media3.extractor.metadata.id3.InternalFrame(r0, r8, r1.readNullTerminatedString(r10 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b0, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0357  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Metadata parseUdta(Mp4Box$LeafBox mp4Box$LeafBox) {
        int i;
        boolean z;
        Metadata metadata;
        Mp4LocationData mp4LocationData;
        Metadata.Entry[] entryArr;
        Metadata metadata2;
        int unsignedFixedPoint1616;
        Metadata metadata3;
        ParsableByteArray parsableByteArray = mp4Box$LeafBox.data;
        int i2 = 8;
        parsableByteArray.setPosition(8);
        boolean z2 = false;
        Metadata metadata4 = new Metadata(new Metadata.Entry[0]);
        while (parsableByteArray.bytesLeft() >= i2) {
            int i3 = parsableByteArray.position;
            int i4 = parsableByteArray.readInt();
            int i5 = parsableByteArray.readInt();
            String str = null;
            if (i5 == 1835365473) {
                parsableByteArray.setPosition(i3);
                int i6 = i3 + i4;
                parsableByteArray.skipBytes(i2);
                maybeSkipRemainingMetaBoxHeaderBytes(parsableByteArray);
                while (true) {
                    int i7 = parsableByteArray.position;
                    if (i7 >= i6) {
                        break;
                    }
                    int i8 = parsableByteArray.readInt();
                    if (parsableByteArray.readInt() == 1768715124) {
                        break;
                    }
                    parsableByteArray.setPosition(i7 + i8);
                    i2 = 8;
                    z2 = false;
                    str = null;
                }
                metadata4 = metadata4.copyWithAppendedEntriesFrom(metadata3);
                i = 8;
            } else if (i5 == 1936553057) {
                parsableByteArray.setPosition(i3);
                int i9 = i3 + i4;
                parsableByteArray.skipBytes(12);
                while (true) {
                    int i10 = parsableByteArray.position;
                    if (i10 >= i9) {
                        i = 8;
                        break;
                    }
                    int i11 = parsableByteArray.readInt();
                    if (parsableByteArray.readInt() == 1935766900) {
                        if (i11 >= 16) {
                            parsableByteArray.skipBytes(4);
                            int i12 = -1;
                            int i13 = 0;
                            for (int i14 = 0; i14 < 2; i14++) {
                                int unsignedByte = parsableByteArray.readUnsignedByte();
                                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                                if (unsignedByte == 0) {
                                    i12 = unsignedByte2;
                                } else if (unsignedByte == 1) {
                                    i13 = unsignedByte2;
                                }
                            }
                            if (i12 == 12) {
                                unsignedFixedPoint1616 = 240;
                            } else if (i12 == 13) {
                                unsignedFixedPoint1616 = 120;
                            } else if (i12 != 21) {
                                unsignedFixedPoint1616 = -2147483647;
                            } else {
                                i = 8;
                                if (parsableByteArray.bytesLeft() < 8 || parsableByteArray.position + 8 > i9) {
                                    unsignedFixedPoint1616 = -2147483647;
                                    if (unsignedFixedPoint1616 == -2147483647) {
                                        break;
                                    }
                                    metadata2 = new Metadata(new SmtaMetadataEntry(i13, unsignedFixedPoint1616));
                                } else {
                                    int i15 = parsableByteArray.readInt();
                                    int i16 = parsableByteArray.readInt();
                                    if (i15 >= 12 && i16 == 1936877170) {
                                        unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
                                    }
                                    if (unsignedFixedPoint1616 == -2147483647) {
                                    }
                                }
                                parsableByteArray.setPosition(i3 + i4);
                                i2 = i;
                                z2 = z;
                            }
                            i = 8;
                            if (unsignedFixedPoint1616 == -2147483647) {
                                break;
                            }
                        } else {
                            metadata2 = null;
                            i = 8;
                        }
                    } else {
                        parsableByteArray.setPosition(i10 + i11);
                    }
                }
                metadata2 = null;
                metadata4 = metadata4.copyWithAppendedEntriesFrom(metadata2);
            } else {
                i = 8;
                if (i5 == -1451722374) {
                    short s = parsableByteArray.readShort();
                    parsableByteArray.skipBytes(2);
                    String string = parsableByteArray.readString(s, StandardCharsets.UTF_8);
                    int iMax = Math.max(string.lastIndexOf(43), string.lastIndexOf(45));
                    try {
                        try {
                            mp4LocationData = new Mp4LocationData(Float.parseFloat(string.substring(0, iMax)), Float.parseFloat(string.substring(iMax, string.length() - 1)));
                            entryArr = new Metadata.Entry[1];
                            z = false;
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            z = false;
                        }
                        try {
                            entryArr[0] = mp4LocationData;
                            metadata = new Metadata(entryArr);
                        } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                            metadata = null;
                            metadata4 = metadata4.copyWithAppendedEntriesFrom(metadata);
                            parsableByteArray.setPosition(i3 + i4);
                            i2 = i;
                            z2 = z;
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                        z = false;
                    }
                    metadata4 = metadata4.copyWithAppendedEntriesFrom(metadata);
                }
                parsableByteArray.setPosition(i3 + i4);
                i2 = i;
                z2 = z;
            }
            z = false;
            parsableByteArray.setPosition(i3 + i4);
            i2 = i;
            z2 = z;
        }
        return metadata4;
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class StsdData implements FutureCallback {
        public Object format;
        public int nalUnitLengthFieldLength;
        public boolean requiredSampleTransformation;
        public final Object trackEncryptionBoxes;

        public StsdData(Context context, AndroidComposeView$$ExternalSyntheticLambda0 androidComposeView$$ExternalSyntheticLambda0) {
            this.trackEncryptionBoxes = androidComposeView$$ExternalSyntheticLambda0;
            this.nalUnitLengthFieldLength = 0;
            this.format = new GestureDetector(context, new GestureDetector.OnGestureListener() { // from class: androidx.compose.ui.platform.IndirectPointerNavigationGestureDetector$gestureDetector$1
                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onDown(MotionEvent motionEvent) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    BoxParser.StsdData stsdData = this.this$0;
                    AndroidComposeView$$ExternalSyntheticLambda0 androidComposeView$$ExternalSyntheticLambda02 = (AndroidComposeView$$ExternalSyntheticLambda0) stsdData.trackEncryptionBoxes;
                    if (!stsdData.requiredSampleTransformation) {
                        int i = stsdData.nalUnitLengthFieldLength;
                        if (i == 1) {
                            if (Math.abs(f) > Math.abs(f2)) {
                                ((FocusOwnerImpl) androidComposeView$$ExternalSyntheticLambda02.f$0.getFocusOwner()).m412moveFocusaToIllA(f > CropImageView.DEFAULT_ASPECT_RATIO ? 1 : 2, false);
                                return true;
                            }
                        } else if (i == 2 && Math.abs(f2) > Math.abs(f)) {
                            ((FocusOwnerImpl) androidComposeView$$ExternalSyntheticLambda02.f$0.getFocusOwner()).m412moveFocusaToIllA(f2 > CropImageView.DEFAULT_ASPECT_RATIO ? 1 : 2, false);
                        }
                    }
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent motionEvent) {
                    return true;
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent motionEvent) {
                }

                @Override // android.view.GestureDetector.OnGestureListener
                public final void onShowPress(MotionEvent motionEvent) {
                }
            });
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public void onFailure(Throwable th) {
            if (this.requiredSampleTransformation) {
                return;
            }
            Log.w("NotificationProvider", "Failed to load bitmap: " + th.getMessage());
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public void onSuccess(Object obj) {
            Bitmap bitmap = (Bitmap) obj;
            NotificationCompat$Builder notificationCompat$Builder = (NotificationCompat$Builder) this.trackEncryptionBoxes;
            if (this.requiredSampleTransformation) {
                return;
            }
            notificationCompat$Builder.setLargeIcon(bitmap);
            ((MediaNotification$Provider.Callback) this.format).onNotificationChanged(new PriorityQueue(this.nalUnitLengthFieldLength, notificationCompat$Builder.build()));
        }

        public StsdData(boolean z, int i, String str, Bundle bundle) {
            this.requiredSampleTransformation = z;
            this.nalUnitLengthFieldLength = i;
            this.trackEncryptionBoxes = str;
            this.format = bundle == null ? Bundle.EMPTY : bundle;
        }

        public StsdData(int i) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i];
            this.requiredSampleTransformation = false;
        }

        public StsdData(int i, NotificationCompat$Builder notificationCompat$Builder, MediaNotification$Provider.Callback callback) {
            this.nalUnitLengthFieldLength = i;
            this.trackEncryptionBoxes = notificationCompat$Builder;
            this.format = callback;
        }
    }
}
