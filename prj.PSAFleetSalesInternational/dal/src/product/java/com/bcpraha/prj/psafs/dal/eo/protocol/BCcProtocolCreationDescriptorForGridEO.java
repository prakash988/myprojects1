package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolDealerAccessType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolDealerAccessTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationDataConsistencyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationExecutionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorForGridEO}
 * </p>
 * <p>
 * Description: EO for view V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6 /14/2023 3:17 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolCreationDescriptorForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = false)
	private BCcDataId protocolCreationDescriptorId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;
	
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME)
	private BCcDataId protocolMassOperationId;

	@Type(type = BCcProtocolOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.OPERATION_TYPE_FIELD_NAME)
	private BCnProtocolOperationType operationType;

	@Type(type = BCcProtocolOperationDataConsistencyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.DATA_CONSISTENCY_STATE_FIELD_NAME)
	private BCnProtocolOperationDataConsistencyState dataConsistencyState;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME)
	private String customerName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME)
	private BCcDataId protocolId;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME)
	private String protocolCode;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_VALID_SINCE_FIELD_NAME)
	private Date protocolValidSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_VALID_UNTIL_FIELD_NAME)
	private Date protocolValidUntil;

	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_STATE_FIELD_NAME)
	private BCnProtocolState protocolState;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_OWNER_AREA_NAME_FIELD_NAME)
	private String protocolOwnerAreaName;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;
	
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.TCO_CODE_FIELD_NAME)
	private String tcoCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.CASH_CCB_CODE_FIELD_NAME)
	private String cashCcbCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.LEASER_CCB_CODE_FIELD_NAME)
	private String leaserCcbCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROMO_CODES_FIELD_NAME)
	private String promoCodes;

	@Type(type = BCcProtocolDealerAccessTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_DEALER_ACCESS_TYPE_FIELD_NAME)
	private BCnProtocolDealerAccessType protocolDealerAccessType;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.DEALER_NUMBERS_FIELD_NAME)
	private String dealerNumbers;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.LEASERS_FIELD_NAME)
	private String leasers;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.ADDED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String addedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.ADDED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date addedAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.IS_MESSAGE_FIELD_NAME)
	private boolean isMessage;

	@Type(type = BCcProtocolOperationExecutionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_CREATION_DESCRIPTOR_FOR_GRID_ENTITY.EXECUTION_STATE_FIELD_NAME)
	private BCnProtocolOperationExecutionState executionState;

	@Override
	protected Object getBusinessKey() {
		return protocolCreationDescriptorId;
	}

	/**
	 * Constructs {@link BCcProtocolCreationDescriptorForGridEO}
	 */
	public BCcProtocolCreationDescriptorForGridEO() {
		super();
	}

	/**
	 * Gets protocol creation descriptor id.
	 *
	 * @return the protocolCreationDescriptorId
	 */
	public BCcDataId getProtocolCreationDescriptorId() {
		return protocolCreationDescriptorId;
	}

	/**
	 * Gets market id.
	 *
	 * @return the market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets mandant id.
	 *
	 * @return the mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * Gets market mandant id.
	 *
	 * @return the market mandant id
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * Gets protocol mass operation id.
	 *
	 * @return the protocol mass operation id
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * Gets operation type.
	 *
	 * @return the operation type
	 */
	public BCnProtocolOperationType getOperationType() {
		return operationType;
	}

	/**
	 * Gets data consistency state.
	 *
	 * @return the data consistency state
	 */
	public BCnProtocolOperationDataConsistencyState getDataConsistencyState() {
		return dataConsistencyState;
	}

	/**
	 * Gets customer id.
	 *
	 * @return the customer id
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * Gets customer name.
	 *
	 * @return the customer name
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * Gets protocol id.
	 *
	 * @return the protocol id
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * Gets protocol valid since.
	 *
	 * @return the protocol valid since
	 */
	public Date getProtocolValidSince() {
		return protocolValidSince;
	}

	/**
	 * Gets protocol valid until.
	 *
	 * @return the protocol valid until
	 */
	public Date getProtocolValidUntil() {
		return protocolValidUntil;
	}

	/**
	 * Gets protocol state.
	 *
	 * @return the protocol state
	 */
	public BCnProtocolState getProtocolState() {
		return protocolState;
	}

	/**
	 * Gets protocol owner area name.
	 *
	 * @return the protocol owner area name
	 */
	public String getProtocolOwnerAreaName() {
		return protocolOwnerAreaName;
	}

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocol type name
	 */
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * Gets protocol level.
	 *
	 * @return the protocol level
	 */
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * Gets protocol sales type.
	 *
	 * @return the protocol sales type
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * Gets tco code.
	 *
	 * @return the tco code
	 */
	public String getTcoCode() {
		return tcoCode;
	}

	/**
	 * Gets cash ccb code.
	 *
	 * @return the cash ccb code
	 */
	public String getCashCcbCode() {
		return cashCcbCode;
	}

	/**
	 * Gets leaser ccb code.
	 *
	 * @return the leaser ccb code
	 */
	public String getLeaserCcbCode() {
		return leaserCcbCode;
	}

	/**
	 * Gets promo codes.
	 *
	 * @return the promo codes
	 */
	public String getPromoCodes() {
		return promoCodes;
	}

	/**
	 * Gets protocol dealer access type.
	 *
	 * @return the protocol dealer access type
	 */
	public BCnProtocolDealerAccessType getProtocolDealerAccessType() {
		return protocolDealerAccessType;
	}

	/**
	 * Gets dealer numbers.
	 *
	 * @return the dealer numbers
	 */
	public String getDealerNumbers() {
		return dealerNumbers;
	}

	/**
	 * Gets leasers.
	 *
	 * @return the leasers
	 */
	public String getLeasers() {
		return leasers;
	}

	/**
	 * Gets added by user name.
	 *
	 * @return the added by user name
	 */
	public String getAddedByUserName() {
		return addedByUserName;
	}

	/**
	 * Gets added at.
	 *
	 * @return the added at
	 */
	public Date getAddedAt() {
		return addedAt;
	}

	/**
	 * Is message boolean.
	 *
	 * @return the boolean
	 */
	public boolean isMessage() {
		return isMessage;
	}

	/**
	 * Gets execution state.
	 *
	 * @return the execution state
	 */
	public BCnProtocolOperationExecutionState getExecutionState() {
		return executionState;
	}
}
