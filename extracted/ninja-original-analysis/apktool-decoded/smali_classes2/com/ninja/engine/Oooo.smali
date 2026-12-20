.class public abstract Lcom/ninja/engine/Oooo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Lcom/ninja/engine/OoooO0<",
        "*>;>",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 2 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,135:1\n20#2:136\n20#2:137\n20#2:139\n1#3:138\n13536#4,2:140\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n*L\n33#1:136\n48#1:137\n79#1:139\n98#1:140,2\n*E\n"
.end annotation


# instance fields
.field public OooOOoo:[Lcom/ninja/engine/OoooO0;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TS;"
        }
    .end annotation
.end field

.field public OooOo0:I

.field public OooOo00:I

.field public OooOo0O:Lcom/ninja/engine/Ew;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic OooO0o(Lcom/ninja/engine/Oooo;)[Lcom/ninja/engine/OoooO0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ninja/engine/Oooo;->OooOOoo:[Lcom/ninja/engine/OoooO0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic OooO0o0(Lcom/ninja/engine/Oooo;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic OooOOo0()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final OooO()Lcom/ninja/engine/OoooO0;
    .locals 4
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Oooo;->OooOOoo:[Lcom/ninja/engine/OoooO0;

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lcom/ninja/engine/Oooo;->OooOO0O(I)[Lcom/ninja/engine/OoooO0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/ninja/engine/Oooo;->OooOOoo:[Lcom/ninja/engine/OoooO0;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget v2, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 17
    .line 18
    array-length v3, v0

    .line 19
    if-lt v2, v3, :cond_1

    .line 20
    .line 21
    array-length v2, v0

    .line 22
    mul-int/lit8 v2, v2, 0x2

    .line 23
    .line 24
    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "copyOf(this, newSize)"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    move-object v1, v0

    .line 34
    check-cast v1, [Lcom/ninja/engine/OoooO0;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/ninja/engine/Oooo;->OooOOoo:[Lcom/ninja/engine/OoooO0;

    .line 37
    .line 38
    check-cast v0, [Lcom/ninja/engine/OoooO0;

    .line 39
    .line 40
    :cond_1
    :goto_0
    iget v1, p0, Lcom/ninja/engine/Oooo;->OooOo0:I

    .line 41
    .line 42
    :cond_2
    aget-object v2, v0, v1

    .line 43
    .line 44
    if-nez v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/ninja/engine/Oooo;->OooOO0()Lcom/ninja/engine/OoooO0;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    aput-object v2, v0, v1

    .line 51
    .line 52
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    array-length v3, v0

    .line 55
    if-lt v1, v3, :cond_4

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    :cond_4
    invoke-virtual {v2, p0}, Lcom/ninja/engine/OoooO0;->OooO00o(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_2

    .line 63
    .line 64
    iput v1, p0, Lcom/ninja/engine/Oooo;->OooOo0:I

    .line 65
    .line 66
    iget v0, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 67
    .line 68
    const/4 v1, 0x1

    .line 69
    add-int/2addr v0, v1

    .line 70
    iput v0, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 71
    .line 72
    iget-object v0, p0, Lcom/ninja/engine/Oooo;->OooOo0O:Lcom/ninja/engine/Ew;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    monitor-exit p0

    .line 75
    if-eqz v0, :cond_5

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Ew;->Oooooo(I)Z

    .line 78
    .line 79
    .line 80
    :cond_5
    return-object v2

    .line 81
    :goto_1
    monitor-exit p0

    .line 82
    throw v0
.end method

.method public abstract OooOO0()Lcom/ninja/engine/OoooO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation
.end method

.method public abstract OooOO0O(I)[Lcom/ninja/engine/OoooO0;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)[TS;"
        }
    .end annotation
.end method

.method public final OooOOO(Lcom/ninja/engine/OoooO0;)V
    .locals 6
    .param p1    # Lcom/ninja/engine/OoooO0;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget v0, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 3
    .line 4
    const/4 v1, -0x1

    .line 5
    add-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 7
    .line 8
    iget-object v2, p0, Lcom/ninja/engine/Oooo;->OooOo0O:Lcom/ninja/engine/Ew;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iput v3, p0, Lcom/ninja/engine/Oooo;->OooOo0:I

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    :goto_0
    invoke-virtual {p1, p0}, Lcom/ninja/engine/OoooO0;->OooO0O0(Ljava/lang/Object;)[Lcom/ninja/engine/oOo00OOO;

    .line 19
    .line 20
    .line 21
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    monitor-exit p0

    .line 23
    array-length v0, p1

    .line 24
    :goto_1
    if-ge v3, v0, :cond_2

    .line 25
    .line 26
    aget-object v4, p1, v3

    .line 27
    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    sget-object v5, Lcom/ninja/engine/Zm;->OooOo00:Lcom/ninja/engine/Zm$OooO00o;

    .line 31
    .line 32
    sget-object v5, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 33
    .line 34
    invoke-static {v5}, Lcom/ninja/engine/Zm;->OooO0O0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    invoke-interface {v4, v5}, Lcom/ninja/engine/oOo00OOO;->OooOo0O(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    if-eqz v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Lcom/ninja/engine/Ew;->Oooooo(I)Z

    .line 47
    .line 48
    .line 49
    :cond_3
    return-void

    .line 50
    :goto_2
    monitor-exit p0

    .line 51
    throw p1
.end method

.method public final OooOOO0(Lcom/ninja/engine/oo0OO00;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/oo0OO00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/oo0OO00<",
            "-TS;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Oooo;->OooO0o0(Lcom/ninja/engine/Oooo;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p0}, Lcom/ninja/engine/Oooo;->OooO0o(Lcom/ninja/engine/Oooo;)[Lcom/ninja/engine/OoooO0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    array-length v1, v0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_2

    .line 17
    .line 18
    aget-object v3, v0, v2

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-interface {p1, v3}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    return-void
.end method

.method public final OooOOOO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooOOOo()[Lcom/ninja/engine/OoooO0;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[TS;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Oooo;->OooOOoo:[Lcom/ninja/engine/OoooO0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooOo()Lcom/ninja/engine/fv;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/fv<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/ninja/engine/Oooo;->OooOo0O:Lcom/ninja/engine/Ew;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/ninja/engine/Ew;

    .line 7
    .line 8
    iget v1, p0, Lcom/ninja/engine/Oooo;->OooOo00:I

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lcom/ninja/engine/Ew;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/ninja/engine/Oooo;->OooOo0O:Lcom/ninja/engine/Ew;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit p0

    .line 19
    return-object v0

    .line 20
    :goto_1
    monitor-exit p0

    .line 21
    throw v0
.end method
