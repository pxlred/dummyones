package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class yy2 implements gk2, j23, tb0 {
    public static final ju1 i0 = new ju1(21);
    public final /* synthetic */ byte X;
    public int Y;
    public Object Z;
    public Object h0;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f2 A[LOOP:1: B:27:0x00d0->B:33:0x00f2, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yy2(ps3 ps3Var, m52 m52Var) {
        Object ow1Var;
        this.X = (byte) 8;
        yy2 yy2VarW = m52Var.w();
        int i = ps3Var.X;
        if (i < 0) {
            jq3.c("negative nearestRange.first");
        }
        int iMin = Math.min(ps3Var.Y, yy2VarW.Y - 1);
        if (iMin < i) {
            hq5 hq5Var = jx5.a;
            hq5Var.getClass();
            this.Z = hq5Var;
            this.h0 = new Object[0];
            this.Y = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.h0 = new Object[i2];
        this.Y = i;
        hq5 hq5Var2 = new hq5(i2);
        dr5 dr5Var = (dr5) yy2VarW.Z;
        if (i < 0 || i >= yy2VarW.Y) {
            jq3.e("Index " + i + ", size " + yy2VarW.Y);
        }
        if (iMin < 0 || iMin >= yy2VarW.Y) {
            jq3.e("Index " + iMin + ", size " + yy2VarW.Y);
        }
        if (iMin < i) {
            jq3.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ")");
        }
        int iM = q42.m(i, dr5Var);
        int i3 = ((ht3) dr5Var.X[iM]).a;
        while (i3 <= iMin) {
            ht3 ht3Var = (ht3) dr5Var.X[iM];
            h13 key = ht3Var.c.getKey();
            int i4 = ht3Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (ht3Var.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key == null) {
                        ow1Var = new ow1(iMax);
                        hq5Var2.g(iMax, ow1Var);
                        ((Object[]) this.h0)[iMax - this.Y] = ow1Var;
                        iMax = iMax == iMin2 ? iMax + 1 : iMax;
                    } else {
                        ow1Var = key.b(Integer.valueOf(iMax - i4));
                        if (ow1Var == null) {
                        }
                        hq5Var2.g(iMax, ow1Var);
                        ((Object[]) this.h0)[iMax - this.Y] = ow1Var;
                        if (iMax == iMin2) {
                            break;
                        }
                    }
                }
            }
            i3 += ht3Var.b;
            iM++;
        }
        this.Z = hq5Var2;
    }

    @Override // defpackage.gk2
    public void A(byte[] bArr) throws DeniedByServerException {
        ((MediaDrm) this.h0).provideProvisionResponse(bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f9  */
    @Override // defpackage.gk2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ek2 C(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        y92 y92Var;
        byte[] bArr2;
        String str;
        int i2;
        byte[] bArr3;
        byte[] bArrR;
        g07 g07VarQ;
        MediaDrm mediaDrm = (MediaDrm) this.h0;
        UUID uuid = (UUID) this.Z;
        if (list != null) {
            if (!di0.e.equals(uuid)) {
                y92Var = (y92) list.get(0);
            } else if (Build.VERSION.SDK_INT < 28 || list.size() <= 1) {
                i2 = 0;
                while (true) {
                    if (i2 < list.size()) {
                        y92Var = (y92) list.get(0);
                        break;
                    }
                    y92 y92Var2 = (y92) list.get(i2);
                    byte[] bArr4 = y92Var2.i0;
                    bArr4.getClass();
                    g07 g07VarQ2 = f72.Q(bArr4);
                    if ((g07VarQ2 == null ? (short) -1 : g07VarQ2.b) == 1) {
                        y92Var = y92Var2;
                        break;
                    }
                    i2++;
                }
            } else {
                y92 y92Var3 = (y92) list.get(0);
                int length = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    y92 y92Var4 = (y92) list.get(i3);
                    byte[] bArr5 = y92Var4.i0;
                    bArr5.getClass();
                    if (Objects.equals(y92Var4.h0, y92Var3.h0) && Objects.equals(y92Var4.Z, y92Var3.Z) && f72.Q(bArr5) != null) {
                        length += bArr5.length;
                    } else {
                        i2 = 0;
                        while (true) {
                            if (i2 < list.size()) {
                            }
                            i2++;
                        }
                    }
                }
                byte[] bArr6 = new byte[length];
                int i4 = 0;
                for (int i5 = 0; i5 < list.size(); i5++) {
                    byte[] bArr7 = ((y92) list.get(i5)).i0;
                    bArr7.getClass();
                    int length2 = bArr7.length;
                    System.arraycopy(bArr7, 0, bArr6, i4, length2);
                    i4 += length2;
                }
                y92Var = new y92(y92Var3.Y, y92Var3.Z, y92Var3.h0, bArr6);
            }
            byte[] bArrX = y92Var.i0;
            bArrX.getClass();
            UUID uuid2 = di0.f;
            if (uuid2.equals(uuid)) {
                byte[] bArrR2 = f72.R(uuid, bArrX);
                if (bArrR2 != null) {
                    bArrX = bArrR2;
                }
                i86 i86Var = new i86(bArrX);
                int iO = i86Var.o();
                short sQ = i86Var.q();
                short sQ2 = i86Var.q();
                if (sQ == 1 && sQ2 == 1) {
                    short sQ3 = i86Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String strY = i86Var.y(sQ3, charset);
                    if (!strY.contains("<LA_URL>")) {
                        int iIndexOf = strY.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            r55.p0("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str2 = strY.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strY.substring(iIndexOf);
                        int i6 = iO + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i6);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i6);
                        byteBufferAllocate.putShort(sQ);
                        byteBufferAllocate.putShort(sQ2);
                        byteBufferAllocate.putShort((short) (str2.length() * 2));
                        byteBufferAllocate.put(str2.getBytes(charset));
                        bArrX = byteBufferAllocate.array();
                    }
                } else {
                    r55.V("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrX = f72.x(uuid2, null, bArrX);
            }
            if (Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, di0.d) && (g07VarQ = f72.Q(bArrX)) != null) {
                bArrX = f72.x(di0.c, g07VarQ.d, g07VarQ.c);
            }
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str3 = Build.MODEL;
                if (("AFTB".equals(str3) || "AFTS".equals(str3) || "AFTM".equals(str3) || "AFTT".equals(str3)) && (bArrR = f72.R(uuid, bArrX)) != null) {
                    bArr3 = bArrR;
                }
                str = y92Var.h0;
                bArr2 = bArr3;
            } else {
                bArr3 = bArrX;
                str = y92Var.h0;
                bArr2 = bArr3;
            }
        } else {
            y92Var = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, map);
        byte[] data = keyRequest.getData();
        if (di0.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = ao9.o(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                    defaultUrl = "";
                }
            }
        }
        if (TextUtils.isEmpty(defaultUrl) && y92Var != null) {
            String str4 = y92Var.Z;
            if (!TextUtils.isEmpty(str4)) {
                defaultUrl = str4;
            }
        }
        keyRequest.getRequestType();
        return new ek2(defaultUrl, data);
    }

    @Override // defpackage.gk2
    public int D() {
        return 2;
    }

    @Override // defpackage.gk2
    public void F(byte[] bArr, wh6 wh6Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = (MediaDrm) this.h0;
                LogSessionId logSessionIdA = wh6Var.a();
                LogSessionId unused = LogSessionId.LOG_SESSION_ID_NONE;
                if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                    return;
                }
                MediaDrm.PlaybackComponent playbackComponent = mediaDrm.getPlaybackComponent(bArr);
                playbackComponent.getClass();
                pk0.i(playbackComponent).setLogSessionId(logSessionIdA);
            } catch (UnsupportedOperationException unused2) {
                r55.p0("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // defpackage.gk2
    public boolean K(String str, byte[] bArr) throws Throwable {
        MediaCrypto mediaCrypto;
        boolean zEquals;
        MediaDrm mediaDrm = (MediaDrm) this.h0;
        UUID uuid = (UUID) this.Z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            if (uuid.equals(di0.e)) {
                String propertyString = mediaDrm.getPropertyString("version");
                zEquals = (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
            } else {
                zEquals = uuid.equals(di0.d);
            }
            if (zEquals) {
                return mediaDrm.requiresSecureDecoder(str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try {
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, di0.d)) ? uuid : di0.c, bArr);
            } catch (Throwable th) {
                th = th;
            }
        } catch (MediaCryptoException unused) {
        }
        try {
            boolean zRequiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return zRequiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z = !uuid.equals(di0.d);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }
    }

    @Override // defpackage.tb0
    public void O() {
        i86 i86Var = (i86) this.h0;
        byte[] bArr = ao9.b;
        i86Var.L(bArr.length, bArr);
    }

    @Override // defpackage.gk2
    public synchronized void a() {
        int i = this.Y - 1;
        this.Y = i;
        if (i == 0) {
            ((MediaDrm) this.h0).release();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
    
        if (r12 == r16) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b4, code lost:
    
        return new defpackage.sb0(r12, r3 + r5, -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        return defpackage.sb0.d;
     */
    @Override // defpackage.tb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb0 b(en2 en2Var, long j) {
        long j2;
        long position = en2Var.getPosition();
        int iMin = (int) Math.min(112800L, en2Var.f() - position);
        i86 i86Var = (i86) this.h0;
        i86Var.K(iMin);
        en2Var.z(i86Var.a, 0, iMin);
        int i = i86Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (i86Var.a() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = i86Var.a;
            int i2 = i86Var.b;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jN = c0a.n(i86Var, i2, this.Y);
            if (jN != j2) {
                long jB = ((ta9) this.Z).b(jN);
                if (jB > j) {
                    return j5 == j2 ? new sb0(jB, position, -1) : new sb0(-9223372036854775807L, position + j4, 0);
                }
                j5 = jB;
                if (100000 + j5 > j) {
                    return new sb0(-9223372036854775807L, position + i2, 0);
                }
                j4 = i2;
            }
            i86Var.N(i3);
            j3 = i3;
        }
    }

    @Override // defpackage.gk2
    public Map c(byte[] bArr) {
        return ((MediaDrm) this.h0).queryKeyStatus(bArr);
    }

    public void d(int i, y94 y94Var) {
        if (i < 0) {
            jq3.a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        ht3 ht3Var = new ht3(this.Y, i, y94Var);
        this.Y += i;
        ((dr5) this.Z).b(ht3Var);
    }

    @Override // defpackage.j23
    public void e(Object obj) {
        List list = (List) obj;
        tc5 tc5Var = ((se5) this.h0).g;
        Handler handler = tc5Var.l;
        md5 md5Var = (md5) this.Z;
        ao9.P(handler, new vp2(tc5Var, md5Var, new bd5((byte) 1, this.Y, this, list, md5Var)));
    }

    public od7 f(boolean z) {
        hm3 hm3Var;
        hm3 hm3Var2;
        if (z && (hm3Var2 = (hm3) this.h0) != null) {
            throw hm3Var2.a();
        }
        od7 od7VarI = od7.i(this.Y, (Object[]) this.Z, this);
        if (!z || (hm3Var = (hm3) this.h0) == null) {
            return od7VarI;
        }
        throw hm3Var.a();
    }

    @Override // defpackage.gk2
    public fk2 g() {
        MediaDrm.ProvisionRequest provisionRequest = ((MediaDrm) this.h0).getProvisionRequest();
        return new fk2(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    public im3 h() {
        return f(false);
    }

    public void j(ui1 ui1Var) {
        Iterator it = ((CopyOnWriteArrayList) this.h0).iterator();
        while (it.hasNext()) {
            yf5 yf5Var = (yf5) it.next();
            ao9.P(yf5Var.a, new vp2((Object) ui1Var, (Object) yf5Var.b, (byte) 27));
        }
    }

    public ht3 k(int i) {
        if (i < 0 || i >= this.Y) {
            jq3.e("Index " + i + ", size " + this.Y);
        }
        ht3 ht3Var = (ht3) this.h0;
        if (ht3Var != null) {
            int i2 = ht3Var.a;
            if (i < ht3Var.b + i2 && i2 <= i) {
                return ht3Var;
            }
        }
        dr5 dr5Var = (dr5) this.Z;
        ht3 ht3Var2 = (ht3) dr5Var.X[q42.m(i, dr5Var)];
        this.h0 = ht3Var2;
        return ht3Var2;
    }

    public Object l(int i) {
        SparseArray sparseArray = (SparseArray) this.Z;
        if (this.Y == -1) {
            this.Y = 0;
        }
        while (true) {
            int i2 = this.Y;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.Y--;
        }
        while (this.Y < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.Y + 1)) {
            this.Y++;
        }
        return sparseArray.valueAt(this.Y);
    }

    public int m(Object obj) {
        hq5 hq5Var = (hq5) this.Z;
        int iD = hq5Var.d(obj);
        if (iD >= 0) {
            return hq5Var.c[iD];
        }
        return -1;
    }

    @Override // defpackage.gk2
    public wy2 n(byte[] bArr) {
        UUID uuid = (UUID) this.Z;
        if (Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, di0.d)) {
            uuid = di0.c;
        }
        return new wy2(uuid, bArr);
    }

    public Object o(int i) {
        Object[] objArr = (Object[]) this.h0;
        int i2 = i - this.Y;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    @Override // defpackage.gk2
    public byte[] p() {
        return ((MediaDrm) this.h0).openSession();
    }

    @Override // defpackage.gk2
    public void q(final kv1 kv1Var) {
        ((MediaDrm) this.h0).setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: xy2
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                fy fyVar = kv1Var.a.x;
                fyVar.getClass();
                fyVar.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    public int r() {
        int i = this.Y;
        if (i != 2) {
            return i != 3 ? 0 : 512;
        }
        return 2048;
    }

    @Override // defpackage.gk2
    public void s(byte[] bArr, byte[] bArr2) {
        ((MediaDrm) this.h0).restoreKeys(bArr, bArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int t(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = (long[]) this.Z;
        int i9 = this.Y;
        int i10 = i9 + 3;
        this.Y = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length * 2, i10);
            this.Z = Arrays.copyOf(jArr, iMax);
            this.h0 = Arrays.copyOf((long[]) this.h0, iMax);
        }
        long[] jArr2 = (long[]) this.Z;
        jArr2[i9] = (i2 << 32) | (i3 & 4294967295L);
        jArr2[i9 + 1] = (i4 << 32) | (i5 & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (Math.min(0, 1023) << 50) | (i11 << 25) | (i & 33554431);
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            gq3.b("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((33554431 & ((int) j)) == i11)) {
            gq3.b("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        int i13 = rc7.b;
        jArr2[i12] = ((-1151795604700004353L) & j) | (Math.min((i9 - i7) / 3, 1023) << 50);
        return i9;
    }

    public String toString() {
        switch (this.X) {
            case 13:
                StringBuilder sb = new StringBuilder();
                if (((wz6) this.Z) == wz6.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.Y);
                sb.append(' ');
                sb.append((String) this.h0);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.gk2
    public void u(byte[] bArr) {
        ((MediaDrm) this.h0).closeSession(bArr);
    }

    public yy2 v(Object obj, Object obj2) {
        int i = (this.Y + 1) * 2;
        Object[] objArr = (Object[]) this.Z;
        if (i > objArr.length) {
            this.Z = Arrays.copyOf(objArr, yl3.b(objArr.length, i));
        }
        dt1.I(obj, obj2);
        Object[] objArr2 = (Object[]) this.Z;
        int i2 = this.Y;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.Y = i2 + 1;
        return this;
    }

    public yy2 w(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.Y) * 2;
            Object[] objArr = (Object[]) this.Z;
            if (size > objArr.length) {
                this.Z = Arrays.copyOf(objArr, yl3.b(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            v(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public void x(h13 h13Var, String str) {
        BufferedWriter bufferedWriter = (BufferedWriter) this.Z;
        StringBuilder sb = (StringBuilder) this.h0;
        sb.setLength(0);
        sb.append("{\"k\":");
        a52.V(sb, str);
        h13Var.b(new gc7(sb));
        sb.append('}');
        if (this.Y > 0) {
            bufferedWriter.write(",\n");
        }
        bufferedWriter.append((CharSequence) sb);
        this.Y++;
    }

    public void y(int i, int i2, int i3, long j) {
        long j2;
        char c;
        int i4;
        char c2 = '2';
        if ((((int) (j >> 50)) & 1023) > 0) {
            int i5 = rc7.b;
            long j3 = -1125899873288193L;
            int i6 = 33554431;
            char c3 = 25;
            long[] jArr = (long[]) this.Z;
            long[] jArr2 = (long[]) this.h0;
            int i7 = this.Y;
            jArr2[0] = (j & (-1125899873288193L)) | ((i & 33554431) << 25);
            int i8 = 1;
            while (i8 > 0) {
                i8--;
                long j4 = jArr2[i8];
                int i9 = ((int) j4) & i6;
                int i10 = ((int) (j4 >> c3)) & i6;
                int i11 = ((int) (j4 >> c2)) & 1023;
                int i12 = i11 == 1023 ? i7 : (i11 * 3) + i10;
                if (i10 < 0) {
                    return;
                }
                while (i10 < i7 - 2 && i10 <= i12) {
                    int i13 = i10 + 2;
                    long j5 = jArr[i13];
                    char c4 = c2;
                    int i14 = i6;
                    if ((((int) (j5 >> c3)) & i14) == i9) {
                        long j6 = jArr[i10];
                        int i15 = i10 + 1;
                        j2 = j3;
                        long j7 = jArr[i15];
                        c = c3;
                        i4 = i12;
                        jArr[i10] = ((((int) j6) + i3) & 4294967295L) | ((((int) (j6 >> 32)) + i2) << 32);
                        jArr[i15] = ((((int) j7) + i3) & 4294967295L) | ((((int) (j7 >> 32)) + i2) << 32);
                        jArr[i13] = (((j5 >> 63) & 1) << 60) | j5;
                        if ((((int) (j5 >> c4)) & 1023) > 0) {
                            int i16 = rc7.b;
                            jArr2[i8] = (j5 & j2) | (((i10 + 3) & i14) << c);
                            i8++;
                        }
                    } else {
                        j2 = j3;
                        c = c3;
                        i4 = i12;
                    }
                    i10 += 3;
                    i12 = i4;
                    c3 = c;
                    i6 = i14;
                    c2 = c4;
                    j3 = j2;
                }
                c3 = c3;
                i6 = i6;
                c2 = c2;
                j3 = j3;
            }
        }
    }

    @Override // defpackage.gk2
    public byte[] z(byte[] bArr, byte[] bArr2) throws JSONException {
        if (di0.d.equals((UUID) this.Z) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(ao9.o(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e) {
                r55.N("ClearKeyUtil", "Failed to adjust response data: ".concat(ao9.o(bArr2)), e);
            }
        }
        return ((MediaDrm) this.h0).provideKeyResponse(bArr, bArr2);
    }

    @Override // defpackage.j23
    public void i(Throwable th) {
    }

    public yy2(wz6 wz6Var, int i, String str) {
        this.X = (byte) 13;
        this.Z = wz6Var;
        this.Y = i;
        this.h0 = str;
    }

    public yy2(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.X = (byte) 1;
        this.Z = arrayList;
        this.Y = i;
        this.h0 = motionEvent;
        if (arrayList.isEmpty()) {
            qi0.n("changes cannot be empty");
            throw null;
        }
    }

    public /* synthetic */ yy2(byte b) {
        this.X = b;
    }

    public yy2(w57 w57Var) {
        this.X = (byte) 12;
        this.Z = new SparseArray();
        this.h0 = w57Var;
        this.Y = -1;
    }

    public yy2(int i, ta9 ta9Var) {
        this.X = (byte) 14;
        this.Y = i;
        this.Z = ta9Var;
        this.h0 = new i86();
    }

    public yy2() {
        this.X = (byte) 7;
        this.Z = new dr5(new ht3[16]);
    }

    public yy2(qu4 qu4Var, IOException iOException, int i) {
        this.X = (byte) 4;
        this.Z = qu4Var;
        this.h0 = iOException;
        this.Y = i;
    }

    public yy2(UUID uuid) {
        this.X = (byte) 0;
        uuid.getClass();
        UUID uuid2 = di0.c;
        w02.z("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.Z = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(di0.d)) ? uuid : uuid2);
        this.h0 = mediaDrm;
        this.Y = 1;
        if (di0.e.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    public yy2(int i, String str, int i2, ArrayList arrayList, byte[] bArr) {
        List listUnmodifiableList;
        this.X = (byte) 15;
        this.Y = i2;
        if (arrayList == null) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        this.Z = listUnmodifiableList;
        this.h0 = bArr;
    }

    public yy2(CopyOnWriteArrayList copyOnWriteArrayList, int i, tf5 tf5Var) {
        this.X = (byte) 6;
        this.h0 = copyOnWriteArrayList;
        this.Y = i;
        this.Z = tf5Var;
    }

    public yy2(BufferedWriter bufferedWriter) {
        this.X = (byte) 9;
        this.Z = bufferedWriter;
        this.h0 = new StringBuilder(4096);
    }

    public yy2(cu9 cu9Var) {
        this.X = (byte) 2;
        this.Z = cu9Var;
    }

    public yy2(int i) {
        this.X = (byte) 3;
        this.Z = new Object[i * 2];
        this.Y = 0;
    }

    public yy2(se5 se5Var, md5 md5Var, int i) {
        this.X = (byte) 5;
        this.h0 = se5Var;
        this.Z = md5Var;
        this.Y = i;
    }
}
