.class public Lcom/ninja/engine/zE$OooO00o;
.super Lcom/ninja/engine/ooOOO0o$OooO0O0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/zE;->OooO0OO()Lcom/ninja/engine/ooOOO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO0Oo:Lcom/ninja/engine/zE;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/zE;)V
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
    iput-object p1, p0, Lcom/ninja/engine/zE$OooO00o;->OooO0Oo:Lcom/ninja/engine/zE;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/ooOOO0o$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(ZZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/ninja/engine/zE$OooO00o;->OooO0Oo:Lcom/ninja/engine/zE;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/ninja/engine/zE;->OooO0Oo:Lcom/ninja/engine/um;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    const/4 p2, 0x3

    .line 10
    :goto_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p1, p2}, Lcom/ninja/engine/um;->OooOOo0(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 p2, 0x2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object p1, p0, Lcom/ninja/engine/zE$OooO00o;->OooO0Oo:Lcom/ninja/engine/zE;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/ninja/engine/zE;->OooO0Oo:Lcom/ninja/engine/um;

    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    goto :goto_0

    .line 26
    :goto_1
    return-void
.end method
