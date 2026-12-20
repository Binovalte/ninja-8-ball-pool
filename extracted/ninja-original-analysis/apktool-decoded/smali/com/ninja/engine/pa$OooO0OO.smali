.class public Lcom/ninja/engine/pa$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/pa;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/pa;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/pa;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcom/ninja/engine/pa;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/ninja/engine/pa$OooO0OO;->OooO00o:Lcom/ninja/engine/pa;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/pa;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/pa$OooO0OO;->OooO00o:Lcom/ninja/engine/pa;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/String;)Lcom/ninja/engine/pa$OooO0OO;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/pa$OooO0OO;->OooO00o:Lcom/ninja/engine/pa;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/pa;->OooO0OO:Ljava/lang/String;

    .line 4
    .line 5
    return-object p0
.end method

.method public OooO0OO(Ljava/lang/CharSequence;)Lcom/ninja/engine/pa$OooO0OO;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/pa$OooO0OO;->OooO00o:Lcom/ninja/engine/pa;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/ninja/engine/pa;->OooO0O0:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object p0
.end method
