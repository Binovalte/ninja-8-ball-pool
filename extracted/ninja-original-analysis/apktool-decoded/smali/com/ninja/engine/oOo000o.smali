.class public final synthetic Lcom/ninja/engine/oOo000o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic OooOOoo:Ljava/io/File;

.field public final synthetic OooOo00:Lcom/ninja/engine/encryption/EncryptorInstance$OooO00o;


# direct methods
.method public synthetic constructor <init>(Ljava/io/File;Lcom/ninja/engine/encryption/EncryptorInstance$OooO00o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/oOo000o;->OooOOoo:Ljava/io/File;

    iput-object p2, p0, Lcom/ninja/engine/oOo000o;->OooOo00:Lcom/ninja/engine/encryption/EncryptorInstance$OooO00o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOo000o;->OooOOoo:Ljava/io/File;

    iget-object v1, p0, Lcom/ninja/engine/oOo000o;->OooOo00:Lcom/ninja/engine/encryption/EncryptorInstance$OooO00o;

    invoke-static {v0, v1}, Lcom/ninja/engine/encryption/EncryptorInstance;->OooO00o(Ljava/io/File;Lcom/ninja/engine/encryption/EncryptorInstance$OooO00o;)V

    return-void
.end method
