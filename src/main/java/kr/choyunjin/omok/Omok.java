package kr.choyunjin.omok;

import java.util.Scanner;

public class Omok {
    OmokGame game;
    Scanner scanner;
    long turns;

    public static void main(String[] args) {
        int mok = 5, tableSize = 19;

        if (args.length >= 1) {
            try {
                mok = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("invalid mok");
            }
        }

        if (args.length >= 2) {
            try {
                tableSize = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.err.println("invalid tableSize");
            }
        }

        var omok = new Omok(mok, tableSize);
        OmokResult result = null;

        System.out.print(mok);
        System.out.println(" mok");
        omok.printTableSize();
        System.out.println("usage: x y");

        while (result == null) {
            result = omok.turn();
        }

        System.out.print("WINNER: ");
        System.out.println(result.winner.displayValue());
        System.out.print("Points: ");
        int i = 0;
        for (Point pos : result.points) {
            if (i == 0) System.out.print(" ");
            System.out.print("(");
            System.out.print(pos.x() - tableSize / 2);
            System.out.print(", ");
            System.out.print(pos.y() - tableSize / 2);
            System.out.print(")");
        }
        System.out.println();
    }

    public Omok(int mok, int tableSize) {
        this.game = new OmokGame(mok, tableSize);
        this.scanner = new Scanner(System.in);
        this.turns = 0;
    }

    public void printTableSize() {
        int tableSize = this.game.tableSize();
        System.out.print("tableSize = ");
        System.out.print(tableSize);
        System.out.print(" (position range: [-");
        System.out.print(tableSize / 2);
        System.out.print(", ");
        System.out.print(tableSize % 2 == 0 ? tableSize / 2 - 1 : tableSize / 2);
        System.out.println("])");
    }

    private void printTable() {
        int tableSize = this.game.tableSize();
        for (int y = 0; y < tableSize; y++) {
            for (int x = 0; x < tableSize; x++) {
                Dol dol = this.game.getDol(x, y);
                if (dol == null) {
                    if ((x + y) % 2 == 0) {
                        System.out.print(",");
                    } else {
                        System.out.print(".");
                    }
                } else {
                    System.out.print(dol.displayValue());
                }
                System.out.print(" ");
            }
            System.out.println("");
        }
    }

    public OmokResult turn() {
        Dol dol = new Dol(this.turns % 2 == 0 ? 11 : 32);

        System.out.print("turn: ");
        System.out.print(dol.displayValue());
        System.out.print(" > ");

        String line = this.scanner.nextLine();
        if (line.equalsIgnoreCase("skip")) {
            return null;
        }

        String[] pos = line.split(" ");

        int tableSize = this.game.tableSize();
        int x = Integer.parseInt(pos[0]) + tableSize / 2;
        int y = Integer.parseInt(pos[1]) + tableSize / 2;

        if (x < 0 || y < 0 || x >= tableSize || y >= tableSize) {
            System.out.println("out of range");
            this.printTableSize();
            return null;
        }
        game.setDol(x, y, dol);
        this.printTable();

        this.turns++;

        return game.isWinner(x, y);
    }
}