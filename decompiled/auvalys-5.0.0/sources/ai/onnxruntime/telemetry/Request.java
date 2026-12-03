package ai.onnxruntime.telemetry;

import ai.onnxruntime.telemetry.HttpClientRequest;
import android.util.Log;
import defpackage.ju1;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
class Request implements HttpClientRequest {
    static final int MAX_HTTP_RESPONSE_HEADERS_SIZE = 65536;
    static final int MAX_HTTP_RESPONSE_SIZE = 16777216;
    private byte[] m_body;
    private HttpURLConnection m_connection;
    private final HttpClient m_parent;
    private String m_request_id;

    public Request(HttpClient httpClient, String str, String str2, byte[] bArr, String str3, HttpClientRequest.Headers headers) throws ProtocolException {
        this.m_parent = httpClient;
        HttpURLConnection httpURLConnection = (HttpURLConnection) httpClient.newUrl(str).openConnection();
        this.m_connection = httpURLConnection;
        httpURLConnection.setRequestMethod(str2);
        this.m_body = bArr;
        if (bArr.length > 0) {
            this.m_connection.setFixedLengthStreamingMode(bArr.length);
            this.m_connection.setDoOutput(true);
        }
        this.m_request_id = str3;
        while (headers.hasNext()) {
            HttpClientRequest.HeaderEntry next = headers.next();
            this.m_connection.setRequestProperty(next.key, next.value);
        }
    }

    public static byte[] readResponseBody(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            if (i > MAX_HTTP_RESPONSE_SIZE - byteArrayOutputStream.size()) {
                ju1.q("HTTP response body exceeds buffered size limit");
                return null;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static String[] readResponseHeaders(Map<String, List<String>> map) throws IOException {
        Vector vector = new Vector();
        int iRemainingHeaderBytes = MAX_HTTP_RESPONSE_HEADERS_SIZE;
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                for (String str : entry.getValue()) {
                    if (iRemainingHeaderBytes < 4) {
                        ju1.q("HTTP response headers exceed buffered size limit");
                        return null;
                    }
                    iRemainingHeaderBytes = remainingHeaderBytes(str, remainingHeaderBytes(entry.getKey(), iRemainingHeaderBytes - 4));
                    vector.add(entry.getKey());
                    vector.add(str);
                }
            }
        }
        return (String[]) vector.toArray(new String[0]);
    }

    private static int remainingHeaderBytes(String str, int i) throws IOException {
        if (str.length() > i) {
            ju1.q("HTTP response headers exceed buffered size limit");
            return 0;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            i -= (cCharAt == 0 || cCharAt > 127) ? cCharAt <= 2047 ? 2 : 3 : 1;
            if (i < 0) {
                ju1.q("HTTP response headers exceed buffered size limit");
                return 0;
            }
        }
        return i;
    }

    @Override // java.lang.Runnable
    public void run() {
        String[] responseHeaders;
        int responseCode;
        byte[] bArr = new byte[0];
        try {
            try {
                if (this.m_body.length > 0) {
                    this.m_connection.getOutputStream().write(this.m_body);
                }
                responseCode = this.m_connection.getResponseCode();
                responseHeaders = readResponseHeaders(this.m_connection.getHeaderFields());
                HttpURLConnection httpURLConnection = this.m_connection;
                InputStream errorStream = responseCode >= 300 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                if (errorStream != null) {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(errorStream);
                    try {
                        byte[] responseBody = readResponseBody(bufferedInputStream);
                        bufferedInputStream.close();
                        bArr = responseBody;
                    } catch (Throwable th) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                this.m_connection.disconnect();
            } catch (Throwable th3) {
                this.m_connection.disconnect();
                throw th3;
            }
        } catch (Exception e) {
            Log.e("MAE", "HTTP response failed", e);
            responseHeaders = new String[0];
            bArr = new byte[0];
            this.m_connection.disconnect();
            responseCode = -1;
        }
        this.m_parent.dispatchCallback(this.m_request_id, responseCode, responseHeaders, bArr);
    }
}
