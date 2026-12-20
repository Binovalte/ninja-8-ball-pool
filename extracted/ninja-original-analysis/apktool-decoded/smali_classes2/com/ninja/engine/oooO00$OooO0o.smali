.class public final Lcom/ninja/engine/oooO00$OooO0o;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/eu;
    value = {
        "SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n166#2:270\n*E\n"
    }
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oooO00;->OooO0OO(Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;Lcom/ninja/engine/oOo00OOO;)Lcom/ninja/engine/oOo00OOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIntrinsicsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt$createCoroutineFromSuspendFunction$2\n+ 2 IntrinsicsJvm.kt\nkotlin/coroutines/intrinsics/IntrinsicsKt__IntrinsicsJvmKt\n*L\n1#1,269:1\n166#2:270\n*E\n"
.end annotation


# instance fields
.field public final synthetic OooOo:Ljava/lang/Object;

.field public OooOo0O:I

.field public final synthetic OooOo0o:Lcom/ninja/engine/oo0OO0oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;Lcom/ninja/engine/oo0OO0oo;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo:Ljava/lang/Object;

    .line 4
    .line 5
    const-string p3, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>"

    .line 6
    .line 7
    invoke-static {p1, p3}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/oO0O0ooO;-><init>(Lcom/ninja/engine/oOo00OOO;Lcom/ninja/engine/oO0OoO;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public Oooo00O(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo0O:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    iput v1, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo0O:I

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string v0, "This coroutine had already completed"

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1

    .line 27
    :cond_1
    iput v2, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo0O:I

    .line 28
    .line 29
    invoke-static {p1}, Lcom/ninja/engine/an;->OooOOO(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OO0oo;

    .line 33
    .line 34
    const-string v0, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>"

    .line 35
    .line 36
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo0o:Lcom/ninja/engine/oo0OO0oo;

    .line 40
    .line 41
    invoke-static {p1, v1}, Lcom/ninja/engine/YB;->OooOOo0(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    check-cast p1, Lcom/ninja/engine/oo0OO0oo;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/ninja/engine/oooO00$OooO0o;->OooOo:Ljava/lang/Object;

    .line 48
    .line 49
    invoke-interface {p1, v0, p0}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    :goto_0
    return-object p1
.end method
