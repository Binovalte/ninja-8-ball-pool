.class public Lcom/ninja/engine/o0ooO0o;
.super Lcom/ninja/engine/OoooOOo;
.source "SourceFile"


# instance fields
.field public final OooO0Oo:Lcom/ninja/engine/o0000OOO$OooO00o;


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/OoooOOo;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, v1, p1}, Lcom/ninja/engine/o0000OOO$OooO00o;-><init>(ILjava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/ninja/engine/o0ooO0o;->OooO0Oo:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/ninja/engine/OoooOOo;->OooO0oO(Landroid/view/View;Lcom/ninja/engine/o0000OOO;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/o0ooO0o;->OooO0Oo:Lcom/ninja/engine/o0000OOO$OooO00o;

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Lcom/ninja/engine/o0000OOO;->OooO0O0(Lcom/ninja/engine/o0000OOO$OooO00o;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
