package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class az5 {
    public static final List a = r55.Z("song.db", "song.db-wal", "song.db-shm");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [tg7] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static Map a(String str) {
        ?? tg7Var;
        he2 he2Var = he2.X;
        try {
            h34 h34VarD = u24.d.d(str);
            x34 x34Var = h34VarD instanceof x34 ? (x34) h34VarD : null;
            if (x34Var == null) {
                tg7Var = he2Var;
            } else {
                tg7Var = new LinkedHashMap();
                for (Map.Entry entry : x34Var.X.entrySet()) {
                    String str2 = (String) entry.getKey();
                    h34 h34Var = (h34) entry.getValue();
                    c44 c44Var = h34Var instanceof c44 ? (c44) h34Var : null;
                    if (c44Var != null && c44Var.b()) {
                        String string = rp8.D0(str2).toString();
                        String string2 = rp8.D0(c44Var.a()).toString();
                        if (string.length() > 0 && string2.length() > 0 && string.length() <= 500 && string2.length() <= 500) {
                            tg7Var.put(string, string2);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        if (!(tg7Var instanceof tg7)) {
            he2Var = tg7Var;
        }
        return he2Var;
    }

    public static u80 b(InputStream inputStream) throws IOException {
        String name;
        u80 u80Var;
        u80 u80Var2 = u80.Z;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
            do {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry != null) {
                        name = nextEntry.getName();
                        if (!tt3.o0(name, "manifest.json")) {
                            name.getClass();
                            if (zp8.N(name, "database/", false)) {
                            }
                        }
                        u80Var = u80.X;
                        break;
                    }
                    zipInputStream.close();
                    return u80Var2;
                } finally {
                }
            } while (!name.equals("song.db"));
            u80Var = u80.Y;
            zipInputStream.close();
            return u80Var;
        } catch (IOException | IllegalArgumentException unused) {
            return u80Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0147, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014a, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aj0 c(File file, InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        file.mkdirs();
        HashMap map = new HashMap();
        ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
        Map mapA = he2.X;
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                String str = "";
                long j = 0;
                if (nextEntry == null) {
                    zipInputStream.close();
                    File file2 = new File(file, "song.db");
                    if (!file2.isFile() || file2.length() == 0) {
                        return null;
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    for (String str2 : r55.Z("song.db", "song.db-wal")) {
                        byte[] bArr = (byte[]) map.get(str2);
                        if (bArr != null) {
                            byte[] bytes = str2.getBytes(cx0.a);
                            bytes.getClass();
                            messageDigest.update(bytes);
                            messageDigest.update(bArr);
                        }
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    bArrDigest.getClass();
                    String strR0 = rt.R0(bArrDigest, "", new lj5((byte) 25), 30);
                    aj0 aj0Var = new aj0();
                    aj0Var.X = file;
                    aj0Var.Y = file2;
                    aj0Var.h0 = mapA;
                    aj0Var.Z = strR0;
                    return aj0Var;
                }
                if (!nextEntry.isDirectory()) {
                    String name = nextEntry.getName();
                    if (tt3.o0(name, "manifest.json")) {
                        break;
                    }
                    name.getClass();
                    if (zp8.N(name, "database/", false)) {
                        break;
                    }
                    if (a.contains(name)) {
                        MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(file, name));
                        try {
                            messageDigest2.getClass();
                            byte[] bArr2 = new byte[65536];
                            while (true) {
                                int i = zipInputStream.read(bArr2);
                                if (i < 0) {
                                    fileOutputStream.close();
                                    map.put(name, messageDigest2.digest());
                                    break;
                                }
                                j += i;
                                if (j > 1610612736) {
                                    throw new IOException("database file too large");
                                }
                                messageDigest2.update(bArr2, 0, i);
                                fileOutputStream.write(bArr2, 0, i);
                            }
                        } finally {
                        }
                    } else if (name.equals("artist_name_aliases.json")) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr3 = new byte[16384];
                        while (true) {
                            int i2 = zipInputStream.read(bArr3);
                            if (i2 < 0) {
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArray.getClass();
                                str = new String(byteArray, cx0.a);
                                break;
                            }
                            j += i2;
                            if (j > 2097152) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr3, 0, i2);
                        }
                        mapA = a(str);
                    }
                }
            } finally {
            }
        }
    }
}
