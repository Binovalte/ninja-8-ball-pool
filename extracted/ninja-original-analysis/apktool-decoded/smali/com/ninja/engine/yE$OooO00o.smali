.class public Lcom/ninja/engine/yE$OooO00o;
.super Lcom/ninja/engine/ooOOO$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/yE;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/ninja/engine/yE;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/yE;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/yE$OooO00o;->OooO0Oo:Lcom/ninja/engine/yE;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ooOOO$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/ooOOO0o;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/ooOOO0o;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Lcom/ninja/engine/xE;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Lcom/ninja/engine/xE;-><init>(Lcom/ninja/engine/ooOOO0o;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/yE$OooO00o;->OooO0Oo:Lcom/ninja/engine/yE;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lcom/ninja/engine/yE;->OooO00o(Lcom/ninja/engine/xE;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
