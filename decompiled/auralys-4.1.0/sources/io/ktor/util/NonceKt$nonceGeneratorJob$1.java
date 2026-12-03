package io.ktor.util;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.PlatformRandom;
import kotlin.random.Random;
import kotlin.text.HexExtensionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.util.NonceKt$nonceGeneratorJob$1", f = "Nonce.kt", l = {113}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class NonceKt$nonceGeneratorJob$1 extends SuspendLambda implements Function2 {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    public NonceKt$nonceGeneratorJob$1(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NonceKt$nonceGeneratorJob$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((NonceKt$nonceGeneratorJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0092 A[Catch: all -> 0x003b, LOOP:0: B:14:0x0090->B:15:0x0092, LOOP_END, TryCatch #1 {all -> 0x003b, blocks: (B:6:0x0036, B:28:0x010f, B:31:0x0114, B:33:0x011a, B:13:0x0088, B:15:0x0092, B:16:0x009e, B:18:0x00af, B:20:0x00c5, B:22:0x00d2, B:23:0x00e3, B:25:0x00f0, B:26:0x0101, B:19:0x00c2), top: B:49:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00af A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:6:0x0036, B:28:0x010f, B:31:0x0114, B:33:0x011a, B:13:0x0088, B:15:0x0092, B:16:0x009e, B:18:0x00af, B:20:0x00c5, B:22:0x00d2, B:23:0x00e3, B:25:0x00f0, B:26:0x0101, B:19:0x00c2), top: B:49:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:6:0x0036, B:28:0x010f, B:31:0x0114, B:33:0x011a, B:13:0x0088, B:15:0x0092, B:16:0x009e, B:18:0x00af, B:20:0x00c5, B:22:0x00d2, B:23:0x00e3, B:25:0x00f0, B:26:0x0101, B:19:0x00c2), top: B:49:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d2 A[Catch: all -> 0x003b, LOOP:1: B:21:0x00d0->B:22:0x00d2, LOOP_END, TryCatch #1 {all -> 0x003b, blocks: (B:6:0x0036, B:28:0x010f, B:31:0x0114, B:33:0x011a, B:13:0x0088, B:15:0x0092, B:16:0x009e, B:18:0x00af, B:20:0x00c5, B:22:0x00d2, B:23:0x00e3, B:25:0x00f0, B:26:0x0101, B:19:0x00c2), top: B:49:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f0 A[Catch: all -> 0x003b, LOOP:2: B:24:0x00ee->B:25:0x00f0, LOOP_END, TryCatch #1 {all -> 0x003b, blocks: (B:6:0x0036, B:28:0x010f, B:31:0x0114, B:33:0x011a, B:13:0x0088, B:15:0x0092, B:16:0x009e, B:18:0x00af, B:20:0x00c5, B:22:0x00d2, B:23:0x00e3, B:25:0x00f0, B:26:0x0101, B:19:0x00c2), top: B:49:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010f A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:6:0x0036, B:28:0x010f, B:31:0x0114, B:33:0x011a, B:13:0x0088, B:15:0x0092, B:16:0x009e, B:18:0x00af, B:20:0x00c5, B:22:0x00d2, B:23:0x00e3, B:25:0x00f0, B:26:0x0101, B:19:0x00c2), top: B:49:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015d  */
    /* JADX WARN: Type inference failed for: r11v7, types: [kotlin.random.Random] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0101 -> B:27:0x010d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0113 -> B:39:0x0157). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0118 -> B:39:0x0157). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0141 -> B:38:0x014c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        String[] strArr;
        SecureRandom secureRandomLookupSecureRandom;
        SecureRandom secureRandom;
        PlatformRandom platformRandom;
        byte[] bArr;
        byte[] bArr2;
        long j;
        Channel channel;
        int length;
        int i;
        long jCurrentTimeMillis;
        int length2;
        int i2;
        int i3;
        int length3;
        int length4;
        String[] strArr2;
        long j2;
        int i4;
        byte[] bArr3;
        byte[] bArr4;
        SecureRandom secureRandom2;
        PlatformRandom platformRandom2;
        long j3;
        int i5 = this.label;
        Object obj2 = null;
        int i6 = 1;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            Channel nonceChannel = NonceKt.getNonceChannel();
            strArr = new String[NonceKt.SECURE_NONCE_COUNT * 2];
            secureRandomLookupSecureRandom = NonceKt.lookupSecureRandom();
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
            secureRandom.getClass();
            platformRandom = new PlatformRandom(secureRandom);
            bArr = new byte[(NonceKt.SECURE_NONCE_COUNT * 16) / NonceKt.INSECURE_NONCE_COUNT_FACTOR];
            bArr2 = new byte[NonceKt.SECURE_NONCE_COUNT * 16];
            secureRandom.setSeed(secureRandomLookupSecureRandom.generateSeed(NonceKt.SECURE_RESEED_BYTES));
            j = 0;
            channel = nonceChannel;
            secureRandomLookupSecureRandom.nextBytes(bArr);
            secureRandom.nextBytes(bArr2);
            length = bArr.length;
            while (i < length) {
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j <= NonceKt.SECURE_RESEED_PERIOD) {
            }
            String hexString$default = HexExtensionsKt.toHexString$default(bArr2);
            length2 = hexString$default.length() / 32;
            i2 = 0;
            while (i2 < length2) {
            }
            i3 = i6;
            strArr.getClass();
            platformRandom.getClass();
            while (length3 > 0) {
            }
            length4 = strArr.length / 2;
            strArr2 = strArr;
            j2 = j;
            i4 = 0;
            bArr3 = bArr;
            bArr4 = bArr2;
            secureRandom2 = secureRandom;
            platformRandom2 = platformRandom;
            j3 = jCurrentTimeMillis;
            if (i4 >= length4) {
            }
        } else {
            if (i5 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            length4 = this.I$1;
            i4 = this.I$0;
            long j4 = this.J$1;
            long j5 = this.J$0;
            byte[] bArr5 = (byte[]) this.L$6;
            bArr3 = (byte[]) this.L$5;
            ?? r11 = (Random) this.L$4;
            SecureRandom secureRandom3 = (SecureRandom) this.L$3;
            SecureRandom secureRandom4 = (SecureRandom) this.L$2;
            String[] strArr3 = (String[]) this.L$1;
            channel = (Channel) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                PlatformRandom platformRandom3 = r11;
                PlatformRandom platformRandom4 = platformRandom3;
                bArr4 = bArr5;
                platformRandom2 = platformRandom4;
                strArr2 = strArr3;
                secureRandom2 = secureRandom3;
                j3 = j4;
                secureRandomLookupSecureRandom = secureRandom4;
                j2 = j5;
                i3 = 1;
                i4++;
                obj2 = null;
                if (i4 >= length4) {
                    String str = strArr2[i4];
                    if (str != null && str.length() > 0) {
                        this.L$0 = channel;
                        this.L$1 = strArr2;
                        this.L$2 = secureRandomLookupSecureRandom;
                        this.L$3 = secureRandom2;
                        this.L$4 = platformRandom2;
                        this.L$5 = bArr3;
                        this.L$6 = bArr4;
                        this.L$7 = obj2;
                        this.L$8 = obj2;
                        this.J$0 = j2;
                        this.J$1 = j3;
                        this.I$0 = i4;
                        this.I$1 = length4;
                        this.label = i3;
                        Object objSend = channel.send(str, this);
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objSend == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        byte[] bArr6 = bArr4;
                        platformRandom3 = platformRandom2;
                        bArr5 = bArr6;
                        strArr3 = strArr2;
                        long j6 = j2;
                        secureRandom4 = secureRandomLookupSecureRandom;
                        j4 = j3;
                        secureRandom3 = secureRandom2;
                        j5 = j6;
                        PlatformRandom platformRandom42 = platformRandom3;
                        bArr4 = bArr5;
                        platformRandom2 = platformRandom42;
                        strArr2 = strArr3;
                        secureRandom2 = secureRandom3;
                        j3 = j4;
                        secureRandomLookupSecureRandom = secureRandom4;
                        j2 = j5;
                    }
                    i3 = 1;
                    i4++;
                    obj2 = null;
                    if (i4 >= length4) {
                        strArr = strArr2;
                        secureRandom = secureRandom2;
                        platformRandom = platformRandom2;
                        bArr = bArr3;
                        bArr2 = bArr4;
                        j = j2;
                        i6 = i3;
                        secureRandomLookupSecureRandom.nextBytes(bArr);
                        secureRandom.nextBytes(bArr2);
                        length = bArr.length;
                        for (i = 0; i < length; i++) {
                            bArr2[NonceKt.INSECURE_NONCE_COUNT_FACTOR * i] = bArr[i];
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - j <= NonceKt.SECURE_RESEED_PERIOD) {
                            secureRandom.setSeed(j - jCurrentTimeMillis);
                            secureRandom.setSeed(secureRandomLookupSecureRandom.generateSeed(NonceKt.SECURE_RESEED_BYTES));
                            j = jCurrentTimeMillis;
                        } else {
                            secureRandom.setSeed(bArr);
                        }
                        String hexString$default2 = HexExtensionsKt.toHexString$default(bArr2);
                        length2 = hexString$default2.length() / 32;
                        i2 = 0;
                        while (i2 < length2) {
                            int i7 = i2 * 32;
                            strArr[i2] = hexString$default2.substring(i7, i7 + 32);
                            i2++;
                            i6 = i6;
                        }
                        i3 = i6;
                        strArr.getClass();
                        platformRandom.getClass();
                        for (length3 = strArr.length - 1; length3 > 0; length3--) {
                            int iNextInt = platformRandom.nextInt(length3 + 1);
                            String str2 = strArr[length3];
                            strArr[length3] = strArr[iNextInt];
                            strArr[iNextInt] = str2;
                        }
                        length4 = strArr.length / 2;
                        strArr2 = strArr;
                        j2 = j;
                        i4 = 0;
                        bArr3 = bArr;
                        bArr4 = bArr2;
                        secureRandom2 = secureRandom;
                        platformRandom2 = platformRandom;
                        j3 = jCurrentTimeMillis;
                        if (i4 >= length4) {
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    channel.close(th);
                    channel.close(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    channel.close(null);
                    throw th2;
                }
            }
        }
    }
}
