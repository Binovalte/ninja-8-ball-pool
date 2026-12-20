.class public final synthetic Lcom/ninja/engine/o00oOoO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Lcom/app/framework/entity/ServiceRecord;


# direct methods
.method public synthetic constructor <init>(Lcom/app/framework/entity/ServiceRecord;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/o00oOoO;->OooOOoo:Lcom/app/framework/entity/ServiceRecord;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o00oOoO;->OooOOoo:Lcom/app/framework/entity/ServiceRecord;

    invoke-static {v0}, Lcom/app/framework/app/dispatcher/AppServiceDispatcher;->OooO00o(Lcom/app/framework/entity/ServiceRecord;)V

    return-void
.end method
