.class public final Lcom/ninja/engine/OooOo00$OooO0o;
.super Lcom/ninja/engine/o0OOO00;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/OooOo00;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "OooO0o"
.end annotation


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/Uk;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/Uk<",
            "*>;"
        }
    .end annotation
.end field

.field public final synthetic OooOo00:Lcom/ninja/engine/OooOo00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/OooOo00<",
            "TE;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/OooOo00;Lcom/ninja/engine/Uk;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/OooOo00;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Uk<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0o;->OooOo00:Lcom/ninja/engine/OooOo00;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o0OOO00;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/OooOo00$OooO0o;->OooOOoo:Lcom/ninja/engine/Uk;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0OO(Ljava/lang/Throwable;)V
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0o;->OooOOoo:Lcom/ninja/engine/Uk;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/OoO00;->o0000()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/OooOo00$OooO0o;->OooOo00:Lcom/ninja/engine/OooOo00;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/ninja/engine/OooOo00;->o00O0O()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/OooOo00$OooO0o;->OooO0OO(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    .line 7
    .line 8
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "RemoveReceiveOnCancel["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/OooOo00$OooO0o;->OooOOoo:Lcom/ninja/engine/Uk;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 v1, 0x5d

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method
