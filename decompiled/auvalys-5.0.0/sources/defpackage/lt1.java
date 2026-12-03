package defpackage;

import android.os.Parcel;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class lt1 {
    public Parcel a;

    public long a() {
        long j = this.a.readLong();
        long j2 = 63 & j;
        return j2 < 16 ? j : (j & (-64)) | (j2 + 1);
    }

    public long b() {
        Parcel parcel = this.a;
        byte b = parcel.readByte();
        long j = b == 1 ? 4294967296L : b == 2 ? 8589934592L : 0L;
        return f89.a(j, 0L) ? hk8.m(0L, Float.NaN) : hk8.m(j, parcel.readFloat());
    }

    public void c(byte b) {
        this.a.writeByte(b);
    }

    public void d(float f) {
        this.a.writeFloat(f);
    }

    public void e(long j) {
        long jB = e89.b(j);
        byte b = 0;
        if (!f89.a(jB, 0L)) {
            if (f89.a(jB, 4294967296L)) {
                b = 1;
            } else if (f89.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        c(b);
        if (f89.a(e89.b(j), 0L)) {
            return;
        }
        d(e89.c(j));
    }
}
