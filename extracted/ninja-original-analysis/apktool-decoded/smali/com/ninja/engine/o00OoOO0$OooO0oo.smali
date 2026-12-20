.class public Lcom/ninja/engine/o00OoOO0$OooO0oo;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/o000O0o0$OooO0O0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o00OoOO0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0oo"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o00OoOO0;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o00OoOO0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010
        }
        names = {
            null
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o00OoOO0$OooO0oo;->OooO00o:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO00o()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooO0oo;->OooO00o:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->OooOoo()Lcom/ninja/engine/o000OO0O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/ninja/engine/o000OO0O;->OooOOOo()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    and-int/lit8 v0, v0, 0x4

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public OooO0O0()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooO0oo;->OooO00o:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->o00000O()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public OooO0OO(Landroid/graphics/drawable/Drawable;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooO0oo;->OooO00o:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->OooOoo()Lcom/ninja/engine/o000OO0O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o000OO0O;->ooOO(Landroid/graphics/drawable/Drawable;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p2}, Lcom/ninja/engine/o000OO0O;->OoooooO(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public OooO0Oo()Landroid/graphics/drawable/Drawable;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o00OoOO0$OooO0oo;->OooO0O0()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/ninja/engine/yj$OooO0O0;->o000OO00:I

    .line 6
    .line 7
    filled-new-array {v1}, [I

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {v0, v2, v1}, Lcom/ninja/engine/Sz;->Oooo000(Landroid/content/Context;Landroid/util/AttributeSet;[I)Lcom/ninja/engine/Sz;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {v0, v1}, Lcom/ninja/engine/Sz;->OooO0oo(I)Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lcom/ninja/engine/Sz;->Oooo0()V

    .line 22
    .line 23
    .line 24
    return-object v1
.end method

.method public OooO0o0(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00OoOO0$OooO0oo;->OooO00o:Lcom/ninja/engine/o00OoOO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/o00OoOO0;->OooOoo()Lcom/ninja/engine/o000OO0O;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/ninja/engine/o000OO0O;->OoooooO(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
