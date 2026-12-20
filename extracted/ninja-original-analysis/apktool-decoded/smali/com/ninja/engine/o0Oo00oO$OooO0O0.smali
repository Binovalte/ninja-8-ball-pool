.class public Lcom/ninja/engine/o0Oo00oO$OooO0O0;
.super Landroid/graphics/drawable/Drawable$ConstantState;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0Oo00oO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0O0"
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/o0Oo00oO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/o0Oo00oO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/o0Oo00oO$OooO0O0;->OooO00o:Lcom/ninja/engine/o0Oo00oO;

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable$ConstantState;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/o0Oo00oO;Lcom/ninja/engine/o0Oo00oO$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/o0Oo00oO$OooO0O0;-><init>(Lcom/ninja/engine/o0Oo00oO;)V

    return-void
.end method


# virtual methods
.method public getChangingConfigurations()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public newDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0Oo00oO$OooO0O0;->OooO00o:Lcom/ninja/engine/o0Oo00oO;

    .line 2
    .line 3
    return-object v0
.end method
