SORRY, THIS IS MY FIRST REAL REPOSITORY! TO PROPERLY READ THIS, TRY OPENING IT INSTEAD OF READING THE GIVEN GITHUB PREVIEW I THINK THAT MIGHT FIX IT!     
Add java file to existing project.

How to use:
// Refers to the KeyManipulation class.
KeyManipulation keyManipulation = new KeyManipulation();
// Presses the "a" key on keyboard. (Capitalize letter for the keyboard to simulate pressing "A" instead.)
keyManipulation.PressKey('a');

What I like to use it for:
I like using this class when I have a for loop running through a string of text and I want the keyboard to simulate pressing each key through that string

Example:
// Refers to class.
KeyManipulation keyManipulation = new KeyManipulation();

// String of text that will be typed.
String text = "Hello World!"

// Loops through each character in the selected string and presses each key.
for (int i = 0; i < text.length(); i++) {
  keyManipulation.PressKey(text.charAt(i);
}
