package de.dkfz.esr.transmissionlibrary.utility;

/**
 * @param <X>
 * @param <Y>
 */
public class Tuple<X, Y> {

	private X x;
	private Y y;

	/**
	 * @param x
	 * @param y
	 */
	public Tuple(X x, Y y) {
		this.x = x;
		this.y = y;
	}

	/**
	 *
	 */
	public Tuple() {
		this.x = null;
		this.y = null;
	}

	/**
	 * @return
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((y == null) ? 0 : y.hashCode());
		result = prime * result + ((x == null) ? 0 : x.hashCode());
		return result;
	}

	/**
	 * @param o
	 * @return
	 */
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null) {
			return false;
		}
		if (getClass() == o.getClass()) {
			boolean sameX = false;
			boolean sameY = false;
			Tuple<X, Y> tuple = (Tuple<X, Y>) o;
			if (x instanceof String) {
				if (this.x.equals(tuple.getX())) {
					sameX = true;
				}
			} else {
				if (this.x == tuple.getX()) {
					sameX = true;
				}
			}
			if (y instanceof String) {
				if (this.y.equals(tuple.getY())) {
					sameY = true;
				}
			} else {
				if (this.y == tuple.getY()) {
					sameY = true;
				}
			}
			return sameX && sameY;
		}
		return false;
	}

	/**
	 * @return
	 */
	public X getX() {
		return x;
	}

	/**
	 * @param x
	 */
	public void setX(X x) {
		this.x = x;
	}

	/**
	 * @return
	 */
	public Y getY() {
		return y;
	}

	/**
	 * @param y
	 */
	public void setY(Y y) {
		this.y = y;
	}
}
