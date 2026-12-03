package androidx.media3.container;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.sqlite.SQLite;
import coil3.util.LifecyclesKt;
import coil3.util.UtilsKt;
import com.google.common.base.Joiner;
import com.google.common.io.BaseEncoding$Alphabet;
import com.google.common.io.BaseEncoding$Base16Encoding;
import com.google.common.io.BaseEncoding$StandardBaseEncoding;
import com.google.common.math.IntMath;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.text.StringsKt__IndentKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class MdtaMetadataEntry implements Metadata.Entry {
    public final String key;
    public final int localeIndicator;
    public final int typeIndicator;
    public final byte[] value;

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        boolean z;
        byte b;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                UtilsKt.checkArgument(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                UtilsKt.checkArgument(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                UtilsKt.checkArgument(z);
                break;
            case "auxiliary.tracks.map":
                UtilsKt.checkArgument(i2 == 0);
                break;
        }
        this.key = str;
        this.value = bArr;
        this.localeIndicator = i;
        this.typeIndicator = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.key.equals(mdtaMetadataEntry.key) && Arrays.equals(this.value, mdtaMetadataEntry.value) && this.localeIndicator == mdtaMetadataEntry.localeIndicator && this.typeIndicator == mdtaMetadataEntry.typeIndicator;
    }

    public final ArrayList getAuxiliaryTrackTypesFromMap() {
        UtilsKt.checkState("Metadata is not an auxiliary tracks map", this.key.equals("auxiliary.tracks.map"));
        byte[] bArr = this.value;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2]));
        }
        return arrayList;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.value) + Fragment$5$$ExternalSyntheticOutline0.m(527, 31, this.key)) * 31) + this.localeIndicator) * 31) + this.typeIndicator;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        boolean z;
        int i = this.typeIndicator;
        if (i != 0) {
            if (i == 1) {
                string = Util.fromUtf8Bytes(this.value);
            } else if (i == 23) {
                byte[] bArr = this.value;
                UtilsKt.checkArgument("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
                string = String.valueOf(Float.intBitsToFloat(StringsKt__IndentKt.fromBytes(bArr[0], bArr[1], bArr[2], bArr[3])));
            } else if (i == 67) {
                byte[] bArr2 = this.value;
                UtilsKt.checkArgument("array too small: %s < %s", bArr2.length, 4, bArr2.length >= 4);
                string = String.valueOf(StringsKt__IndentKt.fromBytes(bArr2[0], bArr2[1], bArr2[2], bArr2[3]));
            } else if (i == 75) {
                string = String.valueOf(Byte.toUnsignedInt(this.value[0]));
            } else if (i != 78) {
                byte[] bArr3 = this.value;
                String str = Util.DEVICE_DEBUG_INFO;
                BaseEncoding$Base16Encoding baseEncoding$Base16Encoding = BaseEncoding$StandardBaseEncoding.BASE16;
                BaseEncoding$StandardBaseEncoding baseEncoding$Base16Encoding2 = baseEncoding$Base16Encoding.lowerCase;
                if (baseEncoding$Base16Encoding2 == null) {
                    BaseEncoding$Alphabet baseEncoding$Alphabet = baseEncoding$Base16Encoding.alphabet;
                    char[] cArr = baseEncoding$Alphabet.chars;
                    int length = cArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        if (LifecyclesKt.isUpperCase(cArr[i2])) {
                            int length2 = cArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z = false;
                                    break;
                                }
                                char c = cArr[i3];
                                if (c >= 'a' && c <= 'z') {
                                    z = true;
                                    break;
                                }
                                i3++;
                            }
                            UtilsKt.checkState("Cannot call lowerCase() on a mixed-case alphabet", !z);
                            char[] cArr2 = new char[cArr.length];
                            for (int i4 = 0; i4 < cArr.length; i4++) {
                                char c2 = cArr[i4];
                                if (LifecyclesKt.isUpperCase(c2)) {
                                    c2 = (char) (c2 ^ ' ');
                                }
                                cArr2[i4] = c2;
                            }
                            BaseEncoding$Alphabet baseEncoding$Alphabet2 = new BaseEncoding$Alphabet(IntIntPair$$ExternalSyntheticOutline0.m(new StringBuilder(), baseEncoding$Alphabet.name, ".lowerCase()"), cArr2);
                            if (baseEncoding$Alphabet.ignoreCase) {
                                byte[] bArr4 = baseEncoding$Alphabet2.decodabet;
                                if (baseEncoding$Alphabet2.ignoreCase) {
                                    baseEncoding$Alphabet = baseEncoding$Alphabet2;
                                } else {
                                    byte[] bArrCopyOf = Arrays.copyOf(bArr4, bArr4.length);
                                    for (int i5 = 65; i5 <= 90; i5++) {
                                        int i6 = i5 | 32;
                                        byte b = bArr4[i5];
                                        byte b2 = bArr4[i6];
                                        if (b == -1) {
                                            bArrCopyOf[i5] = b2;
                                        } else {
                                            char c3 = (char) i5;
                                            char c4 = (char) i6;
                                            if (!(b2 == -1)) {
                                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2(SQLite.lenientFormat("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                                                return null;
                                            }
                                            bArrCopyOf[i6] = b;
                                        }
                                    }
                                    baseEncoding$Alphabet = new BaseEncoding$Alphabet(IntIntPair$$ExternalSyntheticOutline0.m(new StringBuilder(), baseEncoding$Alphabet2.name, ".ignoreCase()"), baseEncoding$Alphabet2.chars, bArrCopyOf, true);
                                }
                            }
                        } else {
                            i2++;
                        }
                    }
                    baseEncoding$Base16Encoding2 = baseEncoding$Alphabet == baseEncoding$Base16Encoding.alphabet ? baseEncoding$Base16Encoding : new BaseEncoding$Base16Encoding(baseEncoding$Alphabet);
                    baseEncoding$Base16Encoding.lowerCase = baseEncoding$Base16Encoding2;
                }
                int length3 = bArr3.length;
                UtilsKt.checkPositionIndexes(0, length3, bArr3.length);
                BaseEncoding$Alphabet baseEncoding$Alphabet3 = baseEncoding$Base16Encoding2.alphabet;
                int i7 = baseEncoding$Alphabet3.charsPerChunk;
                int i8 = baseEncoding$Alphabet3.bytesPerChunk;
                RoundingMode roundingMode = RoundingMode.CEILING;
                StringBuilder sb = new StringBuilder(IntMath.divide(length3, i8) * i7);
                try {
                    baseEncoding$Base16Encoding2.encodeTo(sb, bArr3, length3);
                    string = sb.toString();
                } catch (IOException e) {
                    throw new AssertionError(e);
                }
            } else {
                string = String.valueOf(new ParsableByteArray(this.value).readUnsignedLongToLong());
            }
        } else if (this.key.equals("auxiliary.tracks.map")) {
            ArrayList auxiliaryTrackTypesFromMap = getAuxiliaryTrackTypesFromMap();
            StringBuilder sbM = Format$$ExternalSyntheticOutline0.m("track types = ");
            new Joiner(String.valueOf(',')).appendTo(sbM, auxiliaryTrackTypesFromMap.iterator());
            string = sbM.toString();
        }
        return "mdta: key=" + this.key + ", value=" + string;
    }
}
