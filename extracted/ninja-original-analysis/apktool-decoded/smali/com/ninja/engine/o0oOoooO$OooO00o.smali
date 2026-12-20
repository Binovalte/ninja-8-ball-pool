.class public Lcom/ninja/engine/o0oOoooO$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/F1$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oOoooO;->OooO0o0(Lcom/ninja/engine/F1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/F1$OooO00o<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0oOoooO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oOoooO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oOoooO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oOoooO;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o(Ljava/lang/Object;Z)V
    .locals 0

    .line 1
    check-cast p1, Lcom/ninja/engine/F1;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0oOoooO$OooO00o;->OooO0O0(Lcom/ninja/engine/F1;Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public OooO0O0(Lcom/ninja/engine/F1;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/ninja/engine/o0oOoooO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oOoooO;

    .line 4
    .line 5
    invoke-static {p2, p1}, Lcom/ninja/engine/o0oOoooO;->OooO00o(Lcom/ninja/engine/o0oOoooO;Lcom/ninja/engine/F1;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/o0oOoooO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oOoooO;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/ninja/engine/o0oOoooO;->OooO0O0(Lcom/ninja/engine/o0oOoooO;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {p2, p1, v0}, Lcom/ninja/engine/o0oOoooO;->OooO0OO(Lcom/ninja/engine/o0oOoooO;Lcom/ninja/engine/F1;Z)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    :goto_0
    iget-object p1, p0, Lcom/ninja/engine/o0oOoooO$OooO00o;->OooO00o:Lcom/ninja/engine/o0oOoooO;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/ninja/engine/o0oOoooO;->OooO0Oo(Lcom/ninja/engine/o0oOoooO;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method
