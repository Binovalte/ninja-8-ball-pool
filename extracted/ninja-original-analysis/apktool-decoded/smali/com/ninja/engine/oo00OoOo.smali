.class public final synthetic Lcom/ninja/engine/oo00OoOo;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static OooO00o(Landroid/content/Context;Landroid/net/Uri;)Lcom/ninja/engine/oo00Ooo0$OooO00o;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/ninja/engine/oo00Ooo0$OooO0O0;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00Ooo0$OooO0O0;-><init>(Landroid/content/Context;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance v0, Lcom/ninja/engine/oo00Ooo0$OooO0OO;

    .line 14
    .line 15
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/oo00Ooo0$OooO0OO;-><init>(Landroid/content/Context;Landroid/net/Uri;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
