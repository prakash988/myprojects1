package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationCarModelTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationCarModelForGridEO}
 * </p>
 * <p>
 * Description: the protocol authorization car model for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman
 * @date 10/19/2020 6:38 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolAuthorizationCarModelForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_CAR_MODEL_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolAuthorizationCarModelId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolAuthorizationId;

	@Type(type = BCcProtocolAuthorizationCarModelTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolAuthorizationCarModelType carModelType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_LINE_ENTITY.EXTERNAL_CAR_LINE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.EXTERNAL_CAR_LINE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId externalCarLineId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_LINE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carLineCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_LINE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carLineName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_UTILIZATION_ENTITY.EXTERNAL_CAR_UTILIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.EXTERNAL_CAR_UTILIZATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId externalCarUtilizationId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_UTILIZATION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_CAR_MODEL_FOR_GRID_ENTITY.CAR_UTILIZATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carUtilizationName;

	/**
	 * Constructs {@link BCcProtocolAuthorizationCarModelForGridEO}
	 */
	public BCcProtocolAuthorizationCarModelForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationCarModelId();
	}

	/**
	 * @return protocol car model id
	 */
	public BCcDataId getProtocolAuthorizationCarModelId() {
		return protocolAuthorizationCarModelId;
	}

	/**
	 * @return the protocolAuthorizationId
	 */
	public BCcDataId getProtocolAuthorizationId() {
		return protocolAuthorizationId;
	}

	/**
	 * @return the carModelType
	 */
	public BCnProtocolAuthorizationCarModelType getCarModelType() {
		return carModelType;
	}

	/**
	 * @return the carModelId
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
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

	/**
	 * @return the externalCarLineId
	 */
	public BCcDataId getExternalCarLineId() {
		return externalCarLineId;
	}

	/**
	 * @return the carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * @return the carLineName
	 */
	public String getCarLineName() {
		return carLineName;
	}

	/**
	 * @return the externalCarUtilizationId
	 */
	public BCcDataId getExternalCarUtilizationId() {
		return externalCarUtilizationId;
	}

	/**
	 * @return the carUtilizationCode
	 */
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * @return the carUtilizationName
	 */
	public String getCarUtilizationName() {
		return carUtilizationName;
	}
}
