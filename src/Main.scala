import org.eclipse.lsp4j.launch.LSPLauncher

@main def main(): Unit = {
  val server = WaccLanguageServer
  val launcher = LSPLauncher.createServerLauncher(server, System.in, System.out)
  server.connect(launcher.getRemoteProxy)
  launcher.startListening()
}
