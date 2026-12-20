.class public Lcom/ninja/engine/Gx$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/NG$OooO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Gx;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public OooOOoo:Z

.field public final synthetic OooOo00:Lcom/ninja/engine/Gx;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Gx;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/Gx$OooO0O0;->OooOo00:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/Gx$OooO0O0;->OooOOoo:Z

    .line 2
    .line 3
    return-void
.end method

.method public OooO0Oo(Lcom/ninja/engine/NG;Lcom/ninja/engine/fd;Lcom/ninja/engine/fd;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/NG;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/fd;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .param p3    # Lcom/ninja/engine/fd;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/Gx$OooO0O0;->OooOo00:Lcom/ninja/engine/Gx;

    .line 2
    .line 3
    iget-object v0, p2, Lcom/ninja/engine/Gx;->Oooooo:Lcom/ninja/engine/NG;

    .line 4
    .line 5
    if-ne v0, p1, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/ninja/engine/Gx$OooO0O0;->OooOOoo:Z

    .line 8
    .line 9
    invoke-virtual {p2, p3, p1}, Lcom/ninja/engine/Gx;->OoooO(Lcom/ninja/engine/fd;Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
