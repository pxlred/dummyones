package androidx.compose.foundation.internal;

import android.os.Parcel;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import com.google.common.math.IntMath;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DecodeHelper {
    public Parcel parcel;

    /* renamed from: decodeColor-0d7_KjU, reason: not valid java name */
    public long m109decodeColor0d7_KjU() {
        long j = this.parcel.readLong();
        long j2 = 63 & j;
        return j2 < 16 ? j : (j & (-64)) | (j2 + 1);
    }

    /* renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public long m110decodeTextUnitXSAIIZE() {
        Parcel parcel = this.parcel;
        byte b = parcel.readByte();
        long j = b == 1 ? 4294967296L : b == 2 ? 8589934592L : 0L;
        return TextUnitType.m816equalsimpl0(j, 0L) ? IntMath.pack(0L, Float.NaN) : IntMath.pack(j, parcel.readFloat());
    }

    public void encode(byte b) {
        this.parcel.writeByte(b);
    }

    /* renamed from: encode--R2X_6o, reason: not valid java name */
    public void m111encodeR2X_6o(long j) {
        long jM813getTypeUIouoOA = TextUnit.m813getTypeUIouoOA(j);
        byte b = 0;
        if (!TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 0L)) {
            if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 4294967296L)) {
                b = 1;
            } else if (TextUnitType.m816equalsimpl0(jM813getTypeUIouoOA, 8589934592L)) {
                b = 2;
            }
        }
        encode(b);
        if (TextUnitType.m816equalsimpl0(TextUnit.m813getTypeUIouoOA(j), 0L)) {
            return;
        }
        encode(TextUnit.m814getValueimpl(j));
    }

    public void encode(float f) {
        this.parcel.writeFloat(f);
    }
}
