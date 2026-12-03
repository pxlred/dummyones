package defpackage;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class yo2 implements v31 {
    public final File a;
    public final n58 b;
    public final il1 c;
    public final AtomicBoolean d;
    public final or5 e;

    public yo2(File file, n58 n58Var, il1 il1Var) {
        n58Var.getClass();
        this.a = file;
        this.b = n58Var;
        this.c = il1Var;
        this.d = new AtomicBoolean(false);
        this.e = new or5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006f A[Catch: all -> 0x0070, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:34:0x006f, B:43:0x0080, B:42:0x007d, B:39:0x0078), top: B:50:0x0020, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [yo2] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [pr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(pr prVar, fk1 fk1Var) throws Throwable {
        wo2 wo2Var;
        boolean zF;
        Throwable th;
        uo2 uo2Var;
        boolean z;
        if (fk1Var instanceof wo2) {
            wo2Var = (wo2) fk1Var;
            int i = wo2Var.l0;
            if ((i & Integer.MIN_VALUE) != 0) {
                wo2Var.l0 = i - Integer.MIN_VALUE;
            } else {
                wo2Var = new wo2(this, fk1Var);
            }
        }
        Object obj = wo2Var.j0;
        int i2 = wo2Var.l0;
        or5 or5Var = this.e;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    qi0.p("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = wo2Var.h0;
                uo2Var = wo2Var.i0;
                try {
                    x32.R(obj);
                    z = this;
                    try {
                        uo2Var.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (z) {
                        or5Var.j(null);
                    }
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        uo2Var.close();
                    } catch (Throwable th4) {
                        x32.e(th, th4);
                    }
                    throw th;
                }
            }
            x32.R(obj);
            if (this.d.get()) {
                qi0.p("StorageConnection has already been disposed.");
                return null;
            }
            zF = or5Var.f();
            try {
                uo2 uo2Var2 = new uo2(this.a);
                try {
                    Boolean boolValueOf = Boolean.valueOf(zF);
                    wo2Var.i0 = uo2Var2;
                    wo2Var.h0 = zF;
                    wo2Var.l0 = 1;
                    Object objD = prVar.d(uo2Var2, boolValueOf, wo2Var);
                    jm1 jm1Var = jm1.X;
                    if (objD == jm1Var) {
                        return jm1Var;
                    }
                    obj = objD;
                    z = zF;
                    uo2Var = uo2Var2;
                    uo2Var.close();
                    th = null;
                    if (th == null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    this = zF;
                    uo2Var = uo2Var2;
                    uo2Var.close();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                if (zF) {
                    or5Var.j(null);
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            zF = this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bc A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x00ff, B:66:0x0116, B:68:0x011c, B:69:0x011f, B:61:0x010e, B:60:0x010b), top: B:78:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ff A[Catch: all -> 0x00f4, IOException -> 0x00f6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00f4, blocks: (B:42:0x00bc, B:44:0x00c2, B:46:0x00d5, B:47:0x00f3, B:54:0x00ff, B:66:0x0116, B:68:0x011c, B:69:0x011f, B:61:0x010e, B:60:0x010b), top: B:78:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [v13] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ek1, java.lang.Object, xo2] */
    /* JADX WARN: Type inference failed for: r1v3, types: [mr5] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, or5] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(yn ynVar, fk1 fk1Var) {
        ?? xo2Var;
        ?? file;
        ?? r10;
        mr5 mr5Var;
        jp2 jp2Var;
        Throwable th;
        jp2 jp2Var2;
        mr5 mr5Var2;
        File file2;
        if (fk1Var instanceof xo2) {
            xo2 xo2Var2 = (xo2) fk1Var;
            int i = xo2Var2.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                xo2Var2.m0 = i - Integer.MIN_VALUE;
                xo2Var = xo2Var2;
            } else {
                xo2Var = new xo2(this, fk1Var);
            }
        }
        Object obj = xo2Var.k0;
        int i2 = xo2Var.m0;
        File file3 = this.a;
        jm1 jm1Var = jm1.X;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                try {
                    try {
                        if (i2 == 0) {
                            x32.R(obj);
                            if (this.d.get()) {
                                qi0.p("StorageConnection has already been disposed.");
                                return null;
                            }
                            File parentFile = file3.getCanonicalFile().getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                                if (!parentFile.isDirectory()) {
                                    w57.q("Unable to create parent directories of ", file3);
                                    return null;
                                }
                            }
                            xo2Var.h0 = ynVar;
                            ?? r9 = this.e;
                            xo2Var.i0 = r9;
                            xo2Var.m0 = 1;
                            Object objD = r9.d(xo2Var);
                            mr5Var = r9;
                            r10 = ynVar;
                            if (objD != jm1Var) {
                            }
                            return jm1Var;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                qi0.p("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            jp2Var2 = xo2Var.j0;
                            file2 = (File) xo2Var.i0;
                            mr5Var2 = (mr5) xo2Var.h0;
                            try {
                                x32.R(obj);
                                try {
                                    jp2Var2.close();
                                    th = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                if (th == null) {
                                    throw th;
                                }
                                if (file2.exists()) {
                                    try {
                                        Files.move(file2.toPath(), file3.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    } catch (IOException unused) {
                                        throw new IOException("Unable to rename " + file2 + " to " + file3 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                mr5Var2.j(null);
                                return dj9.a;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    jp2Var2.close();
                                } catch (Throwable th5) {
                                    x32.e(th, th5);
                                }
                                throw th;
                            }
                        }
                        mr5 mr5Var3 = (mr5) xo2Var.i0;
                        v13 v13Var = (v13) xo2Var.h0;
                        x32.R(obj);
                        mr5Var = mr5Var3;
                        r10 = v13Var;
                        xo2Var.h0 = mr5Var;
                        xo2Var.i0 = file;
                        xo2Var.j0 = jp2Var;
                        xo2Var.m0 = 2;
                        if (r10.l(jp2Var, xo2Var) != jm1Var) {
                            mr5Var2 = mr5Var;
                            file2 = file;
                            jp2Var2 = jp2Var;
                            jp2Var2.close();
                            th = null;
                            if (th == null) {
                            }
                        }
                        return jm1Var;
                    } catch (Throwable th6) {
                        th = th6;
                        jp2Var2 = jp2Var;
                        jp2Var2.close();
                        throw th;
                    }
                    jp2Var = new jp2(file);
                } catch (IOException e) {
                    e = e;
                    if (!file.exists()) {
                        throw e;
                    }
                    file.delete();
                    throw e;
                }
                file = new File(file3.getAbsolutePath() + ".tmp");
            } catch (Throwable th7) {
                xo2Var = mr5Var;
                th = th7;
                xo2Var.j(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            file = ynVar;
        }
    }

    @Override // defpackage.v31
    public final void close() {
        this.d.set(true);
        this.c.a();
    }
}
