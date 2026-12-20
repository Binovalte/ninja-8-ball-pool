.class public Lcom/ninja/engine/oO00OoOo;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO0o:Lcom/ninja/engine/oO00OoOo;


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:Ljava/lang/String;

.field public OooO0Oo:Lcom/ninja/engine/ooOO00Oo;

.field public OooO0o0:Lcom/ninja/engine/oO0oo;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00OoOo;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/oO00OoOo;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/oO00OoOo;->OooO0o:Lcom/ninja/engine/oO00OoOo;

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

.method public static OooO0Oo()Lcom/ninja/engine/oO00OoOo;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oO00OoOo;->OooO0o:Lcom/ninja/engine/oO00OoOo;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public OooO00o()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0O0:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oO00OoOo;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0O0:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x4e20

    .line 13
    .line 14
    iput v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0O0:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_1
    :goto_2
    iget v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0O0:I

    .line 24
    .line 25
    return v0
.end method

.method public OooO0O0()Lcom/ninja/engine/oO0oo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0o0:Lcom/ninja/engine/oO0oo;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oO00OoOo;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0o0:Lcom/ninja/engine/oO0oo;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/V9;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/ninja/engine/V9;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0o0:Lcom/ninja/engine/oO0oo;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0o0:Lcom/ninja/engine/oO0oo;

    .line 27
    .line 28
    return-object v0
.end method

.method public OooO0OO()Lcom/ninja/engine/ooOO00Oo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0Oo:Lcom/ninja/engine/ooOO00Oo;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oO00OoOo;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0Oo:Lcom/ninja/engine/ooOO00Oo;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/ninja/engine/oOO00OOo;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/ninja/engine/oOO00OOo;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0Oo:Lcom/ninja/engine/ooOO00Oo;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0Oo:Lcom/ninja/engine/ooOO00Oo;

    .line 27
    .line 28
    invoke-interface {v0}, Lcom/ninja/engine/ooOO00Oo;->OooOO0o()Lcom/ninja/engine/ooOO00Oo;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public OooO0o()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0OO:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oO00OoOo;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0OO:Ljava/lang/String;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const-string v1, "PRDownloader"

    .line 13
    .line 14
    iput-object v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO0OO:Ljava/lang/String;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0OO:Ljava/lang/String;

    .line 24
    .line 25
    return-object v0
.end method

.method public OooO0o0()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO00o:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/ninja/engine/oO00OoOo;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO00o:I

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/16 v1, 0x4e20

    .line 13
    .line 14
    iput v1, p0, Lcom/ninja/engine/oO00OoOo;->OooO00o:I

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    :goto_0
    monitor-exit v0

    .line 20
    goto :goto_2

    .line 21
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw v1

    .line 23
    :cond_1
    :goto_2
    iget v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO00o:I

    .line 24
    .line 25
    return v0
.end method

.method public OooO0oO(Landroid/content/Context;Lcom/ninja/engine/Tc;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/Tc;->OooO0OO()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO00o:I

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/ninja/engine/Tc;->OooO00o()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0O0:I

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/ninja/engine/Tc;->OooO0Oo()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0OO:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/ninja/engine/Tc;->OooO0O0()Lcom/ninja/engine/ooOO00Oo;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0Oo:Lcom/ninja/engine/ooOO00Oo;

    .line 24
    .line 25
    invoke-virtual {p2}, Lcom/ninja/engine/Tc;->OooO0o0()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    new-instance v0, Lcom/ninja/engine/o00oOOOo;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Lcom/ninja/engine/o00oOOOo;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance v0, Lcom/ninja/engine/V9;

    .line 38
    .line 39
    invoke-direct {v0}, Lcom/ninja/engine/V9;-><init>()V

    .line 40
    .line 41
    .line 42
    :goto_0
    iput-object v0, p0, Lcom/ninja/engine/oO00OoOo;->OooO0o0:Lcom/ninja/engine/oO0oo;

    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/ninja/engine/Tc;->OooO0o0()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    const/16 p1, 0x1e

    .line 51
    .line 52
    invoke-static {p1}, Lcom/ninja/engine/Sc;->OooO0Oo(I)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method
