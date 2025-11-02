package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationLevelEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationInconsistencyForGridEO}
 * </p>
 * <p>
 * Description: protocol authorization inconsistency for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/3/2021 10:40 AM
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolAuthorizationInconsistencyForGridEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_INCONSISTENCY_IDENT_FIELD_NAME, unique = true)
	private String protocolAuthorizationInconsistencyIdent;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_ENTITY.PROTOCOL_AUTHORIZATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolAuthorizationId;

	@Type(type = BCcProtocolAuthorizationLevelEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_LEVEL_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolAuthorizationLevel protocolAuthorizationLevel;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.CAR_MODEL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId carModelId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.CAR_MODEL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carModelCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.CAR_MODEL_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carModelName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROMO_CODE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoCodeId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROMO_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.DISCOUNT_BY_PROTOCOL_BASE_CONDITION_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discountByProtocolBaseCondition;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolBaseConditionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolBaseConditionName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolAuthorizationRestrictionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_AUTHORIZATION_INCONSISTENCY_FOR_GRID_ENTITY.DISCOUNT_BY_PROTOCOL_AUTHORIZATION_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal discountByProtocolAuthorization;

	/**
	 * Constructs {@link BCcProtocolAuthorizationInconsistencyForGridEO}
	 */
	public BCcProtocolAuthorizationInconsistencyForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationInconsistencyIdent();
	}

	/**
	 * @return protocol authorization inconsistency ident
	 */
	public String getProtocolAuthorizationInconsistencyIdent() {
		return protocolAuthorizationInconsistencyIdent;
	}

	/**
	 * @return market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return market mandant id
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * @return market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return protocol authorization id
	 */
	public BCcDataId getProtocolAuthorizationId() {
		return protocolAuthorizationId;
	}

	/**
	 * @return protocol authorization level
	 */
	public BCnProtocolAuthorizationLevel getProtocolAuthorizationLevel() {
		return protocolAuthorizationLevel;
	}

	/**
	 * @return car model id
	 */
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	/**
	 * @return car model code
	 */
	public String getCarModelCode() {
		return carModelCode;
	}

	/**
	 * @return car model name
	 */
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @return promo code id
	 */
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	/**
	 * @return promo code
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * @return value by protocol base condition
	 */
	public BigDecimal getDiscountByProtocolBaseCondition() {
		return discountByProtocolBaseCondition;
	}

	/**
	 * @return protocol base condition id
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * @return protocol base condition name
	 */
	public String getProtocolBaseConditionName() {
		return protocolBaseConditionName;
	}

	/**
	 * @return protocol authorization restriction id
	 */
	public BCcDataId getProtocolAuthorizationRestrictionId() {
		return protocolAuthorizationRestrictionId;
	}

	/**
	 * @return discount by protocol authorization
	 */
	public BigDecimal getDiscountByProtocolAuthorization() {
		return discountByProtocolAuthorization;
	}
}
