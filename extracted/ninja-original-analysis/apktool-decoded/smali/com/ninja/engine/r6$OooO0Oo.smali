.class public Lcom/ninja/engine/r6$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/r6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0Oo"
.end annotation


# static fields
.field public static OooO:Lcom/ninja/engine/r6$OooO0Oo;

.field public static final OooOO0:Ljava/lang/Object;


# instance fields
.field public OooO00o:Lcom/ninja/engine/r6$OooO0Oo;

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I

.field public OooO0oO:I

.field public OooO0oo:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/r6$OooO0Oo;->OooOO0:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(III)Lcom/ninja/engine/r6$OooO0Oo;
    .locals 7

    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    move v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0(IIIIIILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static OooO0O0(IIIIIILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;
    .locals 3

    .line 1
    sget-object v0, Lcom/ninja/engine/r6$OooO0Oo;->OooOO0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO:Lcom/ninja/engine/r6$OooO0Oo;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/ninja/engine/r6$OooO0Oo;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/ninja/engine/r6$OooO0Oo;-><init>()V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v2, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o:Lcom/ninja/engine/r6$OooO0Oo;

    .line 17
    .line 18
    sput-object v2, Lcom/ninja/engine/r6$OooO0Oo;->OooO:Lcom/ninja/engine/r6$OooO0Oo;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o:Lcom/ninja/engine/r6$OooO0Oo;

    .line 22
    .line 23
    :goto_0
    iput p0, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0:I

    .line 24
    .line 25
    iput p1, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 26
    .line 27
    iput p2, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0Oo:I

    .line 28
    .line 29
    iput p3, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0o0:I

    .line 30
    .line 31
    iput p4, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0o:I

    .line 32
    .line 33
    iput p5, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oO:I

    .line 34
    .line 35
    iput-object p6, v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oo:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-exit v0

    .line 38
    return-object v1

    .line 39
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p0
.end method

.method public static OooO0OO(IILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;
    .locals 7

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    move v0, p0

    .line 6
    move v1, p1

    .line 7
    move-object v6, p2

    .line 8
    invoke-static/range {v0 .. v6}, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0(IIIIIILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method


# virtual methods
.method public OooO0Oo()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o:Lcom/ninja/engine/r6$OooO0Oo;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oO:I

    .line 6
    .line 7
    iput v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0o:I

    .line 8
    .line 9
    iput v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0o0:I

    .line 10
    .line 11
    iput v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0Oo:I

    .line 12
    .line 13
    iput v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO:I

    .line 14
    .line 15
    iput v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0O0:I

    .line 16
    .line 17
    iput-object v0, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO0oo:Ljava/lang/Object;

    .line 18
    .line 19
    sget-object v0, Lcom/ninja/engine/r6$OooO0Oo;->OooOO0:Ljava/lang/Object;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    sget-object v1, Lcom/ninja/engine/r6$OooO0Oo;->OooO:Lcom/ninja/engine/r6$OooO0Oo;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iput-object v1, p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o:Lcom/ninja/engine/r6$OooO0Oo;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception v1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    sput-object p0, Lcom/ninja/engine/r6$OooO0Oo;->OooO:Lcom/ninja/engine/r6$OooO0Oo;

    .line 32
    .line 33
    monitor-exit v0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw v1
.end method
