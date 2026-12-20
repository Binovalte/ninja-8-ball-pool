.class public final Lcom/ninja/engine/oo0OOOO$OooO00o;
.super Lcom/ninja/engine/oo0OOOO;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ninja/engine/oo0OOOO;->OooO00o(Landroid/util/FloatProperty;)Lcom/ninja/engine/oo0OOOO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0OOOO<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic OooO0O0:Landroid/util/FloatProperty;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/util/FloatProperty;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/ninja/engine/oo0OOOO$OooO00o;->OooO0O0:Landroid/util/FloatProperty;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo0OOOO;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(Ljava/lang/Object;)F
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)F"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0OOOO$OooO00o;->OooO0O0:Landroid/util/FloatProperty;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo000OO0;->OooO00o(Landroid/util/FloatProperty;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Float;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public OooO0OO(Ljava/lang/Object;F)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;F)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0OOOO$OooO00o;->OooO0O0:Landroid/util/FloatProperty;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/ninja/engine/oo000O;->OooO00o(Landroid/util/FloatProperty;Ljava/lang/Object;F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
