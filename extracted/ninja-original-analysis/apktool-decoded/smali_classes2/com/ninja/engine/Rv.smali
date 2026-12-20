.class public final synthetic Lcom/ninja/engine/Rv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Supplier;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/bq;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/bq;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/Rv;->OooO00o:Lcom/ninja/engine/bq;

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Rv;->OooO00o:Lcom/ninja/engine/bq;

    invoke-static {v0}, Lcom/ninja/engine/Tv;->OooO00o(Lcom/ninja/engine/bq;)Ljava/util/Spliterator;

    move-result-object v0

    return-object v0
.end method
