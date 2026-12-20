.class public Lcom/ninja/engine/r6$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/iz$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/r6;->OooO00o(Lcom/ninja/engine/iz$OooO0O0;)Lcom/ninja/engine/iz$OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/iz$OooO0O0<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final OooO0o:I = 0x1

.field public static final OooO0oO:I = 0x2

.field public static final OooO0oo:I = 0x3


# instance fields
.field public final OooO00o:Lcom/ninja/engine/r6$OooO0OO;

.field public final OooO0O0:Landroid/os/Handler;

.field public OooO0OO:Ljava/lang/Runnable;

.field public final synthetic OooO0Oo:Lcom/ninja/engine/iz$OooO0O0;

.field public final synthetic OooO0o0:Lcom/ninja/engine/r6;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/r6;Lcom/ninja/engine/iz$OooO0O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO00o;->OooO0o0:Lcom/ninja/engine/r6;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo:Lcom/ninja/engine/iz$OooO0O0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lcom/ninja/engine/r6$OooO0OO;

    .line 9
    .line 10
    invoke-direct {p1}, Lcom/ninja/engine/r6$OooO0OO;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO00o;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 14
    .line 15
    new-instance p1, Landroid/os/Handler;

    .line 16
    .line 17
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO00o;->OooO0O0:Landroid/os/Handler;

    .line 25
    .line 26
    new-instance p1, Lcom/ninja/engine/r6$OooO00o$OooO00o;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lcom/ninja/engine/r6$OooO00o$OooO00o;-><init>(Lcom/ninja/engine/r6$OooO00o;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/ninja/engine/r6$OooO00o;->OooO0OO:Ljava/lang/Runnable;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public OooO00o(ILcom/ninja/engine/uz$OooO00o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/ninja/engine/uz$OooO00o<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/r6$OooO0Oo;->OooO0OO(IILjava/lang/Object;)Lcom/ninja/engine/r6$OooO0Oo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0O0(II)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o(III)Lcom/ninja/engine/r6$OooO0Oo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public OooO0OO(II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/r6$OooO0Oo;->OooO00o(III)Lcom/ninja/engine/r6$OooO0Oo;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    invoke-virtual {p0, p1}, Lcom/ninja/engine/r6$OooO00o;->OooO0Oo(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final OooO0Oo(Lcom/ninja/engine/r6$OooO0Oo;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO00o;->OooO00o:Lcom/ninja/engine/r6$OooO0OO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/r6$OooO0OO;->OooO0OO(Lcom/ninja/engine/r6$OooO0Oo;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/ninja/engine/r6$OooO00o;->OooO0O0:Landroid/os/Handler;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/ninja/engine/r6$OooO00o;->OooO0OO:Ljava/lang/Runnable;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
