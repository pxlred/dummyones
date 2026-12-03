package defpackage;

import ai.onnxruntime.R;
import android.content.Context;
import android.os.Handler;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.UUID;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fw4 extends vt8 implements v13 {
    public final /* synthetic */ byte i0 = 1;
    public Object j0;
    public byte k0;
    public Object l0;
    public Object m0;
    public Object n0;
    public Object o0;
    public Object p0;
    public final /* synthetic */ Object q0;
    public Object r0;
    public Object s0;
    public Serializable t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw4(bx7 bx7Var, lu1 lu1Var, String str, ze9 ze9Var, yc7 yc7Var, ek1 ek1Var) {
        super(2, ek1Var);
        this.p0 = bx7Var;
        this.q0 = lu1Var;
        this.r0 = str;
        this.s0 = ze9Var;
        this.t0 = yc7Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((fw4) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        Object obj2 = this.q0;
        switch (b) {
            case 0:
                fw4 fw4Var = new fw4((wp7) this.m0, (fk6) this.o0, (byte[]) obj2, ek1Var);
                fw4Var.j0 = obj;
                return fw4Var;
            default:
                return new fw4((bx7) this.p0, (lu1) obj2, (String) this.r0, (ze9) this.s0, (yc7) this.t0, ek1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ae A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #5 {all -> 0x002b, blocks: (B:9:0x0024, B:27:0x00aa, B:29:0x00ae, B:31:0x00b4, B:34:0x00b8, B:35:0x00b9, B:30:0x00af), top: B:123:0x0024, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0231 A[Catch: all -> 0x025c, TryCatch #6 {all -> 0x025c, blocks: (B:89:0x022b, B:91:0x0231, B:94:0x023f, B:95:0x0251, B:88:0x0226, B:54:0x0113, B:64:0x01cd, B:66:0x01db, B:67:0x01de, B:69:0x01e2, B:71:0x01e6, B:79:0x01f4, B:57:0x0129, B:59:0x0180, B:101:0x0258, B:102:0x025b, B:58:0x017d, B:99:0x0256), top: B:124:0x00d1, inners: #0, #2 }] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) throws Throwable {
        Object tg7Var;
        Throwable thA;
        File file;
        wp7 wp7Var;
        fk6 fk6Var;
        File file2;
        wp7 wp7Var2;
        Throwable thA2;
        lu1 lu1Var;
        String str;
        ze9 ze9Var;
        bx7 bx7Var;
        yc7 yc7Var;
        bx7 bx7Var2;
        Object objJ;
        yc7 yc7Var2;
        String str2;
        String str3;
        String str4;
        switch (this.i0) {
            case 0:
                Object tg7Var2 = dj9.a;
                im1 im1Var = (im1) this.j0;
                jm1 jm1Var = jm1.X;
                byte b = this.k0;
                try {
                } catch (Throwable th) {
                    tg7Var = new tg7(th);
                }
                if (b == 0) {
                    x32.R(obj);
                    wp7 wp7Var3 = (wp7) this.m0;
                    fk6 fk6Var2 = (fk6) this.o0;
                    byte[] bArr = (byte[]) this.q0;
                    File file3 = new File(wp7Var3.a.a.getFilesDir(), "playlist_covers");
                    file3.mkdirs();
                    String str5 = fk6Var2.a;
                    String strA0 = rp8.A0(40, rp8.t0(':', str5, str5));
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    File file4 = new File(file3, strA0 + "_" + rp8.A0(8, string) + ".jpg");
                    FileOutputStream fileOutputStream = new FileOutputStream(file4);
                    try {
                        fileOutputStream.write(bArr);
                        fileOutputStream.close();
                        il6 il6Var = il6.a;
                        File fileE = il6.e(fk6Var2.d);
                        tj6 tj6VarW = wp7Var3.a.a().w();
                        String str6 = fk6Var2.a;
                        String str7 = "file://" + file4.getAbsolutePath();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.j0 = null;
                        this.l0 = wp7Var3;
                        this.n0 = fk6Var2;
                        this.p0 = bArr;
                        this.r0 = im1Var;
                        this.s0 = file4;
                        this.t0 = fileE;
                        this.k0 = (byte) 1;
                        if (tj6VarW.h(str6, str7, jCurrentTimeMillis, this) == jm1Var) {
                            return jm1Var;
                        }
                        file = fileE;
                        wp7Var = wp7Var3;
                        fk6Var = fk6Var2;
                        file2 = file4;
                    } finally {
                    }
                } else {
                    if (b != 1) {
                        if (b != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        wp7Var2 = (wp7) this.l0;
                        try {
                            x32.R(obj);
                        } catch (Throwable th2) {
                            th = th2;
                            tg7Var2 = new tg7(th);
                            thA2 = ug7.a(tg7Var2);
                            if (thA2 != null) {
                            }
                            tg7Var = Boolean.TRUE;
                            thA = ug7.a(tg7Var);
                            if (thA != null) {
                            }
                            if (!(tg7Var instanceof tg7)) {
                            }
                        }
                        thA2 = ug7.a(tg7Var2);
                        if (thA2 != null) {
                            Handler handler = io5.a;
                            Context context = wp7Var2.a.a;
                            String message = thA2.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            String string2 = context.getString(R.string.playlists_cover_upload_failed, message);
                            string2.getClass();
                            io5.b(context, string2, false);
                        }
                        tg7Var = Boolean.TRUE;
                        thA = ug7.a(tg7Var);
                        if (thA != null) {
                            Log.w("AuvalysPlaylists", "saving cover failed", thA);
                        }
                        return !(tg7Var instanceof tg7) ? Boolean.FALSE : tg7Var;
                    }
                    file = (File) this.t0;
                    file2 = (File) this.s0;
                    fk6Var = (fk6) this.n0;
                    wp7Var = (wp7) this.l0;
                    x32.R(obj);
                }
                if (file != null && !tt3.o0(file.getAbsolutePath(), file2.getAbsolutePath())) {
                    file.delete();
                }
                if (fk6Var.e != null) {
                    v2a v2aVar = sd0.s;
                    if (v2aVar == null || !v2aVar.d()) {
                        v2aVar = null;
                    }
                    if (v2aVar == null) {
                        v2aVar = null;
                    }
                    if (v2aVar != null) {
                        try {
                            this.j0 = null;
                            this.l0 = wp7Var;
                            this.n0 = null;
                            this.p0 = null;
                            this.r0 = null;
                            this.s0 = null;
                            this.t0 = null;
                            this.k0 = (byte) 2;
                            Log.i("Auvalys", "custom playlist covers stay local (not sent to YouTube)");
                        } catch (Throwable th3) {
                            th = th3;
                            wp7Var2 = wp7Var;
                            tg7Var2 = new tg7(th);
                            thA2 = ug7.a(tg7Var2);
                            if (thA2 != null) {
                            }
                            tg7Var = Boolean.TRUE;
                            thA = ug7.a(tg7Var);
                            if (thA != null) {
                            }
                            if (!(tg7Var instanceof tg7)) {
                            }
                        }
                        if (tg7Var2 != jm1Var) {
                            wp7Var2 = wp7Var;
                            thA2 = ug7.a(tg7Var2);
                            if (thA2 != null) {
                            }
                        }
                        return jm1Var;
                    }
                    Handler handler2 = io5.a;
                    io5.a(wp7Var.a.a, R.string.playlists_cover_local_only, new Object[0], false);
                }
                tg7Var = Boolean.TRUE;
                thA = ug7.a(tg7Var);
                if (thA != null) {
                }
                if (!(tg7Var instanceof tg7)) {
                }
                break;
            default:
                jm1 jm1Var2 = jm1.X;
                byte b2 = this.k0;
                try {
                    if (b2 == 0) {
                        x32.R(obj);
                        bx7 bx7Var3 = (bx7) this.p0;
                        lu1Var = (lu1) this.q0;
                        str = (String) this.r0;
                        ze9Var = (ze9) this.s0;
                        yc7 yc7Var3 = (yc7) this.t0;
                        this.l0 = bx7Var3;
                        this.m0 = lu1Var;
                        this.n0 = str;
                        this.j0 = ze9Var;
                        this.o0 = yc7Var3;
                        this.k0 = (byte) 1;
                        if (bx7Var3.a(this) != jm1Var2) {
                            bx7Var = bx7Var3;
                            yc7Var = yc7Var3;
                        }
                        return jm1Var2;
                    }
                    if (b2 != 1) {
                        if (b2 != 2) {
                            qi0.p("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yc7Var2 = (yc7) this.j0;
                        str2 = (String) this.n0;
                        lu1Var = (lu1) this.m0;
                        bx7Var2 = (bx7) this.l0;
                        try {
                            x32.R(obj);
                            objJ = obj;
                            str3 = (String) objJ;
                            if (str3 != null) {
                                synchronized (lu1Var) {
                                    yc7Var2.X++;
                                }
                                str4 = str2;
                            } else {
                                str4 = str3;
                            }
                            bx7Var2.c();
                            return str4;
                        } catch (Throwable th4) {
                            th = th4;
                            bx7Var2.c();
                            throw th;
                        }
                    }
                    yc7Var = (yc7) this.o0;
                    ze9 ze9Var2 = (ze9) this.j0;
                    str = (String) this.n0;
                    lu1 lu1Var2 = (lu1) this.m0;
                    bx7Var = (bx7) this.l0;
                    x32.R(obj);
                    ze9Var = ze9Var2;
                    lu1Var = lu1Var2;
                    String str8 = ze9Var.e;
                    lu1Var.getClass();
                    String strI = lu1.i(str8);
                    boolean z = ze9Var.g == se9.Y;
                    this.l0 = bx7Var;
                    this.m0 = lu1Var;
                    this.n0 = str;
                    this.j0 = yc7Var;
                    this.o0 = null;
                    this.k0 = (byte) 2;
                    objJ = lu1Var.j(this, str, strI, z);
                    if (objJ != jm1Var2) {
                        yc7Var2 = yc7Var;
                        str2 = str;
                        bx7Var2 = bx7Var;
                        str3 = (String) objJ;
                        if (str3 != null) {
                        }
                        bx7Var2.c();
                        return str4;
                    }
                    return jm1Var2;
                } catch (Throwable th5) {
                    th = th5;
                    bx7Var2 = bx7Var;
                    bx7Var2.c();
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw4(wp7 wp7Var, fk6 fk6Var, byte[] bArr, ek1 ek1Var) {
        super(2, ek1Var);
        this.m0 = wp7Var;
        this.o0 = fk6Var;
        this.q0 = bArr;
    }
}
