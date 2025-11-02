package com.bcpraha.prj.sdbp.dal.eo.car;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhCarModelEO}
 * </p>
 * <p>
 * Description: external dwh car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/31/2019 2:04 PM
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_DWH_CAR_MODEL_ENTITY.ENTITY_NAME)
public class BCcExternalDwhCarModelEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_MODEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long carModelIdent;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_MODEL_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_MODEL_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	/**
	 * Constructs {@link BCcExternalDwhCarModelEO}
	 */
	public BCcExternalDwhCarModelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCarModelIdent();
	}

	/**
	 * @return the carModelIdent
	 */
	public Long getCarModelIdent() {
		return carModelIdent;
	}

	/**
	 * @return the carModelCode
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return the carModelName
	 */
	public String getCarModelName() {
		return carModelName;
	}
}
