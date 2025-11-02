package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityChangeType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationDataConsistencyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationExecutionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolValidityChangeTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorForGridEO}
 * </p>
 * <p>
 * Description: Protocol modification descriptor for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.04.2024 11:10
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolModificationDescriptorForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolModificationDescriptorId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolMassOperationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodes;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolState protocolState;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.IS_FINANCIAL_APPROVAL_FIELD_NAME, insertable = false, updatable = false)
	private boolean isFinancialApproval;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.IS_PROFITABILITY_STUDY_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProfitabilityStudy;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.ESTIMATED_RBCV_PERCENTAGE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal estimatedRbcvPercentage;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.ADDED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String addedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.ADDED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date addedAt;

	@Type(type = BCcProtocolValidityChangeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_VALIDITY_CHANGE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolValidityChangeType protocolValidityChangeType;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.IS_CAR_MODEL_OVERLAPPING_FIELD_NAME, insertable = false, updatable = false)
	private boolean isCarModelOverlapping;

	@Type(type = BCcProtocolOperationDataConsistencyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.DATA_CONSISTENCY_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolOperationDataConsistencyState dataConsistencyState;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.IS_PROTOCOL_UP_TO_DATE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isProtocolUpToDate;

	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.IS_MESSAGE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isMessage;

	@Type(type = BCcProtocolOperationExecutionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MODIFICATION_DESCRIPTOR_FOR_GRID_ENTITY.EXECUTION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolOperationExecutionState executionState;

	@Override
	protected Object getBusinessKey() {
		return protocolModificationDescriptorId;
	}

	/**
	 * @return the protocolModificationDescriptorId
	 */
	public BCcDataId getProtocolModificationDescriptorId() {
		return protocolModificationDescriptorId;
	}

	/**
	 * @return the protocolMassOperationId
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the mandantId
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the marketMandantId
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customerCode
	 */
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the customerLegalName
	 */
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @return the protocolTypeName
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * @return the protocolLevel
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * @return the protocolSalesType
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * @return the promoCodes
	 */
	public String getPromoCodes() {
		return promoCodes;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the protocolState
	 */
	public BCnProtocolState getProtocolState() {
		return protocolState;
	}

	/**
	 * @return the financialApproval
	 */
	public boolean isFinancialApproval() {
		return isFinancialApproval;
	}

	/**
	 * @return the profitabilityStudy
	 */
	public boolean isProfitabilityStudy() {
		return isProfitabilityStudy;
	}

	/**
	 * @return the estimatedRbcvPercentage
	 */
	public BigDecimal getEstimatedRbcvPercentage() {
		return estimatedRbcvPercentage;
	}

	/**
	 * @return the addedByUserName
	 */
	public String getAddedByUserName() {
		return addedByUserName;
	}

	/**
	 * @return the addedAt
	 */
	public Date getAddedAt() {
		return addedAt;
	}

	/**
	 * @return the protocolValidityChangeType
	 */
	public BCnProtocolValidityChangeType getProtocolValidityChangeType() {
		return protocolValidityChangeType;
	}

	/**
	 * @return the carModelOverlapping
	 */
	public boolean isCarModelOverlapping() {
		return isCarModelOverlapping;
	}

	/**
	 * @return the dataConsistencyState
	 */
	public BCnProtocolOperationDataConsistencyState getDataConsistencyState() {
		return dataConsistencyState;
	}

	/**
	 * @return the protocolUpToDate
	 */
	public boolean isProtocolUpToDate() {
		return isProtocolUpToDate;
	}

	/**
	 * @return the message
	 */
	public boolean isMessage() {
		return isMessage;
	}

	/**
	 * @return execution state
	 */
	public BCnProtocolOperationExecutionState getExecutionState() {
		return executionState;
	}
}
