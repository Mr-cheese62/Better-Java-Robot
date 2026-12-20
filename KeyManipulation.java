package com.example;

import java.awt.Robot;
import java.awt.event.KeyEvent;

public class KeyManipulation {
    static Robot robot;

    public KeyManipulation() throws Exception {
        robot = new Robot();
    }
    
    private void func(char chr) {
        robot.keyPress(KeyEvent.VK_SHIFT);
        
        char key;

        if (chr == '~') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('`'));
            key = '`';
        } else if (chr == '!') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('1'));
            key = '1';
        } else if (chr == '@') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('2'));
            key = '2';
        } else if (chr == '#') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('3'));
            key = '3';
        } else if (chr == '$') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('4'));
            key = '4';
        } else if (chr == '%') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('5'));
            key = '5';
        } else if (chr == '^') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('6'));
            key = '6';
        } else if (chr == '&') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('7'));
            key = '7';
        } else if (chr == '*') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('8'));
            key = '8';
        } else if (chr == '(') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('9'));
            key = '9';
        } else if (chr == ')') { 
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('0'));
            key = '0';
        } else if (chr == '_') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('-'));
            key = '-';
        } else if (chr == '+') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('='));
            key = '=';
        } else if (chr == '{') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('['));
            key = '[';
        } else if (chr == '}') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(']'));
            key = ']';
        } else if (chr == '|') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('\\'));
            key = '\\';
        } else if (chr == ':') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(';'));
            key = ';';
        } else if (chr == '\"') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('\''));
            key = '\'';
        } else if (chr == '<') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(','));
            key = ',';
        } else if (chr == '>') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('.'));
            key = '.';
        } else if (chr == '?') {
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar('/'));
            key = '/';
        } else {
            if (!Character.isUpperCase(chr)) {robot.keyRelease(KeyEvent.VK_SHIFT);}
            robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(chr));
            key = chr;
        }

        robot.keyRelease(KeyEvent.getExtendedKeyCodeForChar(key));

    }

    public void PressKey(char chr) {
        func(chr);
    }

    public void PressKey(String str) {
        func(str.charAt(0));
    }

}
