import 'package:flutter/material.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:smart_budget/main.dart';

void main() {
  testWidgets('SmartBudget LoginScreen smoke test',
      (WidgetTester tester) async {
    // Build the app
    await tester.pumpWidget(const SmartBudgetApp());

    // Wait for widgets to build
    await tester.pumpAndSettle();

    // Verify that "SmartBudget" title is shown
    expect(find.text('SmartBudget'), findsOneWidget);

    // Verify that Email and Password fields exist
    expect(find.byType(TextFormField), findsNWidgets(2));

    // Verify that Login button exists
    expect(find.text('Login'), findsOneWidget);
  });
}
