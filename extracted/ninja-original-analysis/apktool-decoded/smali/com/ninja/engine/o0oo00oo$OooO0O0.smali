.class public Lcom/ninja/engine/o0oo00oo$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0oo00oo$OooO0o0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oo00oo;->setOnCheckedChangeListener(Lcom/ninja/engine/o0oo00oo$OooO0Oo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0oo00oo$OooO0Oo;

.field public final synthetic OooO0O0:Lcom/ninja/engine/o0oo00oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oo00oo;Lcom/ninja/engine/o0oo00oo$OooO0Oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oo00oo$OooO0O0;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/o0oo00oo$OooO0O0;->OooO00o:Lcom/ninja/engine/o0oo00oo$OooO0Oo;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o(Lcom/ninja/engine/o0oo00oo;Ljava/util/List;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/o0oo00oo;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/o0oo00oo;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/ninja/engine/o0oo00oo$OooO0O0;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/ninja/engine/o0oo00oo;->OooO0o(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oOoooO;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Lcom/ninja/engine/o0oOoooO;->OooOOO0()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object p2, p0, Lcom/ninja/engine/o0oo00oo$OooO0O0;->OooO00o:Lcom/ninja/engine/o0oo00oo$OooO0Oo;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO0O0;->OooO0O0:Lcom/ninja/engine/o0oo00oo;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/ninja/engine/o0oo00oo;->getCheckedChipId()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-interface {p2, p1, v0}, Lcom/ninja/engine/o0oo00oo$OooO0Oo;->OooO00o(Lcom/ninja/engine/o0oo00oo;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
