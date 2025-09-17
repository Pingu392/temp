package tables;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import model.DataTable;
import model.Row;
import model.Table;

public class SymbolTable implements DataTable {
	private final String name;
	private final List<String> columns;
	private final int degree; //optional

	private int size;
	private final int capacity = 52; //optional
	private int fingerprint;

	private Row[] rows;

	/**
	 * Initiates all the field variables to their appropriate value
	 *
	 * @param name the name of the table
	 * @param columns contains categories for the table
	 */
	public SymbolTable(String name, List<String> columns) {
		this.name = name;
		this.columns = columns;
		this.degree = columns.size();
		rows = new Row[capacity];
		size = 0;
		fingerprint = 0;
	} //end constructor

	/**
	 * Clears the table of values and sets size and fingerprint to 0
	 */
	@Override
	public void clear() {
		rows = new Row[capacity];
		size = 0;
		fingerprint = 0;

	} //end clear

	/**
	 * A helper method that finds the address of the key by using its first character
	 *
	 * @param key the key that needs their address found
	 * @return the address of the key
	 *
	 * @throws IllegalArgumentException if the key is empty or null
	 */
	private int addressOf(String key){ //returns 0 - 51 only
		char firstLetter = key.charAt(0);
		if(Character.isUpperCase(firstLetter)){
			return firstLetter - 'A';
		}
		else if(Character.isLowerCase(firstLetter)){
			return (firstLetter - 'a') + 26;
		}
		else
			throw new IllegalArgumentException("Key must start with 1 letter.");
	} //end addressOf

	/**
	 * Inserts or replaces a row with specific key and its values using direct address
	 *
	 * @param key the row's unique identifier
	 * @param values the list of columns or values associated with the key
	 *
	 * @return the old row's values if a hit was detected OR null if a miss was detected
	 *
	 * @throws IllegalArgumentException if the key is null or empty or the number of values
	 * does not equal the degree
	 *
	 */
	@Override
	public List<Object> put(String key, List<Object> values) {
		// guard conditions (check whether key/values are acceptable)
		if (key == null || key.isEmpty()) {
			throw new IllegalArgumentException("Key must not be null or empty.");
		}

		if (values.size() + 1 != degree){
			throw new IllegalArgumentException("Total number of key and values does not match table degree.");
		}

//		---Put Logic---
		int index = addressOf(key);
		Row existingRow = rows[index];

		//HIT
		if (existingRow != null && existingRow.key().equals(key)){
			fingerprint -= existingRow.hashCode();
			List<Object> oldValues = existingRow.values();
			rows[index] = new Row(key, values);
			fingerprint += rows[index].hashCode();
			return oldValues;
		}

		//MISS
		rows[index] = new Row(key, values);
		size++;
		fingerprint += rows[index].hashCode();
		return null;

	} //end put

	/**
	 * Retrieves the values associated with the key
	 *
	 * @param key the row's unique identifier
	 *
	 * @return the list of the key's values
	 *
	 * @throws IllegalArgumentException if key is null or empty
	 */
	@Override
	public List<Object> get(String key) {

		//Check to make sure key is not null or empty
		if(key == null || key.isEmpty()){
			throw new IllegalArgumentException("The key cannot be null or empty.");
		}

//		---Get Logic---
		int index = addressOf(key);
		Row row = rows[index];

		//HIT
		if (row != null && row.key().equals(key)){
			return row.values();
		}

		//MISS
		return null;

	} //end get

	/**
	 * Removes a row from the table
	 *
	 * @param key the row that needs to be removed
	 *
	 * @return old values list if it's a hit, null if it's a miss
	 *
	 * @throws IllegalArgumentException if key is null or empty
	 */
	@Override
	public List<Object> remove(String key) {

		//Check to make sure key is not null or empty
		if(key == null || key.isEmpty()){
			throw new IllegalArgumentException("The key cannot be null or empty.");
		}

//		---Remove Logic---
		int index = addressOf(key);
		Row row = rows[index];

		//HIT
		if (row != null && row.key().equals(key)){
			fingerprint -= row.hashCode();
			rows[index] = null;
			size--;
			return row.values();
		}

		//MISS
		return null;
	} //end remove

	/**
	 * Gets and returns the degree of the table
	 * @return table degree
	 */
	@Override
	public int degree() {
		return degree;
	} //end degree

	/**
	 * Gets and returns the size of the table
	 * @return table size
	 */
	@Override
	public int size() {
		return size;
	} //end size

	/**
	 * Gets and returns the capacity of the table
	 * @return table capacity
	 */
	@Override
	public int capacity() {
		return capacity;
	} //end capacity

	/**
	 * Gets and returns the hash code of the table
	 * @return table fingerprint
	 */
	@Override
	public int hashCode(){
		return fingerprint;
	} //end hashCode

	/**
	 * Compares the table to obj for equality
	 *
	 * @param obj the object to compare the table against
	 *
	 * @return true if both table and obj are equal, false otherwise
	 */
	@Override
	public boolean equals(Object obj) {
		//TODO: revise method to only consist of two lines that check type and fingerprint
		if (!(obj instanceof Table other)) return false;
		return this.hashCode() == other.hashCode();

	} //end equals

	/**
	 * Returns an iterator over the rows in this table
	 * @return the iterator that checks each non-null value in the table
	 */
	@Override
	public Iterator<Row> iterator() {

		return new Iterator<>() {
			private int currentIndex = 0;

			@Override
			public boolean hasNext() {
				//Advance until next non-null row is found or reach capacity
				while(currentIndex < capacity && rows[currentIndex] == null){currentIndex++;}
				return currentIndex < capacity;
			}

			@Override
			public Row next() {
				if(!hasNext()){
					throw new NoSuchElementException("No more rows in the table.");
				}

				return rows[currentIndex++]; //return current row, then advance
			}
		};
	} //end iterator

	/**
	 * Returns the table name
	 * @return name
	 */
	@Override
	public String name() {
		return name;
	} //end name

	/**
	 * Returns the number of columns in the table
	 * @return columns
	 */
	@Override
	public List<String> columns() {
		return columns;
	} //end columns

	/**
	 * Formats the table to look pretty
	 * @return the formatted table
	 */
	@Override
	public String toString() {
		return toPrettyString();
	} //end toString
} //end class
