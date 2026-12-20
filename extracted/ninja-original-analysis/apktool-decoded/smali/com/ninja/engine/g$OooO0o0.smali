.class public Lcom/ninja/engine/g$OooO0o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/g;->OooOo00(Landroid/content/Context;ILjava/lang/String;)Lcom/ninja/engine/D;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/ninja/engine/C<",
        "Lcom/ninja/engine/e;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Ljava/lang/ref/WeakReference;

.field public final synthetic OooO0O0:Landroid/content/Context;

.field public final synthetic OooO0OO:I

.field public final synthetic OooO0Oo:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/ref/WeakReference;Landroid/content/Context;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/g$OooO0o0;->OooO00o:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/g$OooO0o0;->OooO0O0:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Lcom/ninja/engine/g$OooO0o0;->OooO0OO:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/ninja/engine/g$OooO0o0;->OooO0Oo:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/C;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/C<",
            "Lcom/ninja/engine/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/g$OooO0o0;->OooO00o:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/Context;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/g$OooO0o0;->OooO0O0:Landroid/content/Context;

    .line 13
    .line 14
    :goto_0
    iget v1, p0, Lcom/ninja/engine/g$OooO0o0;->OooO0OO:I

    .line 15
    .line 16
    iget-object v2, p0, Lcom/ninja/engine/g$OooO0o0;->OooO0Oo:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Lcom/ninja/engine/g;->OooOo0O(Landroid/content/Context;ILjava/lang/String;)Lcom/ninja/engine/C;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/g$OooO0o0;->OooO00o()Lcom/ninja/engine/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
