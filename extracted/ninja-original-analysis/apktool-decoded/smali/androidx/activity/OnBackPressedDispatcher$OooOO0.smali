.class public final synthetic Landroidx/activity/OnBackPressedDispatcher$OooOO0;
.super Lcom/ninja/engine/oo0OOooo;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OO00o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/activity/OnBackPressedDispatcher;->OooOO0(Lcom/ninja/engine/Gb;)Lcom/ninja/engine/o0o00Ooo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oo0OOooo;",
        "Lcom/ninja/engine/oo0OO00o<",
        "Lcom/ninja/engine/hE;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 7

    const-string v5, "updateEnabledCallbacks()V"

    const/4 v6, 0x0

    const/4 v1, 0x0

    const-class v3, Landroidx/activity/OnBackPressedDispatcher;

    const-string v4, "updateEnabledCallbacks"

    move-object v0, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oo0OOooo;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic OooOO0O()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/activity/OnBackPressedDispatcher$OooOO0;->o000OOo()V

    sget-object v0, Lcom/ninja/engine/hE;->OooO00o:Lcom/ninja/engine/hE;

    return-object v0
.end method

.method public final o000OOo()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0o000O;->OooOo00:Ljava/lang/Object;

    check-cast v0, Landroidx/activity/OnBackPressedDispatcher;

    invoke-static {v0}, Landroidx/activity/OnBackPressedDispatcher;->OooO0oO(Landroidx/activity/OnBackPressedDispatcher;)V

    return-void
.end method
