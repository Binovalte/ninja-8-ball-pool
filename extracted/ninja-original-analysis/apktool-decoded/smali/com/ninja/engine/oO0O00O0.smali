.class public final synthetic Lcom/ninja/engine/oO0O00O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic OooOOoo:Lcom/ninja/engine/oOo00oO0;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/oOo00oO0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oO0O00O0;->OooOOoo:Lcom/ninja/engine/oOo00oO0;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0O00O0;->OooOOoo:Lcom/ninja/engine/oOo00oO0;

    check-cast p1, Landroid/location/Location;

    invoke-interface {v0, p1}, Lcom/ninja/engine/oOo00oO0;->accept(Ljava/lang/Object;)V

    return-void
.end method
