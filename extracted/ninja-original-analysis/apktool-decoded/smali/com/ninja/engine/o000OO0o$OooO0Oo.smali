.class public final Lcom/ninja/engine/o000OO0o$OooO0Oo;
.super Ljava/lang/ref/WeakReference;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/PH;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o000OO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ref/WeakReference<",
        "Lcom/ninja/engine/oOo00oo<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final OooO00o:Lcom/ninja/engine/ooooOoO;

.field public final OooO0O0:Z

.field public OooO0OO:Lcom/ninja/engine/vm;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/vm<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooooOoO;Lcom/ninja/engine/oOo00oo;Ljava/lang/ref/ReferenceQueue;Z)V
    .locals 0
    .param p1    # Lcom/ninja/engine/ooooOoO;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Lcom/ninja/engine/oOo00oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p3    # Ljava/lang/ref/ReferenceQueue;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/ooooOoO;",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;",
            "Ljava/lang/ref/ReferenceQueue<",
            "-",
            "Lcom/ninja/engine/oOo00oo<",
            "*>;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2, p3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/ninja/engine/ooooOoO;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO00o:Lcom/ninja/engine/ooooOoO;

    .line 11
    .line 12
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00oo;->OooO0o()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    if-eqz p4, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00oo;->OooO0o0()Lcom/ninja/engine/vm;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, Lcom/ninja/engine/hh;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/ninja/engine/vm;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO0OO:Lcom/ninja/engine/vm;

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/ninja/engine/oOo00oo;->OooO0o()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput-boolean p1, p0, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO0O0:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public OooO00o()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/ninja/engine/o000OO0o$OooO0Oo;->OooO0OO:Lcom/ninja/engine/vm;

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->clear()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
