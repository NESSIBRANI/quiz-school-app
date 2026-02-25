import 'package:flutter/material.dart';
import 'screens/login_screen.dart';
import 'screens/quiz_screen.dart';
import 'screens/splash_screen.dart';

void main() {
  runApp(const QuizApp());
}

class QuizApp extends StatelessWidget {
  const QuizApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: "Quiz School",
      home: const SplashScreen(), // 👈 IMPORTANT
      routes: {
        "/login": (context) => const LoginScreen(),
        "/quiz": (context) => const QuizScreen(),
      },
    );
  }
}
