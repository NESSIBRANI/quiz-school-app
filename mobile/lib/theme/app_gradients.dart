import 'package:flutter/material.dart';
import 'app_colors.dart';

class AppGradients {
  static LinearGradient primaryGradient = const LinearGradient(
    begin: Alignment.topLeft,
    end: Alignment.bottomRight,
    colors: [
      AppColors.primary,
      AppColors.accent,
    ],
  );

  static LinearGradient deepGradient = const LinearGradient(
    begin: Alignment.topLeft,
    end: Alignment.bottomRight,
    colors: [
      AppColors.secondaryDark,
      AppColors.cyan,
    ],
  );
}
