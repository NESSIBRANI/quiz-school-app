class Question {
  final int id;
  final String text;
  final List<String> options;

  Question({
    required this.id,
    required this.text,
    required this.options,
  });

  factory Question.fromJson(Map<String, dynamic> json) {
    final text = (json['questionText'] ?? '').toString();

    final a = (json['optionA'] ?? '').toString();
    final b = (json['optionB'] ?? '').toString();
    final c = (json['optionC'] ?? '').toString();
    final d = (json['optionD'] ?? '').toString();

    return Question(
      id: (json['id'] as num).toInt(),
      text: text.trim().isEmpty ? "Question sans contenu" : text,
      options: [a, b, c, d],
    );
  }
}