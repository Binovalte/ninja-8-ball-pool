.class public final Lcom/ninja/engine/Tn;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Tn$OooO00o;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO00o(Landroid/database/sqlite/SQLiteCursor;Z)V
    .locals 2
    .param p0    # Landroid/database/sqlite/SQLiteCursor;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/Tn$OooO00o;->OooO00o(Landroid/database/sqlite/SQLiteCursor;Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
