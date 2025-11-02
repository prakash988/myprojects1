package com.bcpraha.prj.sdbp.dal.eo.car;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhCarEquipmentPrimaryKeyEO}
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
public class BCcExternalDwhCarEquipmentPrimaryKeyEO implements Serializable {

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carEquipmentCode;
	
	/**
	 * Constructs {@link BCcExternalDwhCarEquipmentPrimaryKeyEO}
	 */
	public BCcExternalDwhCarEquipmentPrimaryKeyEO() {}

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
	 * @return the carEquipmentCode
	 */
	public String getCarEquipmentCode() {
		return carEquipmentCode;
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see Object#equals(Object)
	 */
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

		BCcExternalDwhCarEquipmentPrimaryKeyEO locOther = (BCcExternalDwhCarEquipmentPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(commissionNumber, locOther.getCommissionNumber())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(commissionYear, locOther.getCommissionYear())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(carEquipmentCode, locOther.getCarEquipmentCode())) {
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
		locBuilder.append(carEquipmentCode);

		return locBuilder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
