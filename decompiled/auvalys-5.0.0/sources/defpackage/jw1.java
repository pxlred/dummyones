package defpackage;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jw1 extends u90 implements wg3 {
    public final yq3 i0;
    public final yq3 j0;
    public hs1 k0;
    public HttpURLConnection l0;
    public InputStream m0;
    public boolean n0;
    public int o0;
    public long p0;
    public long q0;

    public jw1(yq3 yq3Var) {
        super(true);
        this.i0 = yq3Var;
        this.j0 = new yq3((byte) 25);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.as1
    public final void close() {
        try {
            InputStream inputStream = this.m0;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = ao9.a;
                    throw new tg3(2000, 3, e);
                }
            }
        } finally {
            this.m0 = null;
            e();
            if (this.n0) {
                this.n0 = false;
                b();
            }
            this.l0 = null;
            this.k0 = null;
            TrafficStats.clearThreadStatsTag();
        }
    }

    public final void e() {
        HttpURLConnection httpURLConnection = this.l0;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                r55.N("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    @Override // defpackage.as1
    public final Map g() {
        HttpURLConnection httpURLConnection = this.l0;
        return httpURLConnection == null ? od7.k0 : new iw1(httpURLConnection.getHeaderFields());
    }

    public final HttpURLConnection h(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(8000);
        httpURLConnection.setReadTimeout(8000);
        HashMap map2 = new HashMap();
        map2.putAll(this.i0.V());
        map2.putAll(this.j0.V());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strA = ah3.a(j, j2);
        if (strA != null) {
            httpURLConnection.setRequestProperty("Range", strA);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(hs1.b(i));
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0153 A[Catch: IOException -> 0x015e, TRY_LEAVE, TryCatch #5 {IOException -> 0x015e, blocks: (B:56:0x014b, B:58:0x0153), top: B:110:0x014b }] */
    @Override // defpackage.as1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(hs1 hs1Var) throws IOException, NumberFormatException {
        long j;
        long jMax;
        String str;
        this.k0 = hs1Var;
        this.q0 = 0L;
        this.p0 = 0L;
        c();
        try {
            Thread threadCurrentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? threadCurrentThread.getId() : threadCurrentThread.threadId()));
            HttpURLConnection httpURLConnectionH = h(new URL(hs1Var.a.toString()), hs1Var.c, hs1Var.d, hs1Var.f, hs1Var.g, (hs1Var.i & 1) == 1, true, hs1Var.e);
            long j2 = hs1Var.g;
            long j3 = hs1Var.f;
            this.l0 = httpURLConnectionH;
            this.o0 = httpURLConnectionH.getResponseCode();
            httpURLConnectionH.getResponseMessage();
            int i = this.o0;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionH.getHeaderFields();
                if (this.o0 == 416 && j3 == ah3.b(httpURLConnectionH.getHeaderField("Content-Range"))) {
                    this.n0 = true;
                    d(hs1Var);
                    if (j2 != -1) {
                        return j2;
                    }
                    return 0L;
                }
                InputStream errorStream = httpURLConnectionH.getErrorStream();
                try {
                    if (errorStream != null) {
                        xh0.b(errorStream);
                    } else {
                        String str2 = ao9.a;
                    }
                } catch (IOException unused) {
                    String str3 = ao9.a;
                }
                e();
                throw new vg3(this.o0, this.o0 == 416 ? new es1(2008) : null, headerFields);
            }
            httpURLConnectionH.getContentType();
            if (this.o0 != 200 || j3 == 0) {
                j3 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionH.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j2 != -1) {
                this.p0 = j2;
            } else {
                String headerField = httpURLConnectionH.getHeaderField("Content-Length");
                String headerField2 = httpURLConnectionH.getHeaderField("Content-Range");
                Pattern pattern = ah3.a;
                if (TextUtils.isEmpty(headerField)) {
                    j = 0;
                    jMax = -1;
                    if (!TextUtils.isEmpty(headerField2)) {
                    }
                    this.p0 = jMax != -1 ? jMax - j3 : -1L;
                } else {
                    try {
                        j = 0;
                        jMax = Long.parseLong(headerField);
                    } catch (NumberFormatException unused2) {
                        r55.M("HttpUtil", "Unexpected Content-Length [" + headerField + "]");
                    }
                    if (!TextUtils.isEmpty(headerField2)) {
                        Matcher matcher = ah3.a.matcher(headerField2);
                        if (matcher.matches()) {
                            try {
                                String strGroup = matcher.group(2);
                                strGroup.getClass();
                                long j4 = Long.parseLong(strGroup);
                                String strGroup2 = matcher.group(1);
                                strGroup2.getClass();
                                str = "]";
                                long j5 = (j4 - Long.parseLong(strGroup2)) + 1;
                                if (jMax < j) {
                                    jMax = j5;
                                } else if (jMax != j5) {
                                    try {
                                        r55.p0("HttpUtil", "Inconsistent headers [" + headerField + "] [" + headerField2 + str);
                                        jMax = Math.max(jMax, j5);
                                    } catch (NumberFormatException unused3) {
                                        r55.M("HttpUtil", "Unexpected Content-Range [" + headerField2 + str);
                                        this.p0 = jMax != -1 ? jMax - j3 : -1L;
                                        this.m0 = httpURLConnectionH.getInputStream();
                                        if (zEqualsIgnoreCase) {
                                        }
                                        this.n0 = true;
                                        d(hs1Var);
                                        o(j3);
                                        return this.p0;
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                str = "]";
                            }
                        }
                    }
                    this.p0 = jMax != -1 ? jMax - j3 : -1L;
                }
            }
            try {
                this.m0 = httpURLConnectionH.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.m0 = new GZIPInputStream(this.m0);
                }
                this.n0 = true;
                d(hs1Var);
                try {
                    o(j3);
                    return this.p0;
                } catch (IOException e) {
                    e();
                    if (e instanceof tg3) {
                        throw ((tg3) e);
                    }
                    throw new tg3(2000, 1, e);
                }
            } catch (IOException e2) {
                e();
                throw new tg3(2000, 1, e2);
            }
        } catch (IOException e3) {
            e();
            throw tg3.a(1, e3);
        }
    }

    public final void o(long j) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096L);
            InputStream inputStream = this.m0;
            String str = ao9.a;
            int i = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new tg3(2000, 1, new InterruptedIOException());
            }
            if (i == -1) {
                throw new tg3(2008);
            }
            j -= i;
            a(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // defpackage.wr1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.p0;
            if (j != -1) {
                long j2 = j - this.q0;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    InputStream inputStream = this.m0;
                    String str = ao9.a;
                    i3 = inputStream.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.q0 += i3;
                        a(i3);
                        return i3;
                    }
                }
            } else {
                InputStream inputStream2 = this.m0;
                String str2 = ao9.a;
                i3 = inputStream2.read(bArr, i, i2);
                if (i3 != -1) {
                }
            }
            return -1;
        } catch (IOException e) {
            String str3 = ao9.a;
            throw tg3.a(2, e);
        }
    }

    @Override // defpackage.as1
    public final Uri x() {
        HttpURLConnection httpURLConnection = this.l0;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        hs1 hs1Var = this.k0;
        if (hs1Var != null) {
            return hs1Var.a;
        }
        return null;
    }
}
