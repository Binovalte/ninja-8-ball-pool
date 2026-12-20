.class public final Lcom/ninja/engine/o0o00Oo0;
.super Lcom/ninja/engine/o0o00OOO;
.source "SourceFile"


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/Up;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooOo00:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/Up;I)V
    .locals 0
    .param p1    # Lcom/ninja/engine/Up;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/o0o00OOO;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/o0o00Oo0;->OooOOoo:Lcom/ninja/engine/Up;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/o0o00Oo0;->OooOo00:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0OO(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0o00Oo0;->OooOOoo:Lcom/ninja/engine/Up;

    .line 2
    .line 3
    iget v0, p0, Lcom/ninja/engine/o0o00Oo0;->OooOo00:I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/ninja/engine/Up;->OooOOoo(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic OooOoO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0o00Oo0;->OooO0OO(Ljava/lang/Throwable;)V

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
    const-string v1, "CancelSemaphoreAcquisitionHandler["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lcom/ninja/engine/o0o00Oo0;->OooOOoo:Lcom/ninja/engine/Up;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v1, p0, Lcom/ninja/engine/o0o00Oo0;->OooOo00:I

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const/16 v1, 0x5d

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
