import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:path_provider/path_provider.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          spacing: 24,
          children: [
            TextButton(
              onPressed: () async {
                // EN: Call via the path_provider package
                // JP: path_provider パッケージを使って呼び出す
                final directory = await getTemporaryDirectory();
                final path = directory.path;
                print('getTemporaryDirectory: $path');
                message(path);
              },
              child: Text('getTemporaryDirectory'),
            ),
            TextButton(
              onPressed: () async {
                // EN: Call directly via Kotlin native
                // JP: Kotlin ネイティブで直接呼び出す
                final path = await MethodChannel('kotlin').invokeMethod('getCacheDirectory');
                print('getCacheDirectory: $path');
                message(path);
              },
              child: Text('getCacheDirectory'),
            ),
          ],
        ),
      ),
    );
  }

  void message(message) => ScaffoldMessenger.of(context).showSnackBar(
    SnackBar(content: Text(message), duration: Duration(milliseconds: 500)),
  );
}
