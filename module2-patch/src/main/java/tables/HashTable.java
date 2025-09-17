package tables;

import java.util.Iterator;
import java.util.List;

import model.DataTable;
import model.Row;
import model.Table;

public class HashTable implements DataTable {
	public HashTable(String name, List<String> columns) {
		throw new UnsupportedOperationException("Implement 2-parameter constructor for Module 2");
	}

	@Override
	public void clear() {
		throw new UnsupportedOperationException("Implement clear for Module 2");
	}

	private int hashFunction(String key) {
		String salted_key = key + "Billy Phung"; //OR key = key + "name" (bad practice however) 
		
		//Polynomial Rolling Hash
		//
		// initialize result variable
		// loop through each char/byte
		//	 for each char/byte, do some math on the result variable
		//
		// for primary hash: floorMod by capacity and return it (return Math.floorMod(hash, capacity);) <--returns a real index
		// else for secondary hash: convert to odd num and return it

		//What's FNV Hash???

		
	}

	//helper method for double hashing
	private int doubleHash(String key){
		//Polynomial Rolling Hash
		//
		//Initialize result variable
		//loop through each char/byte
		//	for each char/byte, do some math on the result variable
		//
		//convert to odd num and return it
	}

	@Override
	public List<Object> put(String key, List<Object> values) {
		throw new UnsupportedOperationException("Implement put for Module 2");
	}

	@Override
	public List<Object> get(String key) {
		throw new UnsupportedOperationException("Implement get for Module 2");
	}

	@Override
	public List<Object> remove(String key) {
		throw new UnsupportedOperationException("Implement remove for Module 2");
	}

	@Override
	public int degree() {
		throw new UnsupportedOperationException("Implement degree for Module 2");
	}

	@Override
	public int size() {
		throw new UnsupportedOperationException("Implement size for Module 2");
	}

	@Override
	public int capacity() {
		throw new UnsupportedOperationException("Implement capacity for Module 2");
	}

	@Override
	public int hashCode() {
		throw new UnsupportedOperationException("Implement hashCode (fingerprint) for Module 2");
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Table &&
			this.hashCode() == obj.hashCode();
	}

	@Override
	public Iterator<Row> iterator() {
		return new Iterator<>() {


			@Override
			public boolean hasNext() {
				throw new UnsupportedOperationException("Implement iterator's hasNext for Module 2");
			}

			@Override
			public Row next() {
				throw new UnsupportedOperationException("Implement iterator's next for Module 2");
			}
		};
	}

	@Override
	public String name() {
		throw new UnsupportedOperationException("Implement name for Module 2");
	}

	@Override
	public List<String> columns() {
		throw new UnsupportedOperationException("Implement columns for Module 2");
	}

	@Override
	public String toString() {
		return toPrettyString();
	}
}
