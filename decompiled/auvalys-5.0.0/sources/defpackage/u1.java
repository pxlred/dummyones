package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class u1 implements Iterator, o44 {
    public final /* synthetic */ byte X;
    public int Y;
    public final Object Z;

    public u1(bg2 bg2Var) {
        this.X = (byte) 2;
        this.Z = bg2Var;
        this.Y = bg2Var.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.X;
        Object obj = this.Z;
        switch (b) {
            case 0:
                if (this.Y < ((x1) obj).a()) {
                    break;
                }
                break;
            case 1:
                if (this.Y < ((Object[]) obj).length) {
                    break;
                }
                break;
            case 2:
                if (this.Y > 0) {
                    break;
                }
                break;
            case 3:
                if (this.Y < ((byte[]) obj).length) {
                    break;
                }
                break;
            case 4:
                if (this.Y < ((int[]) obj).length) {
                    break;
                }
                break;
            case 5:
                if (this.Y < ((long[]) obj).length) {
                    break;
                }
                break;
            default:
                if (this.Y < ((short[]) obj).length) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.X;
        Object obj = this.Z;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    ju1.p();
                    break;
                } else {
                    int i = this.Y;
                    this.Y = i + 1;
                    break;
                }
            case 1:
                try {
                    int i2 = this.Y;
                    this.Y = i2 + 1;
                    break;
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.Y--;
                    w57.n(e.getMessage());
                    return null;
                }
            case 2:
                bg2 bg2Var = (bg2) obj;
                int i3 = bg2Var.c;
                int i4 = this.Y;
                this.Y = i4 - 1;
                break;
            case 3:
                int i5 = this.Y;
                byte[] bArr = (byte[]) obj;
                if (i5 >= bArr.length) {
                    w57.n(String.valueOf(i5));
                    break;
                } else {
                    this.Y = i5 + 1;
                    break;
                }
            case 4:
                int i6 = this.Y;
                int[] iArr = (int[]) obj;
                if (i6 >= iArr.length) {
                    w57.n(String.valueOf(i6));
                    break;
                } else {
                    this.Y = i6 + 1;
                    break;
                }
            case 5:
                int i7 = this.Y;
                long[] jArr = (long[]) obj;
                if (i7 >= jArr.length) {
                    w57.n(String.valueOf(i7));
                    break;
                } else {
                    this.Y = i7 + 1;
                    break;
                }
            default:
                int i8 = this.Y;
                short[] sArr = (short[]) obj;
                if (i8 >= sArr.length) {
                    w57.n(String.valueOf(i8));
                    break;
                } else {
                    this.Y = i8 + 1;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.X) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public u1(Object[] objArr) {
        this.X = (byte) 1;
        objArr.getClass();
        this.Z = objArr;
    }

    public /* synthetic */ u1(Object obj, byte b) {
        this.X = b;
        this.Z = obj;
    }
}
