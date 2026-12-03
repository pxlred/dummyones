package defpackage;

import android.content.Context;
import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class zy0 extends MediaDataSource {
    public final long X;
    public final ji0 Y;
    public final String Z;
    public final Uri h0;
    public final LinkedHashMap i0;

    public zy0(Context context, String str, long j) {
        context.getClass();
        str.getClass();
        this.X = j;
        ji0 ji0Var = new ji0();
        qb8 qb8Var = qb8.a;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ji0Var.a = qb8Var.d(applicationContext);
        ji0Var.d = null;
        ji0Var.c = true;
        this.Y = ji0Var;
        this.Z = qb8.f(str);
        List list = md8.a;
        this.h0 = Uri.parse("auvalys://cached/".concat(str));
        this.i0 = new LinkedHashMap(8, 0.75f, true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.i0.clear();
    }

    public final byte[] d(long j) {
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = this.i0;
        byte[] bArr = (byte[]) linkedHashMap.get(lValueOf);
        if (bArr != null) {
            return bArr;
        }
        long j2 = j * 262144;
        long j3 = this.X;
        int iMin = (int) Math.min(262144L, j3 - j2);
        byte[] bArr2 = new byte[iMin];
        ki0 ki0VarB = this.Y.a();
        try {
            Map map = Collections.EMPTY_MAP;
            Uri uri = this.h0;
            String str = this.Z;
            w02.F("The uri must be set.", uri);
            ki0VarB.j(new hs1(uri, 0L, 1, null, map, j2, iMin, str, 0));
            int i = 0;
            while (i < iMin) {
                int i2 = ki0VarB.read(bArr2, i, iMin - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            if (i >= iMin) {
                ki0VarB.close();
                linkedHashMap.put(Long.valueOf(j), bArr2);
                if (linkedHashMap.size() > 4) {
                    Set setKeySet = linkedHashMap.keySet();
                    setKeySet.getClass();
                    linkedHashMap.remove(i81.I0(setKeySet));
                }
                return bArr2;
            }
            throw new IOException("cache ended at " + (j2 + i) + " of " + j3);
        } catch (Throwable th) {
            ki0VarB.close();
            throw th;
        }
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.X;
    }

    @Override // android.media.MediaDataSource
    public final synchronized int readAt(long j, byte[] bArr, int i, int i2) {
        bArr.getClass();
        int i3 = 0;
        if (i2 == 0) {
            return 0;
        }
        if (j >= this.X) {
            return -1;
        }
        while (i3 < i2) {
            if (j >= this.X) {
                break;
            }
            byte[] bArrD = d(j / 262144);
            int i4 = (int) (j % 262144);
            int iMin = Math.min(i2 - i3, bArrD.length - i4);
            System.arraycopy(bArrD, i4, bArr, i + i3, iMin);
            i3 += iMin;
            j += iMin;
        }
        return i3;
    }
}
