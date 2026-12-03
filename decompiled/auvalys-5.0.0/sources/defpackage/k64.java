package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class k64 {
    public static final Set a = rt.i1(new String[]{"official", "music", "video", "mv", "lyric", "lyrics", "lirik", "audio", "live", "version", "versi", "cover", "remix", "feat", "ft", "prod", "hd", "4k", "slowed", "reverb", "sped", "speed", "dj", "full", "bass", "viral", "tiktok", "terbaru", "original", "ost", "soundtrack", "acoustic", "akustik", "mix", "edit", "visualizer", "clip", "jedag", "jedug", "funkot", "breakbeat", "koplo", "dangdut", "nightcore", "instrumental", "karaoke", "x"});
    public static final Set b = rt.i1(new String[]{"kowe", "ojo", "opo", "piye", "kepiye", "tresno", "tresna", "tresnaku", "tresnamu", "tresnane", "ati", "atiku", "atimu", "atine", "lungo", "lunga", "mulih", "mbalik", "medot", "kelingan", "eling", "sliramu", "slirane", "dewe", "dhewe", "dewekan", "loro", "lara", "ambyar", "rasah", "ora", "wes", "wis", "uwis", "karo", "nganti", "tenan", "nyawang", "cidro", "cidra", "bojo", "bojoku", "sugeng", "dalu", "ndalu", "kulo", "kula", "panjenengan", "sampean", "sampeyan", "iki", "kuwi", "ngene", "ngono", "mbok", "ndhuk", "nduk", "tekan", "tekane", "suwe", "isih", "wong", "uwong", "saklawase", "selawase", "gelo", "ngelali", "lali", "lilo", "lila", "ngimpi", "impen", "klebus", "sewu", "kutho", "kutha", "udan", "banyu", "tanpo", "satru", "dibandingke", "ikhlasno", "rungkad", "nemen", "purel", "bandha", "liyane", "dalan", "kartonyono", "ndang", "dolanan", "dolan", "wedi", "seneng", "nelongso", "kelangan", "mbiyen", "biyen", "saiki", "sesuk", "wingi", "iso", "ngerti", "ngerteni", "jodo", "yowes", "campursari", "jaranan", "gamelan", "langgam", "tembang", "lamunan", "kangmas", "tresnoku", "ngapusi", "dol", "angele", "gendhing", "omah", "ngalor", "ngidul", "lanang", "wadon", "sak"});
    public static final Set c = rt.i1(new String[]{"abdi", "anjeun", "kuring", "teu", "henteu", "kumaha", "deudeuh", "nyaah", "bogoh", "kabogoh", "wae", "euy", "jeung", "eta", "ieu", "nineung", "kasono", "salira", "moal", "pisan", "nyeri", "peurih", "ceurik", "mojang", "jajaka", "akang", "teteh", "sabaraha", "naon", "iraha", "jaipong", "jaipongan", "kacapi", "sunda", "cianjuran"});
    public static final Set d = rt.i1(new String[]{"aku", "kau", "kamu", "dia", "kita", "kami", "cinta", "hati", "yang", "dan", "untuk", "untukmu", "tak", "tidak", "takkan", "bukan", "jangan", "sayang", "rindu", "kangen", "selamanya", "dirimu", "diriku", "kasih", "cintaku", "hatiku", "hatimu", "sampai", "bila", "jika", "mencintaimu", "terima", "akan", "pergi", "pulang", "rumah", "ibu", "ayah", "sendiri", "malam", "hari", "hujan", "waktu", "hidup", "mimpi", "bahagia", "luka", "lagi", "masih", "sudah", "harus", "bisa", "tanpa", "dengan", "karena", "dari", "ini", "itu", "semua", "tetap", "setia", "salah", "cerita", "kisah", "selamat", "tinggal", "jalan", "kembali", "lupa", "maaf", "bersama", "berdua", "denganmu", "tentang", "kekasih", "bintang", "bulan", "senja", "pagi", "dunia", "nanti", "sejati", "janji", "ikhlas", "pamit", "sakit", "menangis", "tangis", "air", "mata", "lelah", "sepi", "jatuh", "terlalu", "pernah", "mungkin", "begitu", "seperti", "hanya", "satu", "dua", "pertama", "terakhir", "rasa", "merindukanmu", "melupakanmu", "pelangi", "penjaga", "hati-hati", "untungnya", "sial", "lantas", "tanpamu", "bersamamu", "milikmu", "milikku", "akhirnya"});
    public static final Set e = rt.i1(new String[]{"the", "you", "your", "me", "my", "i'm", "love", "baby", "heart", "don't", "it's", "of", "in", "on", "to", "and", "for", "with", "all", "we", "us", "our", "be", "is", "are", "was", "never", "ever", "forever", "night", "day", "time", "life", "world", "home", "girl", "boy", "tonight", "feel", "want", "need", "like", "know", "way", "back", "go", "come", "let", "can't", "won't", "without", "someone", "somebody", "nobody", "everything", "nothing", "little", "last", "first", "one", "more", "still", "just", "only", "what", "when", "where", "why", "how", "who", "this", "that", "there", "here", "down", "lights", "dance", "happy", "perfect", "loved", "faded", "dynamite", "funk", "levitating", "blinding", "shape", "say", "tell", "give", "take", "make", "stay", "away", "die", "kiss", "dream", "dreams", "sky", "fire", "rain", "lonely", "alone", "goodbye", "hello", "sorry", "please", "yeah", "oh"});
    public static final Set f = rt.i1(new String[]{"habibi", "habibal", "habib", "habibati", "qolbi", "qalbi", "thoybah", "toyibah", "thaybah", "rahmatun", "rahmatan", "lil", "alamin", "alameen", "allah", "allahu", "muhammad", "rasul", "rasulullah", "nabi", "nabiyyi", "salamun", "alaika", "alaik", "alaihi", "sholli", "shollu", "sholawat", "shalawat", "sholawatan", "solawat", "maula", "maulana", "deen", "nurul", "mustofa", "mustafa", "ilahi", "robbi", "rabbi", "tholaal", "badru", "alaina", "insyaallah", "subhanallah", "astaghfirullah", "assalamualaikum", "assalamu", "marhaban", "hasbunallah", "hasbi", "ilaha", "illallah", "qosidah", "qasidah", "ahlan", "sahlan", "mahabbah", "mahalul", "qiyam", "yaa", "ummi", "abi", "jannah", "syafaat", "hubbu", "qomarun", "busyro", "lana", "sallim", "alal", "huwannur", "hadroh"});
    public static final Set g = rt.i1(new String[]{"el", "las", "mi", "tu", "corazón", "amor", "te", "quiero", "despacito", "que", "por", "para", "sin", "bailando", "vida", "noche"});

    public static boolean a(String str) {
        int i;
        if (str == null) {
            str = "";
        }
        ArrayList arrayListF = f(c(str));
        if (arrayListF.isEmpty()) {
            i = 0;
        } else {
            int size = arrayListF.size();
            i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListF.get(i2);
                i2++;
                if (f.contains((String) obj) && (i = i + 1) < 0) {
                    r55.k0();
                    throw null;
                }
            }
        }
        return i >= 1;
    }

    public static d64 b(HashMap map, float f2) {
        List listK1 = i81.k1(map.entrySet(), new d12((byte) 9));
        Map.Entry entry = (Map.Entry) i81.L0(listK1);
        if (entry == null || ((Number) entry.getValue()).floatValue() < f2) {
            return null;
        }
        Map.Entry entry2 = (Map.Entry) i81.M0(1, listK1);
        if (((Number) entry.getValue()).floatValue() > (entry2 != null ? ((Number) entry2.getValue()).floatValue() : 0.0f)) {
            return (d64) entry.getKey();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '(') {
                i++;
            } else if (cCharAt == ')') {
                if (i > 0) {
                    i--;
                }
            } else if (cCharAt != '[') {
                if (cCharAt != ']') {
                    if (cCharAt != '{') {
                        if (cCharAt != '}') {
                            if (cCharAt != 12304) {
                                if (cCharAt != 12305) {
                                    if (i == 0) {
                                        sb.append(cCharAt);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List listZ = r55.Z(" feat.", " feat ", " ft.", " ft ", " featuring ");
        ArrayList arrayList = new ArrayList(j81.r0(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(rp8.c0(lowerCase, (String) it.next(), 0, false, 6)));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (((Number) obj).intValue() >= 0) {
                arrayList2.add(obj);
            }
        }
        Integer num = (Integer) i81.W0(arrayList2);
        return num != null ? lowerCase.substring(0, num.intValue()) : lowerCase;
    }

    public static d64 d(String str) {
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if ((44032 <= cCharAt && cCharAt < 55216) || ((4352 <= cCharAt && cCharAt < 4608) || (12592 <= cCharAt && cCharAt < 12688))) {
                return d64.j0;
            }
            if (12352 <= cCharAt && cCharAt < 12544) {
                return d64.k0;
            }
            if (1536 <= cCharAt && cCharAt < 1792) {
                return d64.m0;
            }
            if (2304 <= cCharAt && cCharAt < 2432) {
                return d64.n0;
            }
            if (3584 <= cCharAt && cCharAt < 3712) {
                return d64.o0;
            }
            if (19968 <= cCharAt && cCharAt < 40960) {
                i++;
            }
        }
        if (i >= 2) {
            return d64.l0;
        }
        return null;
    }

    public static Map e(String str) {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(2.0f);
        if (str != null) {
            d64 d64VarD = d(str);
            if (d64VarD != null) {
                Map mapSingletonMap = Collections.singletonMap(d64VarD, Float.valueOf(3.0f));
                mapSingletonMap.getClass();
                return mapSingletonMap;
            }
            ArrayList arrayListF = f(c(str));
            if (!arrayListF.isEmpty()) {
                HashMap map = new HashMap();
                int size = arrayListF.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayListF.get(i);
                    i++;
                    String str2 = (String) obj;
                    if (f.contains(str2)) {
                        e64 e64Var = e64.l0;
                        map.merge(d64.m0, fValueOf2, new fu((byte) 3));
                    } else if (b.contains(str2)) {
                        f64 f64Var = f64.l0;
                        map.merge(d64.Y, fValueOf2, new fu((byte) 4));
                    } else if (c.contains(str2)) {
                        g64 g64Var = g64.l0;
                        map.merge(d64.Z, fValueOf2, new fu((byte) 5));
                    } else if (d.contains(str2)) {
                        h64 h64Var = h64.l0;
                        map.merge(d64.h0, fValueOf, new fu((byte) 6));
                    } else if (e.contains(str2)) {
                        i64 i64Var = i64.l0;
                        map.merge(d64.i0, fValueOf, new fu((byte) 7));
                    } else if (g.contains(str2)) {
                        j64 j64Var = j64.l0;
                        map.merge(d64.p0, fValueOf, new fu((byte) 8));
                    }
                }
                return map;
            }
        }
        return he2.X;
    }

    public static ArrayList f(String str) {
        List listY;
        Pattern patternCompile = Pattern.compile("[^\\p{L}\\p{N}']+");
        patternCompile.getClass();
        int i = 0;
        rp8.p0(0);
        Matcher matcher = patternCompile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(str.subSequence(iEnd, str.length()).toString());
            listY = arrayList;
        } else {
            listY = r55.Y(str.toString());
        }
        ArrayList arrayList2 = new ArrayList(j81.r0(listY, 10));
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            arrayList2.add(rp8.E0((String) it.next(), '\''));
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            String str2 = (String) obj;
            n81.v0(arrayList3, rp8.S(str2, '\'') ? i81.b1(r55.Y(str2), rp8.r0(str2, new char[]{'\''})) : r55.Y(str2));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            String str3 = (String) obj2;
            if (str3.length() >= 2 && !a.contains(str3)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }
}
