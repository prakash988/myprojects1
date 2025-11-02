package com.bcpraha.prj.sdsc.dal.eo.sale;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalGsCarPrimaryKeyEO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

@Embeddable
public class BCcExternalGsCarPrimaryKeyEO implements Serializable {

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_GS_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	/**
	 * Constructs {@link BCcExternalGsCarPrimaryKeyEO}
	 */
	public BCcExternalGsCarPrimaryKeyEO() {}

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
	public boolean equals(Object aObject) {
		if (this == aObject) {
			return true;
		}
		if (aObject == null) {
			return false;
		}
		if (!(this.getClass().equals(aObject.getClass()))) {
			return false;
		}
		BCcExternalGsCarPrimaryKeyEO other = (BCcExternalGsCarPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(commissionNumber, other.getCommissionNumber())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(commissionYear, other.getCommissionYear())) {
			return false;
		}
		return true;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see Object#hashCode()
	 */
	@Override
	public int hashCode() {
		BCcHashCodeBuilder locBuilder = new BCcHashCodeBuilder();

		locBuilder.append(commissionNumber);
		locBuilder.append(commissionYear);

		return locBuilder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
