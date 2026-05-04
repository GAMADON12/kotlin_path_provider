package com.example.kotlin_path_provider
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {

  // EN: configureFlutterEngine is a method that is automatically called right after the Flutter engine is created.
  //     Write the initial setup that bridges native and Dart here (channel registration, permission requests, etc.).
  //     The 'override' keyword means we are re-implementing a method already defined in the parent class (FlutterActivity).
  // JP: configureFlutterEngine は Flutter エンジンが生成された直後に自動的に呼び出されるメソッドです。
  //     ネイティブと Dart をつなぐ初期設定（チャネル登録、権限リクエストなど）をここに記述します。
  //     override キーワードは、親クラス（FlutterActivity）で既に定義されたメソッドを上書きするという意味です。
  override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
    super.configureFlutterEngine(flutterEngine)

    val messenger = flutterEngine.dartExecutor.binaryMessenger
    // EN: MethodChannel(messenger, "kotlin"):
    //       Creates a channel named "kotlin". This name MUST exactly match the string used on the Dart side
    //       in MethodChannel('kotlin').invokeMethod(...). If the strings differ, the call will never reach this side.
    //
    //     setMethodCallHandler { call, result -> ... }:
    //       Registers the handler that runs every time invokeMethod is called from Dart.
    //       - call:   the object that carries which method was called and with what arguments (call.method, call.argument)
    //       - result: the response object used to return a value (or an error) back to Dart (result.success / result.error)
    //
    //     A Kotlin lambda is written as { args -> body }. It is the same as Dart's (call, result) {}.
    //
    // JP: MethodChannel(messenger, "kotlin"):
    //       "kotlin" という名前のチャネルを作成します。この名前は Dart 側の
    //       MethodChannel('kotlin').invokeMethod(...) で使う文字列と完全に一致している必要があります。
    //       文字列が違うと、呼び出しは決してこちらに届きません。
    //
    //     setMethodCallHandler { call, result -> ... }:
    //       Dart 側で invokeMethod が呼ばれるたびに実行されるハンドラを登録します。
    //       - call:   どのメソッドをどの引数で呼んだかが入っているオブジェクト (call.method, call.argument)
    //       - result: Dart に結果（またはエラー）を返すための応答オブジェクト (result.success / result.error)
    //
    //     Kotlin のラムダ（lambda）は { 引数 -> 本体 } の形で書きます。Dart の (call, result) {} と同じです。
    MethodChannel(messenger, "kotlin").setMethodCallHandler { call, result ->

      // EN: 'when' is Kotlin's branching expression, similar to Dart's switch but more powerful.
      //     It decides which feature to run based on the call.method string.
      //     When you add more features, just append one more case inside this 'when'.
      // JP: when は Kotlin の分岐式で、Dart の switch に似ていますが、より強力です。
      //     call.method の文字列をもとに、どの機能を実行するかを決めます。
      //     機能が増えたら、この when の中に case を一行ずつ追加するだけで済みます。
      when (call.method) {

        // EN: The branch that runs when a call named "getCacheDirectory" arrives.
        //     On the Dart side, this is invoked with invokeMethod('getCacheDirectory').
        // JP: "getCacheDirectory" という名前で呼び出しが来たときに実行される分岐です。
        //     Dart 側からは invokeMethod('getCacheDirectory') で呼び出します。
        "getCacheDirectory" -> {
          // EN: cacheDir:
          //       A property provided by Android's Context class, which FlutterActivity inherits from.
          //       It returns a java.io.File object pointing to the app's private cache directory.
          //       The path typically looks like /data/user/0/<package-name>/cache. It is a temporary
          //       storage area that Android may automatically clear when the system runs low on space.
          //       The path_provider package's getTemporaryDirectory() returns the same value internally.
          //
          //     .path:
          //       Extracts the absolute path from the File object as a String.
          //
          //     result.success(...):
          //       Returns a value to the Dart Future. The value passed here arrives as the result
          //       of 'await invokeMethod(...)' on the Dart side.
          //
          // JP: cacheDir:
          //       FlutterActivity が継承する Android の Context クラスが提供するプロパティです。
          //       アプリ専用のキャッシュディレクトリを指す java.io.File オブジェクトを返します。
          //       パスは通常 /data/user/0/<パッケージ名>/cache の形式で、システムのストレージが
          //       不足したときに Android が自動的に削除しても良い一時保存領域です。
          //       path_provider パッケージの getTemporaryDirectory() も内部的に同じ値を返します。
          //
          //     .path:
          //       File オブジェクトから絶対パスを String として取り出します。
          //
          //     result.success(...):
          //       Dart の Future に値を返します。ここで渡した値が
          //       Dart 側の await invokeMethod(...) の結果として届きます。
          result.success(cacheDir.path)
        }

        // EN: Note: if a call arrives with a method name that is not registered, the handler ends without
        //     responding to 'result', which can leave the Dart side's invokeMethod waiting forever.
        //     It is usually fine for competition code, but you can add 'else -> result.notImplemented()'
        //     to explicitly notify Dart when needed.
        // JP: 補足: 登録されていないメソッド名で呼び出されると、result に応答しないまま終わるため、
        //     Dart 側の invokeMethod が永遠に待機する可能性があります。大会のコードでは通常問題になりませんが、
        //     必要であれば else -> result.notImplemented() を追加して明示的に通知することができます。
      }
    }
  }
}
