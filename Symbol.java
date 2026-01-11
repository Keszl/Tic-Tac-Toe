package tictactoe;

public enum Symbol {
    X('X'), O('O');

    private char value;

    Symbol(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }
}
