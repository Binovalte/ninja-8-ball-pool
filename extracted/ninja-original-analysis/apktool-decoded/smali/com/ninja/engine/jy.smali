.class public final synthetic Lcom/ninja/engine/jy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/ly;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/ly;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/jy;->OooO00o:Lcom/ninja/engine/ly;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/jy;->OooO00o:Lcom/ninja/engine/ly;

    check-cast p1, Lcom/ninja/engine/ooO0O000;

    invoke-static {v0, p1}, Lcom/ninja/engine/ly;->OooO00o(Lcom/ninja/engine/ly;Lcom/ninja/engine/ooO0O000;)Ljava/lang/Double;

    move-result-object p1

    return-object p1
.end method
