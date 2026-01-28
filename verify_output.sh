#!/bin/bash

EXPECTED_OUTPUT="Book \"Gatsby\" by Fitzgerald added with book ID 1 (2 copies)
Book \"1984\" by Orwell added with book ID 2 (1 copy)
Member registered with member ID 1: Alice
Member registered with member ID 2: Bob
Book \"Gatsby\" borrowed by member 1
Book \"Gatsby\" borrowed by member 2
Book \"1984\" borrowed by member 1
Book ID 1 availability: 0 copies available
Cannot borrow book: No copies available
Member 1 books: \"Gatsby\" (ID: 1), \"1984\" (ID: 2)
Book \"Gatsby\" returned by member 1
Book ID 1 availability: 1 copy available
Member ID 3 not found
Library Status - Total books: 3, Borrowed: 2, Available: 1"

ACTUAL_OUTPUT=$(mvn -q spring-boot:run -Dspring-boot.run.arguments="sample_input.txt" -Dspring.main.banner-mode=off 2>&1 | \
  grep -E "service\.LibraryService.* : " | \
  sed 's/.* : //')

# Trim whitespace
ACTUAL_TRIMMED=$(echo "$ACTUAL_OUTPUT" | sed 's/^[ \t]*//;s/[ \t]*$//')

# Compare
if [ "$ACTUAL_TRIMMED" = "$EXPECTED_OUTPUT" ]; then
  echo "SUCCESS: Output matches requirements exactly."
else
  echo "FAILURE: Output does not match requirements."
  echo "--------------------------------------------------"
  echo "Diff (Left: Expected, Right: Actual):"
  diff -y <(echo "$EXPECTED_OUTPUT") <(echo "$ACTUAL_TRIMMED")
  echo "--------------------------------------------------"
fi
