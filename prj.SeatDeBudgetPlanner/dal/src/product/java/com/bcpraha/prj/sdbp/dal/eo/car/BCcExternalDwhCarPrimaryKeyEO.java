package com.bcpraha.prj.sdbp.dal.eo.car;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhCarPrimaryKeyEO}
 * </p>
 * <p>
 * Description: External Dwh car primary key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/27/2021 7:48 AM
 */

@Embeddable
public class BCcExternalDwhCarPrimaryKeyEO implements Serializable {

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	/**
	 * Constructs {@link BCcExternalDwhCarPrimaryKeyEO}
	 */
	public BCcExternalDwhCarPrimaryKeyEO() {}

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
		if (!this.getClass().equals(aObject.getClass())) {
			return false;
		}

		BCcExternalDwhCarPrimaryKeyEO locOther = (BCcExternalDwhCarPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(commissionNumber, locOther.getCommissionNumber())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(commissionYear, locOther.getCommissionYear())) {
			return false;
		}
		return true;
	}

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
