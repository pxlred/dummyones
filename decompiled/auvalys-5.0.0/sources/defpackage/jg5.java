package defpackage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class jg5 {
    public static final gm3 f;
    public static final qw0 g;
    public static final HashMap h;
    public static final jg5 i;
    public static final or1 j;
    public final String a;
    public final String b;
    public final gm3 c;
    public String d;
    public int e;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        gm3 gm3Var;
        String strD1 = s38.d1(StandardCharsets.UTF_8.name());
        int i2 = 0;
        or1 or1Var = new or1((byte) 21, (boolean) (0 == true ? 1 : 0));
        dt1.I("charset", strD1);
        tc1 tc1VarA = (tc1) or1Var.Y;
        if (tc1VarA == null) {
            tc1VarA = tc1.a();
            or1Var.Y = tc1VarA;
        }
        yl3 cm3Var = (yl3) tc1VarA.get("charset");
        if (cm3Var == null) {
            xt2 xt2Var = fm3.Y;
            dt1.J(4, "expectedSize");
            cm3Var = new cm3(4);
            tc1 tc1VarA2 = (tc1) or1Var.Y;
            if (tc1VarA2 == null) {
                tc1VarA2 = tc1.a();
                or1Var.Y = tc1VarA2;
            }
            tc1VarA2.put("charset", cm3Var);
        }
        cm3Var.a(strD1);
        tc1 tc1Var = (tc1) or1Var.Y;
        if (tc1Var == null) {
            gm3Var = ee2.k0;
        } else {
            Set setEntrySet = tc1Var.entrySet();
            if (((AbstractCollection) setEntrySet).isEmpty()) {
                gm3Var = ee2.k0;
            } else {
                rc1 rc1Var = (rc1) setEntrySet;
                yy2 yy2Var = new yy2(rc1Var.Y.size());
                Iterator it = rc1Var.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    jd7 jd7VarF = ((cm3) entry.getValue()).f();
                    yy2Var.v(key, jd7VarF);
                    i2 += jd7VarF.h0;
                }
                gm3Var = new gm3(yy2Var.f(true), i2);
            }
        }
        f = gm3Var;
        rw0 rw0Var = rw0.h0;
        rw0 rw0Var2 = rw0.i0;
        rw0Var2.getClass();
        ww0 ww0Var = new ww0(rw0Var2);
        rw0Var.getClass();
        g = new qw0(new qw0(new qw0(rw0Var, ww0Var), new uw0(' ', (byte) 1)), xw0.a("()<>@,;:\\\"/[]?=").c());
        xw0.a("\"\\\r").c().getClass();
        xw0.a(" \t\r\n");
        h = new HashMap();
        a("*", "*");
        a("text", "*");
        a("image", "*");
        a("audio", "*");
        a("video", "*");
        a("application", "*");
        a("font", "*");
        b("text", "cache-manifest");
        b("text", "css");
        b("text", "csv");
        b("text", "html");
        b("text", "calendar");
        b("text", "markdown");
        b("text", "plain");
        b("text", "javascript");
        b("text", "tab-separated-values");
        b("text", "vcard");
        b("text", "vnd.wap.wml");
        b("text", "xml");
        b("text", "vtt");
        a("image", "bmp");
        a("image", "x-canon-crw");
        a("image", "gif");
        a("image", "vnd.microsoft.icon");
        a("image", "jpeg");
        a("image", "png");
        a("image", "vnd.adobe.photoshop");
        b("image", "svg+xml");
        a("image", "tiff");
        a("image", "webp");
        a("image", "heif");
        a("image", "jp2");
        a("audio", "mp4");
        a("audio", "mpeg");
        a("audio", "ogg");
        a("audio", "webm");
        a("audio", "l16");
        a("audio", "l24");
        a("audio", "basic");
        a("audio", "aac");
        a("audio", "vorbis");
        a("audio", "x-ms-wma");
        a("audio", "x-ms-wax");
        a("audio", "vnd.rn-realaudio");
        a("audio", "vnd.wave");
        a("video", "mp4");
        a("video", "mpeg");
        a("video", "ogg");
        a("video", "quicktime");
        a("video", "webm");
        a("video", "x-ms-wmv");
        a("video", "x-flv");
        a("video", "3gpp");
        a("video", "3gpp2");
        b("application", "xml");
        b("application", "atom+xml");
        a("application", "x-bzip2");
        b("application", "dart");
        a("application", "vnd.apple.pkpass");
        a("application", "vnd.ms-fontobject");
        a("application", "epub+zip");
        a("application", "x-www-form-urlencoded");
        a("application", "pkcs12");
        a("application", "binary");
        a("application", "geo+json");
        a("application", "x-gzip");
        a("application", "hal+json");
        b("application", "javascript");
        a("application", "jose");
        a("application", "jose+json");
        i = b("application", "json");
        a("application", "jwt");
        b("application", "manifest+json");
        a("application", "vnd.google-earth.kml+xml");
        a("application", "vnd.google-earth.kmz");
        a("application", "mbox");
        a("application", "x-apple-aspen-config");
        a("application", "vnd.ms-excel");
        a("application", "vnd.ms-outlook");
        a("application", "vnd.ms-powerpoint");
        a("application", "msword");
        a("application", "dash+xml");
        a("application", "wasm");
        a("application", "x-nacl");
        a("application", "x-pnacl");
        a("application", "octet-stream");
        a("application", "ogg");
        a("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        a("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        a("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        a("application", "vnd.oasis.opendocument.graphics");
        a("application", "vnd.oasis.opendocument.presentation");
        a("application", "vnd.oasis.opendocument.spreadsheet");
        a("application", "vnd.oasis.opendocument.text");
        b("application", "opensearchdescription+xml");
        a("application", "pdf");
        a("application", "postscript");
        a("application", "protobuf");
        b("application", "rdf+xml");
        b("application", "rtf");
        a("application", "font-sfnt");
        a("application", "x-shockwave-flash");
        a("application", "vnd.sketchup.skp");
        b("application", "soap+xml");
        a("application", "x-tar");
        a("application", "font-woff");
        a("application", "font-woff2");
        b("application", "xhtml+xml");
        b("application", "xrd+xml");
        a("application", "zip");
        a("font", "collection");
        a("font", "otf");
        a("font", "sfnt");
        a("font", "ttf");
        a("font", "woff");
        a("font", "woff2");
        j = new or1((Object) new ln0("; ", (byte) 3), (byte) 23);
    }

    public jg5(String str, String str2, gm3 gm3Var) {
        this.a = str;
        this.b = str2;
        this.c = gm3Var;
    }

    public static void a(String str, String str2) {
        jg5 jg5Var = new jg5(str, str2, ee2.k0);
        h.put(jg5Var, jg5Var);
    }

    public static jg5 b(String str, String str2) {
        jg5 jg5Var = new jg5(str, str2, f);
        h.put(jg5Var, jg5Var);
        StandardCharsets.UTF_8.getClass();
        return jg5Var;
    }

    public final p65 c() {
        return new p65(this.c.a(), new cj4(new xg0((byte) 14)));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jg5)) {
            return false;
        }
        jg5 jg5Var = (jg5) obj;
        return this.a.equals(jg5Var.a) && this.b.equals(jg5Var.b) && c().equals(jg5Var.c());
    }

    public final int hashCode() {
        int i2 = this.e;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.a, this.b, c()});
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        gm3 gm3Var = this.c;
        if (gm3Var.m() != 0) {
            sb.append("; ");
            Collection collectionH = new cp5(gm3Var, new cj4(new xg0((byte) 13))).h();
            or1 or1Var = j;
            or1Var.getClass();
            try {
                or1Var.b(sb, collectionH.iterator());
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
        String string = sb.toString();
        this.d = string;
        return string;
    }
}
