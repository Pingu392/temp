package model;

public interface DataTable extends Table {
	public int capacity();

	public default boolean isFull() {
		return size() == capacity();
	}

	public default double loadFactor() {
		throw new UnsupportedOperationException("Implement API's loadFactor for Module 2");
	}
}
