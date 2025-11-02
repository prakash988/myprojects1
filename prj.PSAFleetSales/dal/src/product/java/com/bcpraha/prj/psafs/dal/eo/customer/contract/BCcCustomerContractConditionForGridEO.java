package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractConditionForGridEO}
 * </p>
 * <p>
 * Description: customer contract condition for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/20/2019 1:24 PM
 */
@Entity
@Table(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerContractConditionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CONTRACT_CONDITION_ENTITY.CONTRACT_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CONTRACT_CONDITION_ID_FIELD_NAME, unique = true)
	private BCcDataId customerContractConditionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CONTRACT_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerContractTypeName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_SET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId carModelSetId;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_SET_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetCode;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_SET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelSetName;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isActive;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CAR_MODEL_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carModelCount;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId documentId;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.DOCUMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String documentName;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CONTRACT_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer customerContractCount;

	@Column(name = BCcgMetadata.V_CONTRACT_CONDITION_FOR_GRID_ENTITY.CAR_BONUS_APPLICATION_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carBonusApplicationCount;

	/**
	 * Constructs {@link BCcCustomerContractConditionForGridEO}
	 */
	public BCcCustomerContractConditionForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractConditionId();
	}

	/**
	 * @return the customer contract condition id
	 */
	public BCcDataId getCustomerContractConditionId() {
		return customerContractConditionId;
	}

	/**
	 * @return the mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the customer contract type name
	 */
	public String getCustomerContractTypeName() {
		return customerContractTypeName;
	}

	/**
	 * @return the car model set id
	 */
	public BCcDataId getCarModelSetId() {
		return carModelSetId;
	}

	/**
	 * @return the car model set code
	 */
	public String getCarModelSetCode() {
		return carModelSetCode;
	}

	/**
	 * @return the car model set name
	 */
	public String getCarModelSetName() {
		return carModelSetName;
	}

	/**
	 * @return is active
	 */
	public boolean isActive() {
		return isActive;
	}

	/**
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the car model count
	 */
	public Integer getCarModelCount() {
		return carModelCount;
	}

	/**
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the document
	 */
	public BCcDataId getDocumentId() {
		return documentId;
	}

	/**
	 * @return the document name
	 */
	public String getDocumentName() {
		return documentName;
	}

	/**
	 * @return the customer contract count
	 */
	public Integer getCustomerContractCount() {
		return customerContractCount;
	}

	/**
	 * @return the car bonus application count
	 */
	public Integer getCarBonusApplicationCount() {
		return carBonusApplicationCount;
	}
}
