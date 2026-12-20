.class public final Lcom/ninja/engine/L$OooO0Oo;
.super Landroid/util/LruCache;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/L;->OooO00o(ILcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;)Landroid/util/LruCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/util/LruCache<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oo0OO0oo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO0oo<",
            "TK;TV;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic OooO0O0:Lcom/ninja/engine/oo0OO00;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OO00<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field public final synthetic OooO0OO:Lcom/ninja/engine/oo0OOOo;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ninja/engine/oo0OOOo<",
            "Ljava/lang/Boolean;",
            "TK;TV;TV;",
            "Lcom/ninja/engine/hE;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILcom/ninja/engine/oo0OO0oo;Lcom/ninja/engine/oo0OO00;Lcom/ninja/engine/oo0OOOo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/ninja/engine/oo0OO0oo<",
            "-TK;-TV;",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/ninja/engine/oo0OO00<",
            "-TK;+TV;>;",
            "Lcom/ninja/engine/oo0OOOo<",
            "-",
            "Ljava/lang/Boolean;",
            "-TK;-TV;-TV;",
            "Lcom/ninja/engine/hE;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/L$OooO0Oo;->OooO00o:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/ninja/engine/L$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/ninja/engine/L$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oo0OOOo;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Landroid/util/LruCache;-><init>(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public create(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L$OooO0Oo;->OooO0O0:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZTK;TV;TV;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L$OooO0Oo;->OooO0OO:Lcom/ninja/engine/oo0OOOo;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oo0OOOo;->Oooo0o0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public sizeOf(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/L$OooO0Oo;->OooO00o:Lcom/ninja/engine/oo0OO0oo;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lcom/ninja/engine/oo0OO0oo;->Ooooo00(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method
