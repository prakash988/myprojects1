package com.bcpraha.prj.sdbp.dal.eo.car;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfCarNadinActionPrimaryKeyEO}
 * </p>
 * <p>
 * Description: External VKF car NADIN action primary key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 15:01
 */
@Embeddable
public class BCcExternalVkfCarNadinActionPrimaryKeyEO implements Serializable {

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String nadinActionCode;

	/**
	 * Constructs {@link BCcExternalVkfCarNadinActionPrimaryKeyEO}
	 */
	public BCcExternalVkfCarNadinActionPrimaryKeyEO() {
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

	/**
	 * @return the nadinActionCode
	 */
	public String getNadinActionCode() {
		return nadinActionCode;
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
		BCcExternalVkfCarNadinActionPrimaryKeyEO other = (BCcExternalVkfCarNadinActionPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(commissionNumber, other.getCommissionNumber())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(commissionYear, other.getCommissionYear())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(nadinActionCode, other.getNadinActionCode())) {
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
		locBuilder.append(nadinActionCode);

		return locBuilder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
