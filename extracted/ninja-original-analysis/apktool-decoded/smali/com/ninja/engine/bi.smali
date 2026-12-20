.class public final Lcom/ninja/engine/bi;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/am;
    api = 0x23
.end annotation


# instance fields
.field public final OooO00o:I

.field public final OooO0O0:Landroid/os/Bundle;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0OO:Ljava/lang/String;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field

.field public final OooO0Oo:Landroid/os/CancellationSignal;
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILandroid/os/Bundle;Ljava/lang/String;Landroid/os/CancellationSignal;)V
    .locals 1
    .param p2    # Landroid/os/Bundle;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .param p4    # Landroid/os/CancellationSignal;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    const-string v0, "params"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lcom/ninja/engine/bi;->OooO00o:I

    .line 10
    .line 11
    iput-object p2, p0, Lcom/ninja/engine/bi;->OooO0O0:Landroid/os/Bundle;

    .line 12
    .line 13
    iput-object p3, p0, Lcom/ninja/engine/bi;->OooO0OO:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p4, p0, Lcom/ninja/engine/bi;->OooO0Oo:Landroid/os/CancellationSignal;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final OooO00o()Landroid/os/CancellationSignal;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bi;->OooO0Oo:Landroid/os/CancellationSignal;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0O0()Landroid/os/Bundle;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bi;->OooO0O0:Landroid/os/Bundle;

    .line 2
    .line 3
    return-object v0
.end method

.method public final OooO0OO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/bi;->OooO00o:I

    .line 2
    .line 3
    return v0
.end method

.method public final OooO0Oo()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/bi;->OooO0OO:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
