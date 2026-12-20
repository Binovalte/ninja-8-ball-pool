.class public Landroidx/emoji2/text/OooO0Oo$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/emoji2/text/OooO0Oo$OooO0OO;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/emoji2/text/OooO0Oo$OooO0OO<",
        "Lcom/ninja/engine/rE;",
        ">;"
    }
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/rE;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0O0:Landroidx/emoji2/text/OooO0OO$OooOOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/rE;Landroidx/emoji2/text/OooO0OO$OooOOO0;)V
    .locals 0
    .param p1    # Lcom/ninja/engine/rE;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO00o:Lcom/ninja/engine/rE;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO0OO()Lcom/ninja/engine/rE;

    move-result-object v0

    return-object v0
.end method

.method public OooO0O0(Ljava/lang/CharSequence;IILcom/ninja/engine/DC;)Z
    .locals 3
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p4}, Lcom/ninja/engine/DC;->OooOOO0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO00o:Lcom/ninja/engine/rE;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    new-instance v0, Lcom/ninja/engine/rE;

    .line 14
    .line 15
    instance-of v2, p1, Landroid/text/Spannable;

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    check-cast p1, Landroid/text/Spannable;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    new-instance v2, Landroid/text/SpannableString;

    .line 23
    .line 24
    invoke-direct {v2, p1}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 25
    .line 26
    .line 27
    move-object p1, v2

    .line 28
    :goto_0
    invoke-direct {v0, p1}, Lcom/ninja/engine/rE;-><init>(Landroid/text/Spannable;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO00o:Lcom/ninja/engine/rE;

    .line 32
    .line 33
    :cond_2
    iget-object p1, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO0O0:Landroidx/emoji2/text/OooO0OO$OooOOO0;

    .line 34
    .line 35
    invoke-interface {p1, p4}, Landroidx/emoji2/text/OooO0OO$OooOOO0;->OooO00o(Lcom/ninja/engine/DC;)Lcom/ninja/engine/oOOooO0O;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object p4, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO00o:Lcom/ninja/engine/rE;

    .line 40
    .line 41
    const/16 v0, 0x21

    .line 42
    .line 43
    invoke-virtual {p4, p1, p2, p3, v0}, Lcom/ninja/engine/rE;->setSpan(Ljava/lang/Object;III)V

    .line 44
    .line 45
    .line 46
    return v1
.end method

.method public OooO0OO()Lcom/ninja/engine/rE;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/OooO0Oo$OooO0O0;->OooO00o:Lcom/ninja/engine/rE;

    .line 2
    .line 3
    return-object v0
.end method
