.class public final Lcom/ninja/engine/j$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/w;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0O0:Lcom/ninja/engine/v;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0OO:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0OO:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/j;
    .locals 5
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/j;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/j$OooO0O0;->OooO00o:Lcom/ninja/engine/w;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0O0:Lcom/ninja/engine/v;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0OO:Z

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/ninja/engine/j;-><init>(Lcom/ninja/engine/w;Lcom/ninja/engine/v;ZLcom/ninja/engine/j$OooO00o;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public OooO0O0(Z)Lcom/ninja/engine/j$OooO0O0;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0OO:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0OO(Ljava/io/File;)Lcom/ninja/engine/j$OooO0O0;
    .locals 1
    .param p1    # Ljava/io/File;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0O0:Lcom/ninja/engine/v;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/j$OooO0O0$OooO00o;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/j$OooO0O0$OooO00o;-><init>(Lcom/ninja/engine/j$OooO0O0;Ljava/io/File;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0O0:Lcom/ninja/engine/v;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "There is already a cache provider!"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public OooO0Oo(Lcom/ninja/engine/v;)Lcom/ninja/engine/j$OooO0O0;
    .locals 1
    .param p1    # Lcom/ninja/engine/v;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0O0:Lcom/ninja/engine/v;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/j$OooO0O0$OooO0O0;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/j$OooO0O0$OooO0O0;-><init>(Lcom/ninja/engine/j$OooO0O0;Lcom/ninja/engine/v;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/j$OooO0O0;->OooO0O0:Lcom/ninja/engine/v;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string v0, "There is already a cache provider!"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public OooO0o0(Lcom/ninja/engine/w;)Lcom/ninja/engine/j$OooO0O0;
    .locals 0
    .param p1    # Lcom/ninja/engine/w;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/j$OooO0O0;->OooO00o:Lcom/ninja/engine/w;

    .line 2
    .line 3
    return-object p0
.end method
