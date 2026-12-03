package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class ap2 implements Closeable {
    public static final m44 X;
    public static final v86 Y;

    static {
        m44 m44Var;
        try {
            Class.forName("java.nio.file.Files");
            m44Var = new mv5();
        } catch (ClassNotFoundException unused) {
            m44Var = new m44();
        }
        X = m44Var;
        String str = v86.Y;
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        Y = r24.x(property);
        ClassLoader classLoader = dg7.class.getClassLoader();
        classLoader.getClass();
        new dg7(classLoader);
    }

    public final ro2 B(v86 v86Var) throws FileNotFoundException {
        v86Var.getClass();
        ro2 ro2VarE = E(v86Var);
        if (ro2VarE != null) {
            return ro2VarE;
        }
        ju1.s("no such file: ", v86Var);
        return null;
    }

    public ro2 E(v86 v86Var) {
        v86Var.getClass();
        File file = v86Var.toFile();
        boolean zIsFile = file.isFile();
        boolean zIsDirectory = file.isDirectory();
        long jLastModified = file.lastModified();
        long length = file.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !file.exists()) {
            return null;
        }
        return new ro2(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null);
    }

    public l44 H(v86 v86Var) {
        return new l44(new RandomAccessFile(v86Var.toFile(), "r"));
    }

    public c68 K(v86 v86Var, boolean z) throws IOException {
        v86Var.getClass();
        if (!z || !w(v86Var)) {
            return new wx(new FileOutputStream(v86Var.toFile(), false), new oa9(), (byte) 1);
        }
        throw new IOException(v86Var + " already exists.");
    }

    public zd8 N(v86 v86Var) {
        v86Var.getClass();
        return new xx(new FileInputStream(v86Var.toFile()), oa9.d);
    }

    public c68 d(v86 v86Var) {
        return new wx(new FileOutputStream(v86Var.toFile(), true), new oa9(), (byte) 1);
    }

    public void j(v86 v86Var, v86 v86Var2) throws IOException {
        v86Var2.getClass();
        if (v86Var.toFile().renameTo(v86Var2.toFile())) {
            return;
        }
        throw new IOException("failed to move " + v86Var + " to " + v86Var2);
    }

    public void l(v86 v86Var) throws IOException {
        v86Var.getClass();
        throw new IOException(this + " is read-only");
    }

    public void p(v86 v86Var) {
        v86Var.getClass();
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File file = v86Var.toFile();
        if (file.delete() || !file.exists()) {
            return;
        }
        w57.q("failed to delete ", v86Var);
    }

    public final void s(v86 v86Var) {
        v86Var.getClass();
        p(v86Var);
    }

    public final boolean w(v86 v86Var) {
        v86Var.getClass();
        return E(v86Var) != null;
    }

    public List y(v86 v86Var) throws IOException {
        File file = v86Var.toFile();
        String[] list = file.list();
        if (list == null) {
            if (file.exists()) {
                w57.q("failed to list ", v86Var);
                return null;
            }
            ju1.s("no such file: ", v86Var);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            str.getClass();
            arrayList.add(v86Var.e(str));
        }
        m81.t0(arrayList);
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
