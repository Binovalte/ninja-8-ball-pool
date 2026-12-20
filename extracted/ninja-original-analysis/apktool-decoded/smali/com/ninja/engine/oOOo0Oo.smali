.class public final synthetic Lcom/ninja/engine/oOOo0Oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/ooO0O000;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/ooO0O000;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOOo0Oo;->OooO00o:Lcom/ninja/engine/ooO0O000;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOOo0Oo;->OooO00o:Lcom/ninja/engine/ooO0O000;

    check-cast p1, Lcom/ninja/engine/oOOo0o0o;

    invoke-static {v0, p1}, Lcom/ninja/engine/oOOo0OoO;->OooO00o(Lcom/ninja/engine/ooO0O000;Lcom/ninja/engine/oOOo0o0o;)Ljava/lang/Double;

    move-result-object p1

    return-object p1
.end method
