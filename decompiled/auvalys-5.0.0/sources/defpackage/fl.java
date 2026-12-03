package defpackage;

import android.content.Context;
import android.util.SparseArray;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fl implements bj0 {
    public boolean X;
    public Object Y;
    public Object Z;
    public Object h0;
    public Object i0;

    public static int b(zi0 zi0Var, int i) {
        int iHashCode = zi0Var.b.hashCode() + (zi0Var.a * 31);
        av1 av1Var = zi0Var.e;
        if (i < 2) {
            long jA = fj1.a(av1Var);
            return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
        }
        return av1Var.hashCode() + (iHashCode * 31);
    }

    public static zi0 f(int i, DataInputStream dataInputStream) throws IOException {
        av1 av1VarM;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            xd5 xd5Var = new xd5((byte) 12);
            xd5Var.d("exo_len", Long.valueOf(j));
            av1VarM = av1.c.b(xd5Var);
        } else {
            av1VarM = w30.m(dataInputStream);
        }
        return new zi0(i2, utf, av1VarM);
    }

    @Override // defpackage.bj0
    public void B(HashMap map, SparseArray sparseArray) throws Throwable {
        DataInputStream dataInputStream;
        w02.L(!this.X);
        Cipher cipher = (Cipher) this.Y;
        xd5 xd5Var = (xd5) this.h0;
        File file = (File) xd5Var.Y;
        File file2 = (File) xd5Var.Y;
        File file3 = (File) xd5Var.Z;
        if (file.exists() || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                DataInputStream dataInputStream3 = new DataInputStream(bufferedInputStream);
                try {
                    int i = dataInputStream3.readInt();
                    if (i < 0 || i > 2) {
                        ao9.f(dataInputStream3);
                    } else {
                        if ((dataInputStream3.readInt() & 1) != 0) {
                            if (cipher != null) {
                                byte[] bArr = new byte[16];
                                dataInputStream3.readFully(bArr);
                                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                                try {
                                    SecretKeySpec secretKeySpec = (SecretKeySpec) this.Z;
                                    String str = ao9.a;
                                    cipher.init(2, secretKeySpec, ivParameterSpec);
                                    dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                                } catch (InvalidAlgorithmParameterException e) {
                                    e = e;
                                    throw new IllegalStateException(e);
                                } catch (InvalidKeyException e2) {
                                    e = e2;
                                    throw new IllegalStateException(e);
                                }
                            }
                            ao9.f(dataInputStream3);
                        } else {
                            dataInputStream = dataInputStream3;
                        }
                        try {
                            int i2 = dataInputStream.readInt();
                            int iB = 0;
                            for (int i3 = 0; i3 < i2; i3++) {
                                zi0 zi0VarF = f(i, dataInputStream);
                                String str2 = zi0VarF.b;
                                map.put(str2, zi0VarF);
                                sparseArray.put(zi0VarF.a, str2);
                                iB += b(zi0VarF, i);
                            }
                            int i4 = dataInputStream.readInt();
                            boolean z = dataInputStream.read() == -1;
                            if (i4 == iB && z) {
                                ao9.f(dataInputStream);
                                return;
                            }
                            ao9.f(dataInputStream);
                        } catch (IOException unused) {
                            dataInputStream2 = dataInputStream;
                            if (dataInputStream2 != null) {
                                ao9.f(dataInputStream2);
                            }
                            map.clear();
                            sparseArray.clear();
                            file2.delete();
                            file3.delete();
                        } catch (Throwable th) {
                            dataInputStream2 = dataInputStream;
                            th = th;
                            if (dataInputStream2 != null) {
                                ao9.f(dataInputStream2);
                            }
                            throw th;
                        }
                    }
                } catch (IOException unused2) {
                    dataInputStream2 = dataInputStream3;
                } catch (Throwable th2) {
                    th = th2;
                    dataInputStream2 = dataInputStream3;
                }
            } catch (IOException unused3) {
            } catch (Throwable th3) {
                th = th3;
            }
            map.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    @Override // defpackage.bj0
    public void F() {
        xd5 xd5Var = (xd5) this.h0;
        ((File) xd5Var.Y).delete();
        ((File) xd5Var.Z).delete();
    }

    public IOException a(boolean z, boolean z2, IOException iOException) {
        e77 e77Var = (e77) this.Y;
        if (iOException != null) {
            j(iOException);
        }
        return e77Var.h(this, z2, z, iOException);
    }

    public h77 c() {
        e77 e77Var = (e77) this.Y;
        if (e77Var.n0) {
            qi0.p("Check failed.");
            return null;
        }
        e77Var.n0 = true;
        e77Var.i0.j();
        i77 i77VarG = ((hj2) this.h0).g();
        i77VarG.getClass();
        Socket socket = i77VarG.d;
        socket.getClass();
        a77 a77Var = i77VarG.h;
        a77Var.getClass();
        z67 z67Var = i77VarG.i;
        z67Var.getClass();
        socket.setSoTimeout(0);
        i77VarG.k();
        return new h77(a77Var, z67Var, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int d(z44 z44Var, rg rgVar, boolean z) {
        Object[] objArr;
        int i;
        int i2;
        ob3 ob3Var = (ob3) this.Z;
        rb3 rb3Var = (rb3) this.i0;
        if (this.X) {
            return 0;
        }
        try {
            this.X = true;
            xi xiVarF = ((cj4) this.h0).F(z44Var, rgVar);
            sy4 sy4Var = (sy4) xiVarF.Z;
            int iE = sy4Var.e();
            for (int i3 = 0; i3 < iE; i3++) {
                rn6 rn6Var = (rn6) sy4Var.f(i3);
                if (!rn6Var.d && !rn6Var.h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            Object[] objArr2 = xiVarF.n() == in6.i0 ? true : objArr;
            int iE2 = sy4Var.e();
            for (int i4 = 0; i4 < iE2; i4++) {
                rn6 rn6Var2 = (rn6) sy4Var.f(i4);
                if (objArr2 != false || s22.q(rn6Var2)) {
                    ((p74) this.Y).A(rn6Var2.c, rb3Var, rn6Var2.i, true);
                    if (!rb3Var.X.i()) {
                        ob3Var.a(rn6Var2.a, rb3Var, s22.q(rn6Var2));
                        rb3Var.clear();
                    }
                }
            }
            boolean zB = ob3Var.b(xiVarF, z);
            if (xiVarF.Y) {
                i = 0;
            } else {
                int iE3 = sy4Var.e();
                for (int i5 = 0; i5 < iE3; i5++) {
                    rn6 rn6Var3 = (rn6) sy4Var.f(i5);
                    if (!dy5.c(s22.Y(rn6Var3, true), 0L) && rn6Var3.c()) {
                        i = 1;
                        break;
                    }
                }
                i = 0;
            }
            int iE4 = sy4Var.e();
            int i6 = 0;
            while (true) {
                if (i6 >= iE4) {
                    i2 = 0;
                    break;
                }
                if (((rn6) sy4Var.f(i6)).c()) {
                    i2 = 1;
                    break;
                }
                i6++;
            }
            int i7 = (zB ? 1 : 0) | (i << 1) | (i2 << 2);
            this.X = false;
            return i7;
        } catch (Throwable th) {
            this.X = false;
            throw th;
        }
    }

    @Override // defpackage.bj0
    public void e(HashMap map) throws Throwable {
        DataOutputStream dataOutputStream;
        xd5 xd5Var = (xd5) this.h0;
        DataOutputStream dataOutputStream2 = null;
        try {
            ly lyVarO = xd5Var.O();
            th7 th7Var = (th7) this.i0;
            if (th7Var == null) {
                this.i0 = new th7(lyVarO);
            } else {
                th7Var.d(lyVarO);
            }
            dataOutputStream = new DataOutputStream((th7) this.i0);
        } catch (Throwable th) {
            th = th;
        }
        try {
            dataOutputStream.writeInt(2);
            dataOutputStream.writeInt(0);
            dataOutputStream.writeInt(map.size());
            int iB = 0;
            for (zi0 zi0Var : map.values()) {
                dataOutputStream.writeInt(zi0Var.a);
                dataOutputStream.writeUTF(zi0Var.b);
                w30.q(zi0Var.e, dataOutputStream);
                iB += b(zi0Var, 2);
            }
            dataOutputStream.writeInt(iB);
            dataOutputStream.close();
            ((File) xd5Var.Z).delete();
            String str = ao9.a;
            this.X = false;
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            ao9.f(dataOutputStream2);
            throw th;
        }
    }

    public jg7 g(boolean z) throws IOException {
        try {
            jg7 jg7VarF = ((hj2) this.h0).f(z);
            if (jg7VarF == null) {
                return jg7VarF;
            }
            jg7VarF.m = this;
            return jg7VarF;
        } catch (IOException e) {
            j(e);
            throw e;
        }
    }

    public synchronized void h() {
        try {
            if (this.X) {
                return;
            }
            this.X = true;
            Context context = (Context) this.i0;
            if (context != null) {
                ((dl) this.Z).b(context);
                context.unregisterComponentCallbacks((el) this.h0);
            }
            ((WeakReference) this.Y).clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.bj0
    public void i(zi0 zi0Var, boolean z) {
        this.X = true;
    }

    public void j(IOException iOException) {
        this.X = true;
        ((ij2) this.Z).b(iOException);
        i77 i77VarG = ((hj2) this.h0).g();
        e77 e77Var = (e77) this.Y;
        synchronized (i77VarG) {
            try {
                if (!(iOException instanceof zn8)) {
                    if (!(i77VarG.g != null) || (iOException instanceof nh1)) {
                        i77VarG.j = true;
                        if (i77VarG.m == 0) {
                            i77.d(e77Var.X, i77VarG.b, iOException);
                            i77VarG.l++;
                        }
                    }
                } else if (((zn8) iOException).X == 8) {
                    int i = i77VarG.n + 1;
                    i77VarG.n = i;
                    if (i > 1) {
                        i77VarG.j = true;
                        i77VarG.l++;
                    }
                } else if (((zn8) iOException).X != 9 || !e77Var.s0) {
                    i77VarG.j = true;
                    i77VarG.l++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.bj0
    public void q(zi0 zi0Var) {
        this.X = true;
    }

    @Override // defpackage.bj0
    public boolean t() {
        xd5 xd5Var = (xd5) this.h0;
        return ((File) xd5Var.Y).exists() || ((File) xd5Var.Z).exists();
    }

    @Override // defpackage.bj0
    public void u(HashMap map) throws Throwable {
        if (this.X) {
            e(map);
        }
    }

    @Override // defpackage.bj0
    public void v(long j) {
    }
}
