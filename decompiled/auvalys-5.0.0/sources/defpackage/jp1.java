package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class jp1 {
    public static final gd7 a = new gd7("(?i)\\b(set-cookie|proxy-authorization|authorization|cookie)\\b\\s*[:=][^\\r\\n]*");
    public static final gd7 b = new gd7("(?i)\\b(bearer)\\s+[A-Za-z0-9._~+/=\\-]{4,}");
    public static final gd7 c = new gd7("(?i)\\b(sp_dc|sp_key|sp_t|access_token|refresh_token|id_token|client_secret|api_key|apikey|password|passwd|session_?id|session_?token|token|secret|verifier|sapisid|sapisidhash|apisid|sid|hsid|ssid|sidcc|psid|psidcc|psidts|ysc|nid|aec|socs|login_info|visitor_info1_live|visitor_privacy_metadata|visitor_?data|datasync_?id|(?:__secure|__host)-[a-z0-9_]+(?:-[a-z0-9_]+)*)([\"']?\\s*[=:]\\s*[\"']?)(?!\\[removed\\])[^\\s&;\"',\\})\\]]+");
    public static final gd7 d = new gd7("\\beyJ[A-Za-z0-9_\\-]{6,}(?:\\.[A-Za-z0-9_\\-]+){0,2}");
    public static final gd7 e = new gd7("((?:https?|wss?|ftp|content|file)://[^\\s\"'<>?#]*)[?#][^\\s\"'<>)]*");
    public static final gd7 f = new gd7("(/[A-Za-z0-9_.%~\\-/]*)\\?[A-Za-z0-9_.%\\-]+=[^\\s\"'<>)]*");
    public static final gd7 g = new gd7("[A-Za-z0-9._%+\\-]+@[A-Za-z0-9\\-]+(?:\\.[A-Za-z0-9\\-]+)+");
    public static final gd7 h = new gd7("\\b(?:25[0-5]|2[0-4]\\d|1?\\d?\\d)(?:\\.(?:25[0-5]|2[0-4]\\d|1?\\d?\\d)){3}\\b");
    public static final gd7 i = new gd7("content://[^\\s\"'<>)\\]]+");
    public static final gd7 j = new gd7("file:///?[^\\r\\n\"'<>|:]*");
    public static final gd7 k = new gd7("(?m)(^|[\\s\"'(\\[=,\\{])(/(?:data/user/\\d+|data/data|data/media/\\d+|storage|sdcard\\d*|mnt|Music|Download|Downloads|DCIM|Pictures|Movies|Documents|Podcasts|Recordings|Ringtones|Audiobooks|Android)(?![A-Za-z0-9_.\\-])(?:/[^\\r\\n\"'<>|:]*)?)");
    public static final gd7 l = new gd7("(?m)(^|[\\s\"'(\\[=,\\{])((?:Music|Download|Downloads|DCIM|Pictures|Movies|Documents|Podcasts|Recordings)/[^\\r\\n\"'<>|:]*)");
    public static final gd7 m = new gd7("(?i)(^|[\\s\"'(\\[=,\\{])(/[^\\r\\n\"'<>|:]*?\\.(?:mp3|m4a|m4b|aac|flac|wav|ogg|oga|opus|wma|aif|aiff|alac|amr|mid|midi|mka|mp4|mkv|webm|avi|mov|m4v|3gp|wmv|jpg|jpeg|png|webp|gif|bmp|heic|heif|lrc|srt|vtt))(?=$|[\\s,;)\\]\"'])");
    public static final gd7 n = new gd7("(?i)(^|[\\s\"'(\\[=:,])([^\\s\"'<>|:/=][^\\r\\n\"'<>|:/=]*?\\.(?:mp3|m4a|m4b|aac|flac|wav|ogg|oga|opus|wma|aif|aiff|alac|amr|mid|midi|mka|mp4|mkv|webm|avi|mov|m4v|3gp|wmv|jpg|jpeg|png|webp|gif|bmp|heic|heif|lrc|srt|vtt))(?=$|[\\s,;)\\]\"'])");
    public static final gd7 o = new gd7("(?i)\\.(?:mp3|m4a|m4b|aac|flac|wav|ogg|oga|opus|wma|aif|aiff|alac|amr|mid|midi|mka|mp4|mkv|webm|avi|mov|m4v|3gp|wmv|jpg|jpeg|png|webp|gif|bmp|heic|heif|lrc|srt|vtt|txt|json|xml|db|sqlite|apk|zip|pdf|csv|log|bak|tmp|part)(?=$|[\\s,;)\\]\"'])");
    public static final gd7 p = new gd7("\\.([A-Za-z0-9]{1,5})$");
    public static final gd7 q = new gd7("^\\s*at\\s");
    public static final gd7 r = new gd7("[A-Za-z0-9+/_\\-]{32,}={0,2}");
    public static final gd7 s = new gd7("[0-9a-fA-F]{32,}");
    public static final gd7 t = new gd7("(?m)^(Threads?:)([^\\r\\n]*)");
    public static final gd7 u = new gd7("(https?://[^/\\s\"'),]+)[^\\s\"'),]*");

    public static String a(String str) {
        if (rp8.b0(str, '.', 0, 6) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        boolean z = true;
        for (String strConcat : rp8.r0(str, new char[]{'\n'})) {
            if (!z) {
                sb.append('\n');
            }
            gd7 gd7Var = q;
            gd7Var.getClass();
            strConcat.getClass();
            if (gd7Var.X.matcher(strConcat).find()) {
                sb.append(strConcat);
            } else {
                if (strConcat.length() > 2000) {
                    strConcat = strConcat.substring(0, Character.isHighSurrogate(strConcat.charAt(1999)) ? 1999 : 2000).concat("[cut]");
                }
                sb.append(n.e(m.e(strConcat, new nj1((byte) 22)), new nj1((byte) 23)));
            }
            z = false;
        }
        return sb.toString();
    }

    public static String b(String str) {
        str.getClass();
        String strV0 = rp8.v0('/', str, str);
        e75 e75VarA = gd7.a(o, strV0);
        if (e75VarA != null) {
            return "<path>".concat(strV0.substring(e75VarA.b().X));
        }
        int i2 = 0;
        while (true) {
            if (i2 >= strV0.length()) {
                e75 e75VarA2 = gd7.a(p, strV0);
                if (e75VarA2 != null) {
                    return "<path>." + ((c75) e75VarA2.a()).get(1);
                }
            } else {
                if (y76.L(strV0.charAt(i2))) {
                    break;
                }
                i2++;
            }
        }
        return "<path>";
    }

    public static String c(String str) {
        if (str.length() == 0) {
            return str;
        }
        byte b2 = 0;
        try {
            if (rp8.R(str, "Thread", false)) {
                str = t.e(str, new nj1((byte) 20));
            }
        } catch (Exception unused) {
        }
        try {
            str = i.f(str, "content://<uri>");
        } catch (Exception unused2) {
        }
        try {
            str = a.e(str, new nj1((byte) 24));
        } catch (Exception unused3) {
        }
        try {
            str = b.e(str, new nj1((byte) 25));
        } catch (Exception unused4) {
        }
        try {
            str = c.e(str, new nj1((byte) 26));
        } catch (Exception unused5) {
        }
        try {
            str = d.f(str, "[jwt]");
        } catch (Exception unused6) {
        }
        try {
            str = r.e(str, new nj1((byte) 27));
        } catch (Exception unused7) {
        }
        try {
            str = e.e(str, new nj1((byte) 28));
        } catch (Exception unused8) {
        }
        try {
            str = f.e(str, new nj1((byte) 29));
        } catch (Exception unused9) {
        }
        try {
            str = g.f(str, "[email]");
        } catch (Exception unused10) {
        }
        try {
            str = h.f(str, "[ip]");
        } catch (Exception unused11) {
        }
        try {
            str = j.e(str, new ip1(b2));
        } catch (Exception unused12) {
        }
        try {
            str = k.e(str, new ip1((byte) 1));
        } catch (Exception unused13) {
        }
        try {
            str = l.e(str, new ip1((byte) 2));
        } catch (Exception unused14) {
        }
        try {
            return a(str);
        } catch (Exception unused15) {
            return str;
        }
    }
}
