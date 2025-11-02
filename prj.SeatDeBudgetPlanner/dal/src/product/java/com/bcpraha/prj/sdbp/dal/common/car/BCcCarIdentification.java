package com.bcpraha.prj.sdbp.dal.common.car;

import java.util.Objects;

/**
 * <p>
 * Title: {@link BCcCarIdentification}
 * </p>
 * <p>
 * Description: The car identification
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 07.11.2019 15:17
 */
public final class BCcCarIdentification {

	private final String commissionNumber;
	private final Integer commissionYear;

	/**
	 * Creates the car identification
	 *
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear the commission year
	 * @return the car identification
	 */
	public static BCcCarIdentification of(String aCommissionNumber, Integer aCommissionYear) {
		return new BCcCarIdentification(aCommissionNumber, aCommissionYear);
	}

	/**
	 * Constructs the {@link BCcCarIdentification}
	 *
	 * @param aCommissionNumber the commission number
	 * @param aCommissionYear the commission year
	 */
	private BCcCarIdentification(String aCommissionNumber, Integer aCommissionYear) {
		commissionNumber = aCommissionNumber;
		commissionYear = aCommissionYear;
	}

	/**
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO) {
			return true;
		}
		if (aO == null || getClass() != aO.getClass()) {
			return false;
		}
		BCcCarIdentification other = (BCcCarIdentification) aO;
		return Objects.equals(getCommissionNumber(), other.getCommissionNumber())
				&& Objects.equals(getCommissionYear(), other.getCommissionYear());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getCommissionNumber(), getCommissionYear());
	}
}
