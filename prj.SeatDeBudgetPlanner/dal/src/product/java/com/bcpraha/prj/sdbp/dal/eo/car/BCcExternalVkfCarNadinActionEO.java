package com.bcpraha.prj.sdbp.dal.eo.car;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalVkfCarNadinActionEO}
 * </p>
 * <p>
 * Description: External VKF car nadin action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2020 14:57
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.ENTITY_NAME)
public class BCcExternalVkfCarNadinActionEO extends BCcCommonEO {

	@Id
	private BCcExternalVkfCarNadinActionPrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@ManyToOne(optional = true, fetch = FetchType.LAZY)
	@JoinColumns({
			@JoinColumn(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false),
			@JoinColumn(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.COMMISSION_YEAR_FIELD_NAME, referencedColumnName = BCcgMetadata.V_ESR_VKF_CAR_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	})
	private BCcExternalVkfCarEO externalVkfCar;

	@Column(name = BCcgMetadata.V_ESR_VKF_CAR_NADIN_ACTION_ENTITY.NADIN_ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String nadinActionCode;

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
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
	 * @return the externalVkfCarEO
	 */
	public BCcExternalVkfCarEO getExternalVkfCar() {
		return externalVkfCar;
	}

	/**
	 * @return the nadinActionCode
	 */
	public String getNadinActionCode() {
		return nadinActionCode;
	}
}
