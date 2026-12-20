.class public Lcom/ninja/engine/j$OooO0O0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/j$OooO0O0;->OooO0Oo(Lcom/ninja/engine/v;)Lcom/ninja/engine/j$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/v;

.field public final synthetic OooO0O0:Lcom/ninja/engine/j$OooO0O0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/j$OooO0O0;Lcom/ninja/engine/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/j$OooO0O0$OooO0O0;->OooO0O0:Lcom/ninja/engine/j$OooO0O0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/j$OooO0O0$OooO0O0;->OooO00o:Lcom/ninja/engine/v;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Ljava/io/File;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/j$OooO0O0$OooO0O0;->OooO00o:Lcom/ninja/engine/v;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/v;->OooO00o()Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v1, "cache file must be a directory"

    .line 17
    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw v0
.end method
