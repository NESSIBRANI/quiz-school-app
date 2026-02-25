import 'package:flutter/material.dart';
import '../services/api_service.dart';
import '../models/question.dart';
import 'result_screen.dart';

class QuizScreen extends StatefulWidget {
  const QuizScreen({super.key});

  @override
  State<QuizScreen> createState() => _QuizScreenState();
}

class _QuizScreenState extends State<QuizScreen> {

  final int quizId = 1;

  List<Question> questions = [];
  int currentIndex = 0;
  int? selectedIndex;
  int? attemptId;
  bool loading = true;
  bool submitting = false;

  final Map<int, String> answers = {};

  @override
  void initState() {
    super.initState();
    startAndLoad();
  }

  /// ================= LOAD QUESTIONS =================
  Future<void> loadQuestions() async {
    try {
      final data = await ApiService.getQuestions(quizId);

      // 🔥 IMPORTANT : éviter crash si écran détruit
      if (!mounted) return;

      questions = data
          .map<Question>((q) => Question.fromJson(q))
          .toList();

      setState(() => loading = false);

    } catch (e) {

      if (!mounted) return;

      setState(() => loading = false);

      ScaffoldMessenger.of(context)
          .showSnackBar(SnackBar(content: Text("Erreur chargement: $e")));
    }
  }

  Future<void> startAndLoad() async {
  try {

    /// 1️⃣ on crée la tentative
   final startedAttempt = await ApiService.startQuiz(quizId);

if (!mounted) return;

setState(() {
  attemptId = startedAttempt;
});

    /// 2️⃣ ensuite on charge les questions
    final data = await ApiService.getQuestions(quizId);

    if(!mounted) return;

    questions = data
        .map<Question>((q) => Question.fromJson(q))
        .toList();

    setState(() => loading = false);

  } catch(e){
    if(!mounted) return;
    setState(() => loading = false);

    ScaffoldMessenger.of(context)
        .showSnackBar(SnackBar(content: Text("Erreur: $e")));
  }
}

  /// ================= SUBMIT QUIZ =================
  Future<void> submitQuiz() async {

  if (attemptId == null) {
    ScaffoldMessenger.of(context)
        .showSnackBar(const SnackBar(content: Text("Quiz non démarré")));
    return;
  }

  setState(() => submitting = true);

  try {

await ApiService.submitQuiz(attemptId!, answers);
    if (!mounted) return;

    /// ⚠️ ON UTILISE LE MEME attemptId (pas besoin du backend)
    Navigator.pushReplacement(
      context,
      MaterialPageRoute(
        builder: (_) => ResultScreen(attemptId: attemptId!),
      ),
    );

  } catch (e) {

    if (!mounted) return;

    setState(() => submitting = false);

    ScaffoldMessenger.of(context)
        .showSnackBar(SnackBar(content: Text("Erreur: $e")));
  }
}

  /// ================= PROGRESS BAR =================
double get progress =>
    questions.isEmpty ? 0 : (currentIndex + 1) / questions.length;
  @override
  Widget build(BuildContext context) {

    /// LOADING SCREEN
    if (loading) {
      return const Scaffold(
        body: Center(child: CircularProgressIndicator()),
      );
    }

    final q = questions[currentIndex];
    final bool lastQuestion = currentIndex == questions.length - 1;

    return Scaffold(
      backgroundColor: const Color(0xFF0B1E3B),

      appBar: AppBar(
        backgroundColor: Colors.transparent,
        elevation: 0,
        title: Text(
          "Question ${currentIndex + 1}/${questions.length}",
          style: const TextStyle(fontWeight: FontWeight.bold),
        ),
        centerTitle: true,
      ),

      body: Padding(
        padding: const EdgeInsets.all(20),
        child: Column(
          children: [

            /// PROGRESS BAR
            ClipRRect(
              borderRadius: BorderRadius.circular(20),
              child: LinearProgressIndicator(
                value: progress,
                minHeight: 10,
                backgroundColor: Colors.white24,
                color: const Color(0xFF5B63E6),
              ),
            ),

            const SizedBox(height: 30),

            /// QUESTION CARD
            Container(
              width: double.infinity,
              padding: const EdgeInsets.all(22),
              decoration: BoxDecoration(
                color: Colors.white,
                borderRadius: BorderRadius.circular(22),
                boxShadow: const [
                  BoxShadow(
                    blurRadius: 18,
                    offset: Offset(0,10),
                    color: Colors.black26,
                  )
                ],
              ),
              child: Text(
                q.text,
                style: const TextStyle(
                  fontSize: 22,
                  fontWeight: FontWeight.bold,
                ),
                textAlign: TextAlign.center,
              ),
            ),

            const SizedBox(height: 25),

            /// OPTIONS
            Expanded(
              child: ListView.builder(
                itemCount: q.options.length,
                itemBuilder: (context, i) {

                  final selected = selectedIndex == i;

                  return GestureDetector(
                    onTap: () {
                      setState(() => selectedIndex = i);
                      answers[q.id] = ["A","B","C","D"][i];
                    },
                    child: AnimatedContainer(
                      duration: const Duration(milliseconds: 250),
                      margin: const EdgeInsets.only(bottom: 15),
                      padding: const EdgeInsets.all(18),
                      decoration: BoxDecoration(
                        color: selected
                            ? const Color(0xFF5B63E6)
                            : Colors.white,
                        borderRadius: BorderRadius.circular(18),
                        border: Border.all(
                          color: const Color(0xFF5B63E6),
                          width: 2,
                        ),
                      ),
                      child: Text(
                        "${["A","B","C","D"][i]}) ${q.options[i]}",
                        style: TextStyle(
                          fontSize: 18,
                          color: selected
                              ? Colors.white
                              : Colors.black87,
                          fontWeight: FontWeight.w500,
                        ),
                      ),
                    ),
                  );
                },
              ),
            ),

            /// BUTTON NEXT / FINISH
            SizedBox(
              width: double.infinity,
              height: 60,
              child: ElevatedButton(
                onPressed: selectedIndex == null
                    ? null
                    : submitting
                        ? null
                        : () {

                            if (!lastQuestion) {
                              setState(() {
                                currentIndex++;
                                selectedIndex = null;
                              });
                            } else {
                              submitQuiz();
                            }
                          },
                style: ElevatedButton.styleFrom(
                  backgroundColor: const Color(0xFF5B63E6),
                  shape: RoundedRectangleBorder(
                    borderRadius: BorderRadius.circular(18),
                  ),
                ),
                child: Text(
                  submitting
                      ? "Envoi..."
                      : lastQuestion
                          ? "TERMINER LE QUIZ"
                          : "Suivant",
                  style: const TextStyle(fontSize: 18),
                ),
              ),
            )
          ],
        ),
      ),
    );
  }
}