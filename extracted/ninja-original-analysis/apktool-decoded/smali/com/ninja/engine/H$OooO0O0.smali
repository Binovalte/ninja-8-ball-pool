.class public final Lcom/ninja/engine/H$OooO0O0;
.super Lcom/ninja/engine/oo0ooO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0O0"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0ooO<",
        "Lcom/ninja/engine/H$OooO00o;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oo0ooO;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic OooO00o()Lcom/ninja/engine/vg;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/H$OooO0O0;->OooO0Oo()Lcom/ninja/engine/H$OooO00o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public OooO0Oo()Lcom/ninja/engine/H$OooO00o;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/H$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/H$OooO00o;-><init>(Lcom/ninja/engine/H$OooO0O0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public OooO0o0(ILjava/lang/Class;)Lcom/ninja/engine/H$OooO00o;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/ninja/engine/H$OooO00o;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oo0ooO;->OooO0O0()Lcom/ninja/engine/vg;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/ninja/engine/H$OooO00o;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/ninja/engine/H$OooO00o;->OooO0O0(ILjava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
