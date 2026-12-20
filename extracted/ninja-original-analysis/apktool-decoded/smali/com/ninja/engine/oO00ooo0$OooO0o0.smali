.class public final Lcom/ninja/engine/oO00ooo0$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oO00ooo0$OooO0Oo;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO00ooo0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0o0"
.end annotation


# instance fields
.field public OooO00o:Landroid/content/ClipData;
    .annotation build Lcom/ninja/engine/da;
    .end annotation
.end field

.field public OooO0O0:I

.field public OooO0OO:I

.field public OooO0Oo:Landroid/net/Uri;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public OooO0o0:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/ClipData;I)V
    .locals 0
    .param p1    # Landroid/content/ClipData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO00o:Landroid/content/ClipData;

    iput p2, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0O0:I

    return-void
.end method

.method public constructor <init>(Lcom/ninja/engine/oO00ooo0;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oO00ooo0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooO0OO()Landroid/content/ClipData;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO00o:Landroid/content/ClipData;

    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooO0oO()I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0O0:I

    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooO0o0()I

    move-result v0

    iput v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0OO:I

    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooO0o()Landroid/net/Uri;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0Oo:Landroid/net/Uri;

    invoke-virtual {p1}, Lcom/ninja/engine/oO00ooo0;->OooO0Oo()Landroid/os/Bundle;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0o0:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oO00ooo0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/oO00ooo0;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/oO00ooo0$OooO0oo;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/ninja/engine/oO00ooo0$OooO0oo;-><init>(Lcom/ninja/engine/oO00ooo0$OooO0o0;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Lcom/ninja/engine/oO00ooo0;-><init>(Lcom/ninja/engine/oO00ooo0$OooO0oO;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public OooO0O0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0O0:I

    .line 2
    .line 3
    return-void
.end method

.method public OooO0OO(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0o0:Landroid/os/Bundle;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0Oo(Landroid/net/Uri;)V
    .locals 0
    .param p1    # Landroid/net/Uri;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0Oo:Landroid/net/Uri;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o(Landroid/content/ClipData;)V
    .locals 0
    .param p1    # Landroid/content/ClipData;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO00o:Landroid/content/ClipData;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0o0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oO00ooo0$OooO0o0;->OooO0OO:I

    .line 2
    .line 3
    return-void
.end method
