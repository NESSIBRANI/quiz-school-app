import 'dart:convert';
import 'package:http/http.dart' as http;
import 'auth_service.dart';

class ApiService {

  /// ⚠️ IP DU PC (Spring Boot)
  static const String baseUrl = "http://172.20.10.5:8082/api";

  /// =========================
  /// HEADERS AUTH
  /// =========================
  static Future<Map<String,String>> _headers() async {

    String? token = await AuthService.getToken();

    if(token == null){
      throw Exception("Utilisateur non connecté. Token absent.");
    }

    return {
      "Content-Type": "application/json",
      "Authorization": "Bearer $token",
    };
  }

  /// =========================
  /// GET QUESTIONS
  /// =========================
  static Future<List<dynamic>> getQuestions(int quizId) async {

    final response = await http.get(
      Uri.parse("$baseUrl/questions/quiz/$quizId"),
      headers: await _headers(),
    );

    if(response.statusCode == 200){
      return jsonDecode(response.body);
    }
    else{
      throw Exception(
        "Erreur chargement questions (${response.statusCode})\n${response.body}"
      );
    }
  }

  /// =========================
  /// SUBMIT QUIZ
  /// =========================
  static Future<Map<String, dynamic>> submitQuiz(
      int attemptId,
      Map<int,String> answers
  ) async {

    /// 🔥 conversion Map<int,String> -> Map<String,String>
    final Map<String,String> formattedAnswers =
        answers.map((k,v) => MapEntry(k.toString(), v));

    final response = await http.post(
      Uri.parse("$baseUrl/quizzes/submit"),
      headers: await _headers(),
      body: jsonEncode({
  "attemptId": attemptId,
  "answers": formattedAnswers,
}),
    );

    if(response.statusCode == 200){
      return jsonDecode(response.body);
    }
    else{
      throw Exception(
        "Erreur soumission quiz (${response.statusCode})\n${response.body}"
      );
    }
  }

  /// =========================
  /// GET RESULT
  /// =========================
  static Future<Map<String,dynamic>> getResult(int attemptId) async {

    final response = await http.get(
      Uri.parse("$baseUrl/quizzes/result/$attemptId"),
      headers: await _headers(),
    );

    if(response.statusCode == 200){
      return jsonDecode(response.body);
    }
    else{
      throw Exception(
        "Erreur récupération résultat (${response.statusCode})\n${response.body}"
      );
    }
  }

/// START QUIZ (crée tentative)
static Future<int> startQuiz(int quizId) async {

  final response = await http.post(
    Uri.parse("$baseUrl/quizzes/$quizId/start"),
    headers: await _headers(),
  );

  if(response.statusCode == 200){
    final data = jsonDecode(response.body);
    return data["attemptId"];
  } else {
    throw Exception("Impossible de démarrer le quiz");
  }
}

}