.class public Lcom/ninja/engine/o0oo00oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o0oOoooO$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/o0oo00oo;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0oo00oo;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0oo00oo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0oo00oo$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo00oo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/o0oo00oo$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo00oo;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/o0oo00oo;->OooO0o0(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oo00oo$OooO0o0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/ninja/engine/o0oo00oo$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo00oo;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/ninja/engine/o0oo00oo;->OooO0o0(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oo00oo$OooO0o0;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/ninja/engine/o0oo00oo$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo00oo;

    .line 16
    .line 17
    invoke-static {v0}, Lcom/ninja/engine/o0oo00oo;->OooO0o(Lcom/ninja/engine/o0oo00oo;)Lcom/ninja/engine/o0oOoooO;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Lcom/ninja/engine/o0oo00oo$OooO00o;->OooO00o:Lcom/ninja/engine/o0oo00oo;

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Lcom/ninja/engine/o0oOoooO;->OooOO0(Landroid/view/ViewGroup;)Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {p1, v0, v1}, Lcom/ninja/engine/o0oo00oo$OooO0o0;->OooO00o(Lcom/ninja/engine/o0oo00oo;Ljava/util/List;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
