.class public Lcom/ninja/engine/rB$OooO00o$OooO00o;
.super Lcom/ninja/engine/qB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/rB$OooO00o;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o00ooo0o;

.field public final synthetic OooO0O0:Lcom/ninja/engine/rB$OooO00o;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/rB$OooO00o;Lcom/ninja/engine/o00ooo0o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/rB$OooO00o$OooO00o;->OooO0O0:Lcom/ninja/engine/rB$OooO00o;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/ninja/engine/rB$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/o00ooo0o;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/ninja/engine/qB;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/rB$OooO00o$OooO00o;->OooO00o:Lcom/ninja/engine/o00ooo0o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/rB$OooO00o$OooO00o;->OooO0O0:Lcom/ninja/engine/rB$OooO00o;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/ninja/engine/rB$OooO00o;->OooOo00:Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/ninja/engine/o00ooo0o;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Lcom/ninja/engine/VA;->oo0o0Oo(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 17
    .line 18
    .line 19
    return-void
.end method
