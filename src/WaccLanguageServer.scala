import org.eclipse.lsp4j.{InitializeParams, InitializeResult}
import org.eclipse.lsp4j.services.{
  LanguageClient,
  LanguageClientAware,
  LanguageServer,
  TextDocumentService,
  WorkspaceService
}

import java.util.concurrent.CompletableFuture

object WaccLanguageServer extends LanguageServer, LanguageClientAware {
  override def initialize(
      params: InitializeParams
  ): CompletableFuture[InitializeResult] = ???

  override def shutdown(): CompletableFuture[AnyRef] = ???

  override def exit(): Unit = ???

  override def getTextDocumentService: TextDocumentService = ???

  override def getWorkspaceService: WorkspaceService = ???

  override def connect(client: LanguageClient): Unit = ???
}
