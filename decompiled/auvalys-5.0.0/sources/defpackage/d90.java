package defpackage;

import android.content.Context;
import android.net.Uri;
import android.widget.RemoteViews;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class d90 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 0;
    public byte j0;
    public final /* synthetic */ Context k0;
    public int l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public /* synthetic */ Object p0;
    public final /* synthetic */ Object q0;
    public final /* synthetic */ Object r0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d90(zq5 zq5Var, Context context, int i, ky9 ky9Var, g76 g76Var, zq5 zq5Var2, ek1 ek1Var) {
        super(2, ek1Var);
        this.o0 = zq5Var;
        this.k0 = context;
        this.l0 = i;
        this.p0 = ky9Var;
        this.q0 = g76Var;
        this.r0 = zq5Var2;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((d90) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.r0;
        Object obj3 = this.q0;
        switch (b) {
            case 0:
                d90 d90Var = new d90(this.k0, (bq) obj3, (Uri) obj2, ek1Var);
                d90Var.p0 = obj;
                return d90Var;
            default:
                return new d90((zq5) this.o0, this.k0, this.l0, (ky9) this.p0, (g76) obj3, (zq5) obj2, ek1Var);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:23|122|(1:(1:(25:27|123|28|29|54|(5:57|(1:62)(1:61)|(3:139|64|142)(1:141)|140|55)|138|65|(2:70|71)|72|(1:74)(1:75)|76|131|77|(1:79)|82|(5:85|129|86|87|83)|143|95|(3:98|(5:100|125|101|102|103)(3:145|110|111)|96)|144|112|113|114|115)(2:32|149))(3:33|34|35))(3:38|39|(2:41|150))|42|127|43|47|(1:49)|50|(2:52|151)(22:53|54|(1:55)|138|65|(3:67|70|71)|72|(0)(0)|76|131|77|(0)|82|(1:83)|143|95|(1:96)|144|112|113|114|115)) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011b, code lost:
    
        r14 = new defpackage.tg7(r0);
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0167 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:54:0x0156, B:55:0x0161, B:57:0x0167, B:59:0x0177, B:64:0x0181, B:65:0x0185, B:67:0x0199, B:70:0x01a6, B:71:0x01ad, B:72:0x01ae, B:74:0x01b6, B:76:0x01bf, B:113:0x0325, B:118:0x032f, B:119:0x0332, B:75:0x01b9, B:34:0x00b9, B:42:0x0101, B:47:0x0120, B:50:0x012a, B:46:0x011b, B:39:0x00e5, B:43:0x0104, B:77:0x01c2, B:79:0x0217, B:82:0x023e, B:83:0x0242, B:85:0x0248, B:87:0x0273, B:93:0x027e, B:94:0x0281, B:95:0x0282, B:96:0x028b, B:98:0x0291, B:100:0x0299, B:102:0x02c8, B:108:0x02fd, B:109:0x0300, B:110:0x0301, B:111:0x0304, B:112:0x0305, B:116:0x032d), top: B:122:0x008b, inners: #3, #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b6 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:54:0x0156, B:55:0x0161, B:57:0x0167, B:59:0x0177, B:64:0x0181, B:65:0x0185, B:67:0x0199, B:70:0x01a6, B:71:0x01ad, B:72:0x01ae, B:74:0x01b6, B:76:0x01bf, B:113:0x0325, B:118:0x032f, B:119:0x0332, B:75:0x01b9, B:34:0x00b9, B:42:0x0101, B:47:0x0120, B:50:0x012a, B:46:0x011b, B:39:0x00e5, B:43:0x0104, B:77:0x01c2, B:79:0x0217, B:82:0x023e, B:83:0x0242, B:85:0x0248, B:87:0x0273, B:93:0x027e, B:94:0x0281, B:95:0x0282, B:96:0x028b, B:98:0x0291, B:100:0x0299, B:102:0x02c8, B:108:0x02fd, B:109:0x0300, B:110:0x0301, B:111:0x0304, B:112:0x0305, B:116:0x032d), top: B:122:0x008b, inners: #3, #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b9 A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:54:0x0156, B:55:0x0161, B:57:0x0167, B:59:0x0177, B:64:0x0181, B:65:0x0185, B:67:0x0199, B:70:0x01a6, B:71:0x01ad, B:72:0x01ae, B:74:0x01b6, B:76:0x01bf, B:113:0x0325, B:118:0x032f, B:119:0x0332, B:75:0x01b9, B:34:0x00b9, B:42:0x0101, B:47:0x0120, B:50:0x012a, B:46:0x011b, B:39:0x00e5, B:43:0x0104, B:77:0x01c2, B:79:0x0217, B:82:0x023e, B:83:0x0242, B:85:0x0248, B:87:0x0273, B:93:0x027e, B:94:0x0281, B:95:0x0282, B:96:0x028b, B:98:0x0291, B:100:0x0299, B:102:0x02c8, B:108:0x02fd, B:109:0x0300, B:110:0x0301, B:111:0x0304, B:112:0x0305, B:116:0x032d), top: B:122:0x008b, inners: #3, #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0217 A[Catch: all -> 0x023a, TryCatch #5 {all -> 0x023a, blocks: (B:77:0x01c2, B:79:0x0217, B:82:0x023e, B:83:0x0242, B:85:0x0248, B:87:0x0273, B:93:0x027e, B:94:0x0281, B:95:0x0282, B:96:0x028b, B:98:0x0291, B:100:0x0299, B:102:0x02c8, B:108:0x02fd, B:109:0x0300, B:110:0x0301, B:111:0x0304, B:112:0x0305, B:101:0x02c5, B:86:0x0270, B:106:0x02fb, B:91:0x027c), top: B:131:0x01c2, outer: #0, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0248 A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #5 {all -> 0x023a, blocks: (B:77:0x01c2, B:79:0x0217, B:82:0x023e, B:83:0x0242, B:85:0x0248, B:87:0x0273, B:93:0x027e, B:94:0x0281, B:95:0x0282, B:96:0x028b, B:98:0x0291, B:100:0x0299, B:102:0x02c8, B:108:0x02fd, B:109:0x0300, B:110:0x0301, B:111:0x0304, B:112:0x0305, B:101:0x02c5, B:86:0x0270, B:106:0x02fb, B:91:0x027c), top: B:131:0x01c2, outer: #0, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0291 A[Catch: all -> 0x023a, TryCatch #5 {all -> 0x023a, blocks: (B:77:0x01c2, B:79:0x0217, B:82:0x023e, B:83:0x0242, B:85:0x0248, B:87:0x0273, B:93:0x027e, B:94:0x0281, B:95:0x0282, B:96:0x028b, B:98:0x0291, B:100:0x0299, B:102:0x02c8, B:108:0x02fd, B:109:0x0300, B:110:0x0301, B:111:0x0304, B:112:0x0305, B:101:0x02c5, B:86:0x0270, B:106:0x02fb, B:91:0x027c), top: B:131:0x01c2, outer: #0, inners: #2, #4, #6, #7 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        File file;
        List<File> listK;
        Object objX;
        int iIntValue;
        Object objV;
        qq5 qq5Var;
        OutputStream outputStreamOpenOutputStream;
        ZipOutputStream zipOutputStream;
        ay9 ay9Var;
        zq5 zq5Var;
        Object objX0;
        byte b = this.i0;
        Object obj2 = this.q0;
        Object obj3 = this.r0;
        ?? r4 = "call to 'resume' before 'invoke' with coroutine";
        jm1 jm1Var = jm1.X;
        dj9 dj9Var = dj9.a;
        ek1 ek1Var = null;
        switch (b) {
            case 0:
                Uri uri = (Uri) obj3;
                bq bqVar = (bq) obj2;
                im1 im1Var = (im1) this.p0;
                byte b2 = this.j0;
                int i = 0;
                Context context = this.k0;
                try {
                    if (b2 == 0) {
                        x32.R(obj);
                        File file2 = new File(context.getCacheDir(), "backup-" + UUID.randomUUID());
                        file2.mkdirs();
                        listK = st3.K(context, bqVar, file2);
                        i6 i6Var = new i6(bqVar, ek1Var, (byte) 5);
                        this.p0 = im1Var;
                        this.m0 = file2;
                        this.n0 = listK;
                        this.j0 = (byte) 1;
                        objX = c0a.x(5000L, i6Var, this);
                        r4 = file2;
                        if (objX == jm1Var) {
                            return jm1Var;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            iIntValue = this.l0;
                            qq5Var = (qq5) this.o0;
                            List list = (List) this.n0;
                            file = (File) this.m0;
                            try {
                                x32.R(obj);
                                listK = list;
                                r4 = file;
                                objV = obj;
                                ArrayList arrayList = new ArrayList();
                                for (fk6 fk6Var : (Iterable) objV) {
                                    il6 il6Var = il6.a;
                                    File fileE = il6.e(fk6Var.d);
                                    if (fileE == null || !fileE.isFile()) {
                                        fileE = null;
                                    }
                                    if (fileE != null) {
                                        arrayList.add(fileE);
                                    }
                                }
                                List listS1 = i81.s1(i81.w1(arrayList));
                                outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
                                if (outputStreamOpenOutputStream == null && (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "w")) == null) {
                                    throw new IOException("cannot write the backup file");
                                }
                                zipOutputStream = new ZipOutputStream(!(outputStreamOpenOutputStream instanceof BufferedOutputStream) ? (BufferedOutputStream) outputStreamOpenOutputStream : new BufferedOutputStream(outputStreamOpenOutputStream, 8192));
                                try {
                                    zipOutputStream.putNextEntry(new ZipEntry("manifest.json"));
                                    String string = new JSONObject().put("format", "auvalys-backup").put("formatVersion", 1).put("app", "5.0.0").put("versionCode", 500).put("schema", iIntValue).put("createdAt", System.currentTimeMillis()).toString(2);
                                    string.getClass();
                                    Charset charset = cx0.a;
                                    byte[] bytes = string.getBytes(charset);
                                    bytes.getClass();
                                    zipOutputStream.write(bytes);
                                    zipOutputStream.closeEntry();
                                    if (qq5Var != null) {
                                        zipOutputStream.putNextEntry(new ZipEntry("settings.json"));
                                        String string2 = s57.T(qq5Var).toString();
                                        string2.getClass();
                                        byte[] bytes2 = string2.getBytes(charset);
                                        bytes2.getClass();
                                        zipOutputStream.write(bytes2);
                                        zipOutputStream.closeEntry();
                                    }
                                    for (File file3 : listK) {
                                        zipOutputStream.putNextEntry(new ZipEntry("database/" + file3.getName()));
                                        FileInputStream fileInputStream = new FileInputStream(file3);
                                        try {
                                            l6a.r(fileInputStream, zipOutputStream, 8192);
                                            fileInputStream.close();
                                            zipOutputStream.closeEntry();
                                        } finally {
                                        }
                                    }
                                    JSONArray jSONArray = new JSONArray();
                                    for (Object obj4 : listS1) {
                                        int i2 = i + 1;
                                        if (i < 0) {
                                            r55.l0();
                                            throw null;
                                        }
                                        File file4 = (File) obj4;
                                        String str = "covers/" + i + "-" + file4.getName();
                                        zipOutputStream.putNextEntry(new ZipEntry(str));
                                        FileInputStream fileInputStream2 = new FileInputStream(file4);
                                        try {
                                            l6a.r(fileInputStream2, zipOutputStream, 8192);
                                            fileInputStream2.close();
                                            zipOutputStream.closeEntry();
                                            jSONArray.put(new JSONObject().put("url", "file://" + file4.getAbsolutePath()).put("entry", str));
                                            i = i2;
                                        } finally {
                                        }
                                    }
                                    zipOutputStream.putNextEntry(new ZipEntry("covers.json"));
                                    String string3 = jSONArray.toString();
                                    string3.getClass();
                                    byte[] bytes3 = string3.getBytes(cx0.a);
                                    bytes3.getClass();
                                    zipOutputStream.write(bytes3);
                                    zipOutputStream.closeEntry();
                                    zipOutputStream.close();
                                    kp2.w0(r4);
                                    return dj9Var;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        s38.w0(zipOutputStream, th);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                kp2.w0(file);
                                throw th;
                            }
                        }
                        List list2 = (List) this.n0;
                        File file5 = (File) this.m0;
                        x32.R(obj);
                        listK = list2;
                        objX = obj;
                        r4 = file5;
                    }
                    qq5 qq5Var2 = (qq5) objX;
                    Object tg7Var = new Integer(bqVar.a().f().O().p());
                    Object num = new Integer(0);
                    if (tg7Var instanceof tg7) {
                        tg7Var = num;
                    }
                    iIntValue = ((Number) tg7Var).intValue();
                    tj6 tj6VarW = bqVar.a().w();
                    this.p0 = null;
                    this.m0 = r4;
                    this.n0 = listK;
                    this.o0 = qq5Var2;
                    this.l0 = iIntValue;
                    this.j0 = (byte) 2;
                    objV = sd0.V(this, new vg6((byte) 15), tj6VarW.a, true, false);
                    if (objV == jm1Var) {
                        return jm1Var;
                    }
                    qq5Var = qq5Var2;
                    r4 = r4;
                    ArrayList arrayList2 = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    List listS12 = i81.s1(i81.w1(arrayList2));
                    outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
                    if (outputStreamOpenOutputStream == null) {
                        throw new IOException("cannot write the backup file");
                    }
                    zipOutputStream = new ZipOutputStream(!(outputStreamOpenOutputStream instanceof BufferedOutputStream) ? (BufferedOutputStream) outputStreamOpenOutputStream : new BufferedOutputStream(outputStreamOpenOutputStream, 8192));
                    zipOutputStream.putNextEntry(new ZipEntry("manifest.json"));
                    String string4 = new JSONObject().put("format", "auvalys-backup").put("formatVersion", 1).put("app", "5.0.0").put("versionCode", 500).put("schema", iIntValue).put("createdAt", System.currentTimeMillis()).toString(2);
                    string4.getClass();
                    Charset charset2 = cx0.a;
                    byte[] bytes4 = string4.getBytes(charset2);
                    bytes4.getClass();
                    zipOutputStream.write(bytes4);
                    zipOutputStream.closeEntry();
                    if (qq5Var != null) {
                    }
                    while (r0.hasNext()) {
                    }
                    JSONArray jSONArray2 = new JSONArray();
                    while (r1.hasNext()) {
                    }
                    zipOutputStream.putNextEntry(new ZipEntry("covers.json"));
                    String string32 = jSONArray2.toString();
                    string32.getClass();
                    byte[] bytes32 = string32.getBytes(cx0.a);
                    bytes32.getClass();
                    zipOutputStream.write(bytes32);
                    zipOutputStream.closeEntry();
                    zipOutputStream.close();
                    kp2.w0(r4);
                    return dj9Var;
                } catch (Throwable th4) {
                    th = th4;
                    file = r4;
                }
                break;
            default:
                byte b3 = this.j0;
                if (b3 == 0) {
                    x32.R(obj);
                    ay9Var = (ay9) ((zq5) this.o0).getValue();
                    if (ay9Var != null) {
                        this.m0 = ay9Var;
                        this.j0 = (byte) 1;
                        if (s38.z0(40L, this) == jm1Var) {
                            return jm1Var;
                        }
                    }
                    return dj9Var;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zq5Var = (zq5) this.n0;
                    x32.R(obj);
                    objX0 = obj;
                    zq5Var.setValue((RemoteViews) objX0);
                    return dj9Var;
                }
                ay9Var = (ay9) this.m0;
                x32.R(obj);
                ay9 ay9Var2 = ay9Var;
                zq5Var = (zq5) obj3;
                px1 px1Var = w32.a;
                ty9 ty9Var = new ty9(this.k0, this.l0, (ky9) this.p0, (g76) obj2, ay9Var2, null);
                this.m0 = null;
                this.n0 = zq5Var;
                this.j0 = (byte) 2;
                objX0 = rr5.x0(px1Var, ty9Var, this);
                if (objX0 == jm1Var) {
                    return jm1Var;
                }
                zq5Var.setValue((RemoteViews) objX0);
                return dj9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d90(Context context, bq bqVar, Uri uri, ek1 ek1Var) {
        super(2, ek1Var);
        this.k0 = context;
        this.q0 = bqVar;
        this.r0 = uri;
    }
}
