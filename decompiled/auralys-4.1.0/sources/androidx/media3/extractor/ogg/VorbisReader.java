package androidx.media3.extractor.ogg;

import androidx.core.provider.CallbackWrapper;
import androidx.datastore.core.AtomicInt;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.VorbisBitArray;
import androidx.media3.extractor.VorbisUtil$Mode;
import androidx.media3.extractor.VorbisUtil$VorbisIdHeader;
import androidx.navigation.internal.NavGraphImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class VorbisReader extends StreamReader {
    public AtomicInt commentHeader;
    public int previousPacketBlockSize;
    public boolean seenFirstAudioPacket;
    public VorbisUtil$VorbisIdHeader vorbisIdHeader;
    public NavGraphImpl vorbisSetup;

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final void onSeekEnd(long j) {
        this.currentGranule = j;
        this.seenFirstAudioPacket = j != 0;
        VorbisUtil$VorbisIdHeader vorbisUtil$VorbisIdHeader = this.vorbisIdHeader;
        this.previousPacketBlockSize = vorbisUtil$VorbisIdHeader != null ? vorbisUtil$VorbisIdHeader.blockSize0 : 0;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final long preparePayload(ParsableByteArray parsableByteArray) {
        byte b = parsableByteArray.data[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        NavGraphImpl navGraphImpl = this.vorbisSetup;
        navGraphImpl.getClass();
        boolean z = ((VorbisUtil$Mode[]) navGraphImpl.startDestinationRoute)[(b >> 1) & (255 >>> (8 - navGraphImpl.startDestId))].blockFlag;
        VorbisUtil$VorbisIdHeader vorbisUtil$VorbisIdHeader = (VorbisUtil$VorbisIdHeader) navGraphImpl.graph;
        int i = !z ? vorbisUtil$VorbisIdHeader.blockSize0 : vorbisUtil$VorbisIdHeader.blockSize1;
        long j = this.seenFirstAudioPacket ? (this.previousPacketBlockSize + i) / 4 : 0;
        byte[] bArr = parsableByteArray.data;
        int length = bArr.length;
        int i2 = parsableByteArray.limit + 4;
        if (length < i2) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            parsableByteArray.reset(bArrCopyOf, bArrCopyOf.length);
        } else {
            parsableByteArray.setLimit(i2);
        }
        byte[] bArr2 = parsableByteArray.data;
        int i3 = parsableByteArray.limit;
        bArr2[i3 - 4] = (byte) (j & 255);
        bArr2[i3 - 3] = (byte) ((j >>> 8) & 255);
        bArr2[i3 - 2] = (byte) ((j >>> 16) & 255);
        bArr2[i3 - 1] = (byte) ((j >>> 24) & 255);
        this.seenFirstAudioPacket = true;
        this.previousPacketBlockSize = i;
        return j;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final boolean readHeaders(ParsableByteArray parsableByteArray, long j, CallbackWrapper callbackWrapper) throws ParserException {
        NavGraphImpl navGraphImpl;
        VorbisUtil$VorbisIdHeader vorbisUtil$VorbisIdHeader;
        long jFloor;
        if (this.vorbisSetup != null) {
            ((Format) callbackWrapper.mCallback).getClass();
            return false;
        }
        VorbisUtil$VorbisIdHeader vorbisUtil$VorbisIdHeader2 = this.vorbisIdHeader;
        int i = 4;
        if (vorbisUtil$VorbisIdHeader2 == null) {
            AacUtil.verifyVorbisHeaderCapturePattern(1, parsableByteArray, false);
            parsableByteArray.readLittleEndianUnsignedIntToInt();
            int unsignedByte = parsableByteArray.readUnsignedByte();
            int littleEndianUnsignedIntToInt = parsableByteArray.readLittleEndianUnsignedIntToInt();
            int littleEndianInt = parsableByteArray.readLittleEndianInt();
            int i2 = littleEndianInt <= 0 ? -1 : littleEndianInt;
            int littleEndianInt2 = parsableByteArray.readLittleEndianInt();
            int i3 = littleEndianInt2 <= 0 ? -1 : littleEndianInt2;
            parsableByteArray.readLittleEndianInt();
            int unsignedByte2 = parsableByteArray.readUnsignedByte();
            int iPow = (int) Math.pow(2.0d, unsignedByte2 & 15);
            int iPow2 = (int) Math.pow(2.0d, (unsignedByte2 & 240) >> 4);
            parsableByteArray.readUnsignedByte();
            this.vorbisIdHeader = new VorbisUtil$VorbisIdHeader(unsignedByte, littleEndianUnsignedIntToInt, i2, i3, iPow, iPow2, Arrays.copyOf(parsableByteArray.data, parsableByteArray.limit));
        } else {
            AtomicInt atomicInt = this.commentHeader;
            if (atomicInt == null) {
                this.commentHeader = AacUtil.readVorbisCommentHeader(parsableByteArray, true, true);
            } else {
                int i4 = parsableByteArray.limit;
                byte[] bArr = new byte[i4];
                System.arraycopy(parsableByteArray.data, 0, bArr, 0, i4);
                short s = vorbisUtil$VorbisIdHeader2.channels;
                int i5 = 5;
                AacUtil.verifyVorbisHeaderCapturePattern(5, parsableByteArray, false);
                int unsignedByte3 = parsableByteArray.readUnsignedByte() + 1;
                VorbisBitArray vorbisBitArray = new VorbisBitArray(parsableByteArray.data);
                int i6 = 8;
                vorbisBitArray.skipBits(parsableByteArray.position * 8);
                int i7 = 0;
                while (true) {
                    int i8 = i6;
                    int i9 = 16;
                    if (i7 >= unsignedByte3) {
                        VorbisUtil$VorbisIdHeader vorbisUtil$VorbisIdHeader3 = vorbisUtil$VorbisIdHeader2;
                        int i10 = 6;
                        int bits = vorbisBitArray.readBits(6) + 1;
                        for (int i11 = 0; i11 < bits; i11++) {
                            if (vorbisBitArray.readBits(16) != 0) {
                                throw ParserException.createForMalformedContainer(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i12 = 1;
                        int bits2 = vorbisBitArray.readBits(6) + 1;
                        int i13 = 0;
                        while (true) {
                            int i14 = 3;
                            if (i13 < bits2) {
                                int bits3 = vorbisBitArray.readBits(i9);
                                if (bits3 == 0) {
                                    int i15 = i8;
                                    vorbisBitArray.skipBits(i15);
                                    vorbisBitArray.skipBits(16);
                                    vorbisBitArray.skipBits(16);
                                    vorbisBitArray.skipBits(6);
                                    vorbisBitArray.skipBits(i15);
                                    int bits4 = vorbisBitArray.readBits(4) + 1;
                                    int i16 = 0;
                                    while (i16 < bits4) {
                                        vorbisBitArray.skipBits(i15);
                                        i16++;
                                        i15 = 8;
                                    }
                                } else {
                                    if (bits3 != i12) {
                                        throw ParserException.createForMalformedContainer(null, "floor type greater than 1 not decodable: " + bits3);
                                    }
                                    int bits5 = vorbisBitArray.readBits(5);
                                    int[] iArr = new int[bits5];
                                    int i17 = -1;
                                    for (int i18 = 0; i18 < bits5; i18++) {
                                        int bits6 = vorbisBitArray.readBits(4);
                                        iArr[i18] = bits6;
                                        if (bits6 > i17) {
                                            i17 = bits6;
                                        }
                                    }
                                    int i19 = i17 + 1;
                                    int[] iArr2 = new int[i19];
                                    int i20 = 0;
                                    while (i20 < i19) {
                                        iArr2[i20] = vorbisBitArray.readBits(i14) + 1;
                                        int bits7 = vorbisBitArray.readBits(2);
                                        int i21 = i8;
                                        if (bits7 > 0) {
                                            vorbisBitArray.skipBits(i21);
                                        }
                                        int i22 = i19;
                                        int i23 = 0;
                                        for (int i24 = 1; i23 < (i24 << bits7); i24 = 1) {
                                            vorbisBitArray.skipBits(i21);
                                            i23++;
                                            i21 = 8;
                                        }
                                        i20++;
                                        i19 = i22;
                                        i8 = 8;
                                        i14 = 3;
                                    }
                                    vorbisBitArray.skipBits(2);
                                    int bits8 = vorbisBitArray.readBits(4);
                                    int i25 = 0;
                                    int i26 = 0;
                                    for (int i27 = 0; i27 < bits5; i27++) {
                                        i25 += iArr2[iArr[i27]];
                                        while (i26 < i25) {
                                            vorbisBitArray.skipBits(bits8);
                                            i26++;
                                        }
                                    }
                                }
                                i13++;
                                i8 = 8;
                                i10 = 6;
                                i12 = 1;
                                i9 = 16;
                            } else {
                                int bits9 = vorbisBitArray.readBits(i10) + 1;
                                int i28 = 0;
                                while (i28 < bits9) {
                                    if (vorbisBitArray.readBits(16) > 2) {
                                        throw ParserException.createForMalformedContainer(null, "residueType greater than 2 is not decodable");
                                    }
                                    vorbisBitArray.skipBits(24);
                                    vorbisBitArray.skipBits(24);
                                    vorbisBitArray.skipBits(24);
                                    int bits10 = vorbisBitArray.readBits(i10) + 1;
                                    int i29 = 8;
                                    vorbisBitArray.skipBits(8);
                                    int[] iArr3 = new int[bits10];
                                    for (int i30 = 0; i30 < bits10; i30++) {
                                        iArr3[i30] = ((vorbisBitArray.readBit() ? vorbisBitArray.readBits(5) : 0) * 8) + vorbisBitArray.readBits(3);
                                    }
                                    int i31 = 0;
                                    while (i31 < bits10) {
                                        int i32 = 0;
                                        while (i32 < i29) {
                                            if ((iArr3[i31] & (1 << i32)) != 0) {
                                                vorbisBitArray.skipBits(i29);
                                            }
                                            i32++;
                                            i29 = 8;
                                        }
                                        i31++;
                                        i29 = 8;
                                    }
                                    i28++;
                                    i10 = 6;
                                }
                                int bits11 = vorbisBitArray.readBits(i10) + 1;
                                for (int i33 = 0; i33 < bits11; i33++) {
                                    int bits12 = vorbisBitArray.readBits(16);
                                    if (bits12 != 0) {
                                        Log.e("VorbisUtil", "mapping type other than 0 not supported: " + bits12);
                                    } else {
                                        int bits13 = vorbisBitArray.readBit() ? vorbisBitArray.readBits(4) + 1 : 1;
                                        if (vorbisBitArray.readBit()) {
                                            int bits14 = vorbisBitArray.readBits(8) + 1;
                                            for (int i34 = 0; i34 < bits14; i34++) {
                                                int i35 = s - 1;
                                                int i36 = 0;
                                                for (int i37 = i35; i37 > 0; i37 >>>= 1) {
                                                    i36++;
                                                }
                                                vorbisBitArray.skipBits(i36);
                                                int i38 = 0;
                                                while (i35 > 0) {
                                                    i38++;
                                                    i35 >>>= 1;
                                                }
                                                vorbisBitArray.skipBits(i38);
                                            }
                                        }
                                        if (vorbisBitArray.readBits(2) != 0) {
                                            throw ParserException.createForMalformedContainer(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (bits13 > 1) {
                                            for (int i39 = 0; i39 < s; i39++) {
                                                vorbisBitArray.skipBits(4);
                                            }
                                        }
                                        for (int i40 = 0; i40 < bits13; i40++) {
                                            vorbisBitArray.skipBits(8);
                                            vorbisBitArray.skipBits(8);
                                            vorbisBitArray.skipBits(8);
                                        }
                                    }
                                }
                                int bits15 = vorbisBitArray.readBits(6);
                                int i41 = bits15 + 1;
                                VorbisUtil$Mode[] vorbisUtil$ModeArr = new VorbisUtil$Mode[i41];
                                for (int i42 = 0; i42 < i41; i42++) {
                                    boolean bit = vorbisBitArray.readBit();
                                    vorbisBitArray.readBits(16);
                                    vorbisBitArray.readBits(16);
                                    vorbisBitArray.readBits(8);
                                    vorbisUtil$ModeArr[i42] = new VorbisUtil$Mode(bit);
                                }
                                if (!vorbisBitArray.readBit()) {
                                    throw ParserException.createForMalformedContainer(null, "framing bit after modes not set as expected");
                                }
                                int i43 = 0;
                                while (bits15 > 0) {
                                    i43++;
                                    bits15 >>>= 1;
                                }
                                navGraphImpl = new NavGraphImpl(vorbisUtil$VorbisIdHeader3, atomicInt, bArr, vorbisUtil$ModeArr, i43);
                            }
                        }
                    } else {
                        if (vorbisBitArray.readBits(24) != 5653314) {
                            throw ParserException.createForMalformedContainer(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((vorbisBitArray.byteOffset * 8) + vorbisBitArray.bitOffset));
                        }
                        int bits16 = vorbisBitArray.readBits(16);
                        int bits17 = vorbisBitArray.readBits(24);
                        if (vorbisBitArray.readBit()) {
                            vorbisBitArray.skipBits(i5);
                            int bits18 = 0;
                            while (bits18 < bits17) {
                                int i44 = 0;
                                for (int i45 = bits17 - bits18; i45 > 0; i45 >>>= 1) {
                                    i44++;
                                }
                                bits18 += vorbisBitArray.readBits(i44);
                            }
                        } else {
                            boolean bit2 = vorbisBitArray.readBit();
                            for (int i46 = 0; i46 < bits17; i46++) {
                                if (!bit2) {
                                    vorbisBitArray.skipBits(i5);
                                } else if (vorbisBitArray.readBit()) {
                                    vorbisBitArray.skipBits(i5);
                                }
                            }
                        }
                        int bits19 = vorbisBitArray.readBits(i);
                        if (bits19 > 2) {
                            throw ParserException.createForMalformedContainer(null, "lookup type greater than 2 not decodable: " + bits19);
                        }
                        if (bits19 == 1 || bits19 == 2) {
                            vorbisBitArray.skipBits(32);
                            vorbisBitArray.skipBits(32);
                            int bits20 = vorbisBitArray.readBits(i) + 1;
                            vorbisBitArray.skipBits(1);
                            if (bits19 != 1) {
                                vorbisUtil$VorbisIdHeader = vorbisUtil$VorbisIdHeader2;
                                jFloor = bits16 * bits17;
                            } else if (bits16 != 0) {
                                vorbisUtil$VorbisIdHeader = vorbisUtil$VorbisIdHeader2;
                                jFloor = (long) Math.floor(Math.pow(bits17, 1.0d / bits16));
                            } else {
                                vorbisUtil$VorbisIdHeader = vorbisUtil$VorbisIdHeader2;
                                jFloor = 0;
                            }
                            vorbisBitArray.skipBits((int) (jFloor * bits20));
                        } else {
                            vorbisUtil$VorbisIdHeader = vorbisUtil$VorbisIdHeader2;
                        }
                        i7++;
                        i6 = i8;
                        vorbisUtil$VorbisIdHeader2 = vorbisUtil$VorbisIdHeader;
                        i = 4;
                        i5 = 5;
                    }
                }
            }
        }
        navGraphImpl = null;
        this.vorbisSetup = navGraphImpl;
        if (navGraphImpl == null) {
            return true;
        }
        VorbisUtil$VorbisIdHeader vorbisUtil$VorbisIdHeader4 = (VorbisUtil$VorbisIdHeader) navGraphImpl.graph;
        ArrayList arrayList = new ArrayList();
        arrayList.add(vorbisUtil$VorbisIdHeader4.data);
        arrayList.add((byte[]) navGraphImpl.startDestIdName);
        Metadata vorbisComments = AacUtil.parseVorbisComments(ImmutableList.copyOf((String[]) ((AtomicInt) navGraphImpl.nodes).delegate));
        Format.Builder builder = new Format.Builder();
        builder.containerMimeType = MimeTypes.normalizeMimeType("audio/ogg");
        builder.sampleMimeType = MimeTypes.normalizeMimeType("audio/vorbis");
        builder.averageBitrate = vorbisUtil$VorbisIdHeader4.bitrateNominal;
        builder.peakBitrate = vorbisUtil$VorbisIdHeader4.bitrateMaximum;
        builder.channelCount = vorbisUtil$VorbisIdHeader4.channels;
        builder.sampleRate = vorbisUtil$VorbisIdHeader4.sampleRate;
        builder.initializationData = arrayList;
        builder.metadata = vorbisComments;
        callbackWrapper.mCallback = new Format(builder);
        return true;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    public final void reset(boolean z) {
        super.reset(z);
        if (z) {
            this.vorbisSetup = null;
            this.vorbisIdHeader = null;
            this.commentHeader = null;
        }
        this.previousPacketBlockSize = 0;
        this.seenFirstAudioPacket = false;
    }
}
