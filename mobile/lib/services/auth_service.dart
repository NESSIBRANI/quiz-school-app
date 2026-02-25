import 'dart:convert';
import 'package:http/http.dart' as http;
import 'package:shared_preferences/shared_preferences.dart';
import 'package:flutter/foundation.dart';

class AuthService {
  /// ⚠️ IP DE TON PC (backend)
  static const String baseUrl = "http://172.20.10.5:8082/api/auth";

  // ================= LOGIN =================
  static Future<bool> login(String email, String password) async {
    try {
      final response = await http.post(
        Uri.parse("$baseUrl/login"),
        headers: {"Content-Type": "application/json"},
        body: jsonEncode({
          "email": email,
          "password": password,
        }),
      );

      if (response.statusCode == 200) {
        final data = jsonDecode(response.body);

        String token = data["token"];

        final prefs = await SharedPreferences.getInstance();
        await prefs.setString("jwt_token", token);

        return true;
      }

      return false;
    } catch (e) {
      if (kDebugMode) {
        debugPrint("LOGIN ERROR: $e");
      }
      return false;
    }
  }

  // ================= REGISTER =================
  static Future<bool> register(
      String name, String email, String password) async {
    try {
      final response = await http.post(
        Uri.parse("$baseUrl/register"), // ⭐ CORRECTION ICI
        headers: {"Content-Type": "application/json"},
        body: jsonEncode({
          "name": name,
          "email": email,
          "password": password,
        }),
      );

      if (kDebugMode) {
        debugPrint("REGISTER STATUS: ${response.statusCode}");
        debugPrint("REGISTER BODY: ${response.body}");
      }

      if (response.statusCode == 200 || response.statusCode == 201) {
        final data = jsonDecode(response.body);

        // backend renvoie un token -> on le sauvegarde
        if (data["token"] != null) {
          final prefs = await SharedPreferences.getInstance();
          await prefs.setString("jwt_token", data["token"]);
        }

        return true;
      }

      return false;
    } catch (e) {
      if (kDebugMode) {
        debugPrint("REGISTER ERROR: $e");
      }
      return false;
    }
  }

  // ================= TOKEN =================
  static Future<String?> getToken() async {
    final prefs = await SharedPreferences.getInstance();
    return prefs.getString("jwt_token");
  }

  static Future<void> logout() async {
    final prefs = await SharedPreferences.getInstance();
    await prefs.remove("jwt_token");
  }
}
