.class public Lcom/ninja/engine/o0o000o0$OooO0Oo$OooO00o;
.super Lcom/ninja/engine/Oooo0o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0o000o0$OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/Oooo0o0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooOoOO:Lcom/ninja/engine/o0o000o0$OooO0Oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0o000o0$OooO0Oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo$OooO00o;->OooOoOO:Lcom/ninja/engine/o0o000o0$OooO0Oo;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/Oooo0o0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooOOO()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000o0$OooO0Oo$OooO00o;->OooOoOO:Lcom/ninja/engine/o0o000o0$OooO0Oo;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/ninja/engine/o0o000o0$OooO0Oo;->OooOOoo:Ljava/lang/ref/WeakReference;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/ninja/engine/o0o000o0$OooO00o;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string v0, "Completer object has been garbage collected, future will fail soon"

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v2, "tag=["

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    iget-object v0, v0, Lcom/ninja/engine/o0o000o0$OooO00o;->OooO00o:Ljava/lang/Object;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, "]"

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
