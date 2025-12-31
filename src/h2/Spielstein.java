package h2;

public class Spielstein {
	private int currentRow;
	private int currentCol;
	private Spielbrett brett;

	public Spielstein(Spielbrett brett, int indexRow, int indexCol) {
		this.brett = brett;
		this.currentRow = indexRow;
		this.currentCol = indexCol;
	}

	public int getCurrentRow() {
		return currentRow;
	}

	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}

	public int getCurrentCol() {
		return currentCol;
	}

	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	public Spielbrett getBrett() {
		return brett;
	}

	public void setBrett(Spielbrett brett) {
		this.brett = brett;
	}

	private boolean movesOut() {
		Feld currentField = brett.getBrett()[currentRow][currentCol];
		char direction = currentField.getDirection();

		switch(direction) {
		case 'U':
			return currentRow - 1 < 0;
		case 'D':
			return currentRow + 1 >= brett.getDim();
		case 'L':
			return currentCol - 1 < 0;
		case 'R':
			return currentCol + 1 >= brett.getDim();
		default:
			return false;
		}
	}

	public void go(int n) {
		while (n > 0) {
			Feld currentField = brett.getBrett()[currentRow][currentCol];

			if (currentField.isBoese()) {
				break; // Bleibt stehen, wenn das Feld boese ist
			}

			if (movesOut()) {
				break; // Beendet die Bewegung, wenn das Brett verlassen wird
			}

			char direction = currentField.getDirection();
			switch (direction) {
			case 'U':
				currentRow--;
				break;
			case 'D':
				currentRow++;
				break;
			case 'L':
				currentCol--;
				break;
			case 'R':
				currentCol++;
				break;
			}

			n--;
		}
	}
}
