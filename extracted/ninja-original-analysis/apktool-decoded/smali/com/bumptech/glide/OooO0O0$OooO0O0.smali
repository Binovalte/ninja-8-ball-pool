.class public Lcom/bumptech/glide/OooO0O0$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/bumptech/glide/OooO00o$OooO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/bumptech/glide/OooO0O0;->OooO0oo(Lcom/ninja/engine/Vl;)Lcom/bumptech/glide/OooO0O0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/Vl;

.field public final synthetic OooO0O0:Lcom/bumptech/glide/OooO0O0;


# direct methods
.method public constructor <init>(Lcom/bumptech/glide/OooO0O0;Lcom/ninja/engine/Vl;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/OooO0O0$OooO0O0;->OooO0O0:Lcom/bumptech/glide/OooO0O0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/bumptech/glide/OooO0O0$OooO0O0;->OooO00o:Lcom/ninja/engine/Vl;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/Vl;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0O0$OooO0O0;->OooO00o:Lcom/ninja/engine/Vl;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lcom/ninja/engine/Vl;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/ninja/engine/Vl;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    return-object v0
.end method
