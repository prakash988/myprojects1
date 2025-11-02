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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcAvailableProtocolMassModificationProtocolForGridEO}
 * </p>
 * <p>
 * Description: Available Protocol Mass Modification Protocol For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.04.2024 16:30
 */
@Entity
@Table(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcAvailableProtocolMassModificationProtocolForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String customerCode;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.CUSTOMER_LEGAL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerLegalName;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_TYPE_ENTITY.PROTOCOL_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolTypeId;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolTypeName;

	@Type(type = BCcProtocolLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolLevel protocolLevel;

	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolSalesType protocolSalesType;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROMO_CODES_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodes;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.OWNER_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcProtocolStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.PROTOCOL_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolState protocolState;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.IS_CONFIDENTIAL_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isConfidential;

	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Override
	protected Object getBusinessKey() {
		return getProtocolId();
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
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
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}

	/**
	 * @return protocol type id
	 */
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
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
	 * @return the ownerUserName
	 */
	public String getOwnerUserName() {
		return ownerUserName;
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
	 * @return the confidential
	 */
	public Boolean getConfidential() {
		return isConfidential;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
