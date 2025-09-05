package edu.uoc.trip.model.levels;

import edu.uoc.trip.model.cells.*;
import edu.uoc.trip.model.utils.Coordinate;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * Class that represents each level of the game.
 *
 * @author David García-Solórzano
 * @version 1.0
 */
public class Level {

    /**
     * Size of the board, i.e. size x size.
     */
    private int size;

    /**
     * Difficulty of the level
     */
    private LevelDifficulty difficulty;

    /**
     * Representation of the board.
     */
    private Cell[][] board;

    /**
     * Number of moves that the player has made so far.
     */
    private int numMoves = 0;

    /**
     * Minimum value that must be assigned to the attribute "size".
     */
    private static final int MINIMUM_BOARD_SIZE = 3;

    /**
     * Constructor
     *
     * @param fileName Name of the file that contains level's data.
     * @throws LevelException When there is any error while parsing the file.
     */
    public Level(String fileName) throws LevelException {
        setNumMoves(0);
        parse(fileName);
    }

    /**
     * Parses/Reads level's data from the given file.<br/>
     * It also checks which the board's requirements are met.
     *
     * @param fileName Name of the file that contains level's data.
     * @throws LevelException When there is any error while parsing the file
     *                        or some board's requirement is not satisfied.
     */
    private void parse(String fileName) throws LevelException {
        boolean isStarting = false;
        boolean isFinish = false;
        String line;

        ClassLoader classLoader = getClass().getClassLoader();
        InputStream inputStream = Objects.requireNonNull(classLoader.getResourceAsStream(fileName));

        try (InputStreamReader streamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(streamReader)) {

            line = getFirstNonEmptyLine(reader);

            if (line != null) {
                setSize(Integer.parseInt(line));
            }

            line = getFirstNonEmptyLine(reader);

            if (line != null) {
                setDifficulty(LevelDifficulty.valueOf(line));
            }

            board = new Cell[getSize()][getSize()];

            for (int row = 0; row < getSize(); row++) {
                char[] rowChar = Objects.requireNonNull(getFirstNonEmptyLine(reader)).toCharArray();
                for (int column = 0; column < getSize(); column++) {
                    board[row][column] = CellFactory.getCellInstance(row, column,
                            Objects.requireNonNull(CellType.map2CellType(rowChar[column])));
                }
            }

        } catch (IllegalArgumentException | IOException e) {
            throw new LevelException(LevelException.ERROR_PARSING_LEVEL_FILE);
        }

        //Check if there is one starting cell, one finish cell and, at least, any other type of cell.
        for (var j = 0; j < getSize(); j++) {

            if (getCell(new Coordinate(getSize() - 1, j)).getType() == CellType.START) {
                isStarting = true;
            }

            if (getCell(new Coordinate(0, j)).getType() == CellType.FINISH) {
                isFinish = true;
            }
        }

        //Checks if there are more than one starting cell
        if (Stream.of(board).flatMap(Arrays::stream).filter(x -> x.getType() == CellType.START).count() > 1) {
            throw new LevelException(LevelException.ERROR_PARSING_LEVEL_FILE);
        }

        //Checks if there are more than one finish cell
        if (Stream.of(board).flatMap(Arrays::stream).filter(x -> x.getType() == CellType.FINISH).count() > 1) {
            throw new LevelException(LevelException.ERROR_PARSING_LEVEL_FILE);
        }

        if (!isStarting) {
            throw new LevelException(LevelException.ERROR_NO_STARTING);
        }

        if (!isFinish) {
            throw new LevelException(LevelException.ERROR_NO_FINISH);
        }

        //Checks if there is one road (i.e. movable or rotatable cell) at least.
        if (Stream.of(board).flatMap(Arrays::stream).noneMatch(x -> x.isMovable() || x.isRotatable())) {
            throw new LevelException(LevelException.ERROR_NO_ROAD);
        }

    }

    /**
     * This a helper method for {@link #parse(String fileName)} which returns
     * the first non-empty and non-comment line from the reader.
     *
     * @param br BufferedReader object to read from.
     * @return First line that is a parsable line, or {@code null} there are no lines to read.
     * @throws IOException if the reader fails to read a line.
     */
    private String getFirstNonEmptyLine(final BufferedReader br) throws IOException {
        do {

            String s = br.readLine();

            if (s == null) {
                return null;
            }
            if (s.isBlank() || s.startsWith("#")) {
                continue;
            }

            return s;
        } while (true);
    }

    public int getSize() {
        return this.size;
    }

    private void setSize(int size) throws LevelException {

        if (size < 3) {
            throw new LevelException(LevelException.ERROR_BOARD_SIZE);
        } else {
            this.size = size;
        }
    }

    public LevelDifficulty getDifficulty() {
        return this.difficulty;
    }

    private void setDifficulty(LevelDifficulty difficulty) {
        this.difficulty = difficulty;
    }

    public int getNumMoves() {
        return this.numMoves;
    }

    private void setNumMoves(int numMoves) {
        this.numMoves = numMoves;
    }

    private boolean validatePosition(Coordinate coord) {

        if (coord == null) {
            return false;
        }

        return coord.getColumn() >= 0 && coord.getColumn() < getSize() && coord.getRow() >= 0 && coord.getRow() < getSize();
    }

    public Cell getCell(Coordinate coord) throws LevelException {

        if (!validatePosition(coord)) {
            throw new LevelException(LevelException.ERROR_COORDINATE);
        } else {
            return this.board[coord.getRow()][coord.getColumn()];
        }
    }

    private void setCell(Coordinate coord, Cell cell) throws LevelException {

        if (!validatePosition(coord) || cell == null) {
            throw new LevelException(LevelException.ERROR_COORDINATE);
        } else {
            board[coord.getRow()][coord.getColumn()] = cell;
        }
    }

    public void swapCells(Coordinate firstCoord, Coordinate secondCoord) throws LevelException {

        if (!getCell(firstCoord).isMovable() || !getCell(secondCoord).isMovable()) {
            throw new LevelException(LevelException.ERROR_NO_MOVABLE_CELL);
        } else {
            MovableCell cell = (MovableCell) getCell(firstCoord);
            MovableCell cell2 = (MovableCell) getCell(secondCoord);
            cell.move(secondCoord);
            setCell(secondCoord, cell);
            cell2.move(firstCoord);
            setCell(firstCoord, cell2);
            ++this.numMoves;
        }
    }

    public void rotateCell(Coordinate coord) throws LevelException {

        if (!getCell(coord).isRotatable()) {
            throw new LevelException(LevelException.ERROR_NO_ROTATABLE_CELL);
        } else {
            RotatableCell cell = (RotatableCell) getCell(coord);
            cell.rotate();
            ++this.numMoves;
        }
    }

    public boolean isSolved() {

        int columnFinish = 0;
        int columnStart = 0;

        for (int i = 0; i < board.length; i++) {
            if (board[0][i].getType().equals(CellType.FINISH)) {
                columnFinish = i;
            }
        }

        for (int i = 0; i < board.length; i++) {
            if (board[board.length - 1][i].getType().equals(CellType.START)) {
                columnStart = i;
            }
        }

        int i = 1;
        Coordinate coord = board[0][columnFinish].getCoordinate();

        while (i < board.length && i >= 0 && columnFinish < board.length && columnFinish >= 0) {
            if (i == board.length - 2 && columnFinish == columnStart &&
                    board[i][columnFinish].getType().getAvailableConnections().contains(Direction.DOWN)) {
                return true;
            } else if (board[i][columnFinish].getType().getAvailableConnections().contains(Direction.DOWN) &&
                    board[i + 1][columnFinish].getType().getAvailableConnections().contains(Direction.UP) &&
                    !board[i + 1][columnFinish].getCoordinate().equals(coord)) {
                coord = board[i][columnFinish].getCoordinate();
                i++;
            } else if (board[i][columnFinish].getType().getAvailableConnections().contains(Direction.RIGHT) &&
                    board[i][columnFinish + 1].getType().getAvailableConnections().contains(Direction.LEFT) &&
                    !board[i][columnFinish + 1].getCoordinate().equals(coord)) {
                coord = board[i][columnFinish].getCoordinate();
                columnFinish++;
            } else if (board[i][columnFinish].getType().getAvailableConnections().contains(Direction.LEFT) &&
                    board[i][columnFinish - 1].getType().getAvailableConnections().contains(Direction.RIGHT) &&
                    !board[i][columnFinish - 1].getCoordinate().equals(coord)) {
                coord = board[i][columnFinish].getCoordinate();
                columnFinish--;
            } else if (board[i][columnFinish].getType().getAvailableConnections().contains(Direction.UP) &&
                    board[i - 1][columnFinish].getType().getAvailableConnections().contains(Direction.DOWN) &&
                    !board[i - 1][columnFinish].getCoordinate().equals(coord)) {
                coord = board[i][columnFinish].getCoordinate();
                i--;
            } else {
                return false;
            }
        }
        return false;
    }

    @Override
    public String toString() {

        StringBuilder table = new StringBuilder();
        char[] alphabet = "abcdefghijklmnopqrstuvwxyz".toCharArray();

        for (int i = 0; i < board.length; i++) {
            table.append(i + 1);
        }

        for (int i = 0; i < board.length; i++) {
            table.append("\n").append(alphabet[i]).append("|");
            for (int j = 0; j < board.length; j++) {
                table.append(board[i][j].getType().getUnicodeRepresentation());
            }
        }
        return table.toString();
    }
}
