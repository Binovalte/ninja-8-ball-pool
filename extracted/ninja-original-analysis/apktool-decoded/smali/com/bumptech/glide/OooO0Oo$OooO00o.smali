.class public final Lcom/bumptech/glide/OooO0Oo$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/OooO0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Lcom/bumptech/glide/OooO0Oo$OooO0O0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO00o:Ljava/util/Map;

    return-void
.end method

.method public static synthetic OooO00o(Lcom/bumptech/glide/OooO0Oo$OooO00o;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO00o:Ljava/util/Map;

    return-object p0
.end method


# virtual methods
.method public OooO0O0(Lcom/bumptech/glide/OooO0Oo$OooO0O0;)Lcom/bumptech/glide/OooO0Oo$OooO00o;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO00o:Ljava/util/Map;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p0
.end method

.method public OooO0OO()Lcom/bumptech/glide/OooO0Oo;
    .locals 1

    .line 1
    new-instance v0, Lcom/bumptech/glide/OooO0Oo;

    invoke-direct {v0, p0}, Lcom/bumptech/glide/OooO0Oo;-><init>(Lcom/bumptech/glide/OooO0Oo$OooO00o;)V

    return-object v0
.end method

.method public OooO0Oo(Lcom/bumptech/glide/OooO0Oo$OooO0O0;Z)Lcom/bumptech/glide/OooO0Oo$OooO00o;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    invoke-virtual {p0, p1}, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO0O0(Lcom/bumptech/glide/OooO0Oo$OooO0O0;)Lcom/bumptech/glide/OooO0Oo$OooO00o;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lcom/bumptech/glide/OooO0Oo$OooO00o;->OooO00o:Ljava/util/Map;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-object p0
.end method
