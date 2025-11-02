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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAccountingDefinitionState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAccountingDefinitionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionForGridEO}
 * </p>
 * <p>
 * Description: Protocol accounting definition for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.05.2023 9:36
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolAccountingDefinitionForGridEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_IDENT_FIELD_NAME, unique = true)
	private String protocolAccountingDefinitionIdent;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_FIELD_NAME)
	private BCcDataId protocolAccountingDefinitionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.PROMO_CODE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoCodeId;

	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.PROMO_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId subSubChannelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String subSubChannelName;

	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.OPE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String opeCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.EOTP_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String eotpCode;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcProtocolAccountingDefinitionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolAccountingDefinitionState state;

	@Column(name = BCcgMetadata.V_PROTOCOL_ACCOUNTING_DEFINITION_FOR_GRID_ENTITY.IS_INCONSISTENT_FIELD_NAME, insertable = false, updatable = false)
	private boolean isInconsistent;

	@Override
	protected Object getBusinessKey() {
		return getProtocolAccountingDefinitionIdent();
	}

	/**
	 * Gets protocol accounting definition ident.
	 *
	 * @return the protocol accounting definition ident
	 */
	public String getProtocolAccountingDefinitionIdent() {
		return protocolAccountingDefinitionIdent;
	}

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	public BCcDataId getProtocolAccountingDefinitionId() {
		return protocolAccountingDefinitionId;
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
	 * Gets promo code id.
	 *
	 * @return the promo code id
	 */
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * Gets sub sub channel id.
	 *
	 * @return the sub sub channel id
	 */
	public BCcDataId getSubSubChannelId() {
		return subSubChannelId;
	}

	/**
	 * Gets sub sub channel name.
	 *
	 * @return the sub sub channel name
	 */
	public String getSubSubChannelName() {
		return subSubChannelName;
	}

	/**
	 * Gets ope code.
	 *
	 * @return the ope code
	 */
	public String getOpeCode() {
		return opeCode;
	}

	/**
	 * Gets eotp code.
	 *
	 * @return the eotp code
	 */
	public String getEotpCode() {
		return eotpCode;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Gets state.
	 *
	 * @return the state
	 */
	public BCnProtocolAccountingDefinitionState getState() {
		return state;
	}

	/**
	 * Is inconsistent boolean.
	 *
	 * @return the boolean
	 */
	public boolean isInconsistent() {
		return isInconsistent;
	}

}
