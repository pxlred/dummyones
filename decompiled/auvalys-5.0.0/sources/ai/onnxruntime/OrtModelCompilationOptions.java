package ai.onnxruntime;

import ai.onnxruntime.OrtSession;
import defpackage.qi0;
import java.nio.ByteBuffer;
import java.util.EnumSet;
import java.util.Objects;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class OrtModelCompilationOptions implements AutoCloseable {
    private ByteBuffer buffer;
    private boolean closed = false;
    private boolean compilationInProgress;
    private final OrtSession.SessionOptions.EpContextDataReadCallbackRegistration epContextDataReadCallbackRegistration;
    private long epContextDataWriteCallbackHandle;
    private final long nativeHandle;

    /* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
    @FunctionalInterface
    public interface EpContextDataWriteCallback {
        void write(String str, byte[] bArr);
    }

    /* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
    public enum OrtCompileApiFlags implements OrtFlags {
        NONE(0),
        ERROR_IF_NO_NODES_COMPILED(1),
        ERROR_IF_OUTPUT_FILE_EXISTS(2);

        public final int value;

        OrtCompileApiFlags(int i) {
            this.value = i;
        }

        @Override // ai.onnxruntime.OrtFlags
        public int getValue() {
            return this.value;
        }
    }

    public OrtModelCompilationOptions(long j, OrtSession.SessionOptions.EpContextDataReadCallbackRegistration epContextDataReadCallbackRegistration) {
        this.nativeHandle = j;
        this.epContextDataReadCallbackRegistration = epContextDataReadCallbackRegistration;
    }

    private void checkClosed() {
        if (this.closed) {
            qi0.p("Trying to use a closed OrtModelCompilationOptions.");
        }
    }

    private void checkMutable() {
        checkClosed();
        if (this.compilationInProgress) {
            qi0.p("Cannot modify OrtModelCompilationOptions while model compilation is in progress.");
        }
    }

    private static native void clearEpContextDataWriteCallback(long j, long j2, long j3);

    private static native void close(long j, long j2);

    private static native void compileModel(long j, long j2, long j3, long j4);

    private static native long createFromSessionOptions(long j, long j2, long j3, long j4);

    public static OrtModelCompilationOptions createFromSessionOptions(OrtEnvironment ortEnvironment, OrtSession.SessionOptions sessionOptions) throws Throwable {
        OrtSession.SessionOptions.NativeSessionOptionsSnapshot nativeSessionOptionsSnapshotCreateSnapshot = sessionOptions.createSnapshot();
        try {
            long jCreateFromSessionOptions = createFromSessionOptions(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, ortEnvironment.getNativeHandle(), nativeSessionOptionsSnapshotCreateSnapshot.getNativeHandle());
            try {
                OrtModelCompilationOptions ortModelCompilationOptions = new OrtModelCompilationOptions(jCreateFromSessionOptions, nativeSessionOptionsSnapshotCreateSnapshot.getEpContextDataReadCallbackRegistration());
                nativeSessionOptionsSnapshotCreateSnapshot.transferEpContextDataReadCallbackRegistration();
                nativeSessionOptionsSnapshotCreateSnapshot.close();
                return ortModelCompilationOptions;
            } catch (Throwable th) {
                close(OnnxRuntime.ortCompileApiHandle, jCreateFromSessionOptions);
                throw th;
            }
        } finally {
        }
    }

    private static native void releaseEpContextDataCallback(long j);

    private static native void setCompilationFlags(long j, long j2, long j3, int i);

    private static native long setEpContextDataWriteCallback(long j, long j2, long j3, EpContextDataWriteCallback epContextDataWriteCallback);

    private static native void setEpContextEmbedMode(long j, long j2, long j3, boolean z);

    private static native void setInputModelFromBuffer(long j, long j2, long j3, ByteBuffer byteBuffer, long j4, long j5);

    private static native void setInputModelPath(long j, long j2, long j3, String str);

    private static native void setOutputExternalInitializersPath(long j, long j2, long j3, String str, long j4);

    private static native void setOutputModelPath(long j, long j2, long j3, String str);

    public synchronized void clearEpContextDataWriteCallback() {
        checkMutable();
        clearEpContextDataWriteCallback(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle);
        long j = this.epContextDataWriteCallbackHandle;
        if (j != 0) {
            releaseEpContextDataCallback(j);
            this.epContextDataWriteCallbackHandle = 0L;
        }
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.closed) {
                throw new IllegalStateException("Trying to close a closed OrtModelCompilationOptions.");
            }
            checkMutable();
            close(OnnxRuntime.ortCompileApiHandle, this.nativeHandle);
            this.closed = true;
            long j = this.epContextDataWriteCallbackHandle;
            if (j != 0) {
                releaseEpContextDataCallback(j);
                this.epContextDataWriteCallbackHandle = 0L;
            }
            OrtSession.SessionOptions.EpContextDataReadCallbackRegistration epContextDataReadCallbackRegistration = this.epContextDataReadCallbackRegistration;
            if (epContextDataReadCallbackRegistration != null) {
                epContextDataReadCallbackRegistration.release();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void compileModel() {
        synchronized (this) {
            checkClosed();
            if (this.compilationInProgress) {
                throw new IllegalStateException("Model compilation is already in progress.");
            }
            this.compilationInProgress = true;
        }
        try {
            compileModel(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, OrtEnvironment.getEnvironment().getNativeHandle(), this.nativeHandle);
            synchronized (this) {
                this.compilationInProgress = false;
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.compilationInProgress = false;
                throw th;
            }
        }
    }

    public synchronized void setCompilationFlags(EnumSet<OrtCompileApiFlags> enumSet) {
        checkMutable();
        setCompilationFlags(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, OrtFlags.aggregateToInt(enumSet));
    }

    public synchronized void setEpContextDataWriteCallback(EpContextDataWriteCallback epContextDataWriteCallback) {
        checkMutable();
        Objects.requireNonNull(epContextDataWriteCallback, "callback must not be null");
        long epContextDataWriteCallback2 = setEpContextDataWriteCallback(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, epContextDataWriteCallback);
        long j = this.epContextDataWriteCallbackHandle;
        this.epContextDataWriteCallbackHandle = epContextDataWriteCallback2;
        if (j != 0) {
            releaseEpContextDataCallback(j);
        }
    }

    public synchronized void setEpContextEmbedMode(boolean z) {
        checkMutable();
        setEpContextEmbedMode(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, z);
    }

    public synchronized void setInputModelFromBuffer(ByteBuffer byteBuffer) {
        try {
            checkMutable();
            if (byteBuffer.isDirect()) {
                this.buffer = byteBuffer;
            } else {
                this.buffer = ByteBuffer.allocateDirect(byteBuffer.remaining());
                int iPosition = byteBuffer.position();
                this.buffer.put(byteBuffer);
                this.buffer.rewind();
                byteBuffer.position(iPosition);
            }
            setInputModelFromBuffer(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, this.buffer, this.buffer.position(), this.buffer.remaining());
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setInputModelPath(String str) {
        checkMutable();
        setInputModelPath(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, str);
    }

    public synchronized void setOutputExternalInitializersPath(String str, long j) {
        checkMutable();
        setOutputExternalInitializersPath(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, str, j);
    }

    public synchronized void setOutputModelPath(String str) {
        checkMutable();
        setOutputModelPath(OnnxRuntime.ortApiHandle, OnnxRuntime.ortCompileApiHandle, this.nativeHandle, str);
    }
}
