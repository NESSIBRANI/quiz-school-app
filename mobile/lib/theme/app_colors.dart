import 'package:flutter/material.dart';

class AppColors {
  // PRIMARY
  static const primary = Color(0xFF6A35F0);
  static const accent = Color(0xFF00E0D3);

  // SECONDARY
  static const secondaryDark = Color(0xFF3B1FA8);
  static const cyan = Color(0xFF00B3FF);

  // BACKGROUNDS
  static const dark = Color(0xFF0F1B3D);
  static const light = Color(0xFFF4F6FA);

  // GRADIENTS
  static const gradient = LinearGradient(
    colors: [primary, accent],
    begin: Alignment.topLeft,
    end: Alignment.bottomRight,
  );

  static const deepGradient = LinearGradient(
    colors: [secondaryDark, cyan],
    begin: Alignment.topLeft,
    end: Alignment.bottomRight,
  );
}