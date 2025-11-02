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
import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoCodeForGridEO}
 * </p>
 * <p>
 * Description: promo code for grid
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 1:57 PM
 */
@Entity
@Table(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPromoCodeForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_ENTITY.PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.PROMO_CODE_ID_FIELD_NAME, unique = true)
	private BCcDataId promoCodeId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, unique = true)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Type(type = BCcDataOriginTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.ORIGIN_TYPE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnDataOriginType originType;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.PROMO_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoCode;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.PROMO_CODE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodeName;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.PROMO_CODE_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoCodeGroupName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcDataLifecycleStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnDataLifecycleState state;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.SUB_SUB_CHANNEL_NAMES_FIELD_NAME, insertable = false, updatable = false)
	private String subSubChannelNames;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROMO_CODE_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcPromoCodeForGridEO}
	 */
	public BCcPromoCodeForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoCodeId();
	}

	/**
	 * Gets promo code id
	 *
	 * @return get promo code id
	 */
	public BCcDataId getPromoCodeId() {
		return promoCodeId;
	}

	/**
	 * Gets market id
	 *
	 * @return market id
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * Gets mandant id
	 *
	 * @return mandant id
	 */
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * Gets market mandant id
	 *
	 * @return market mandant id
	 */
	public BCcDataId getMarketMandantId() {
		return marketMandantId;
	}

	/**
	 * Gets market name
	 *
	 * @return market name
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	public BCnMandant getMandant() {
		return mandant;
	}

	/**
	 * @return the originType
	 */
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Gets promo code
	 *
	 * @return promo code
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * Gets promo code name
	 *
	 * @return promo code name
	 */
	public String getPromoCodeName() {
		return promoCodeName;
	}

	/**
	 * Gets promo code group name
	 *
	 * @return promo code group name
	 */
	public String getPromoCodeGroupName() {
		return promoCodeGroupName;
	}

	/**
	 * Gets valid since
	 *
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Gets valid until
	 *
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Gets state
	 *
	 * @return state
	 */
	public BCnDataLifecycleState getState() {
		return state;
	}

	/**
	 * @return the subSubChannelNames
	 */
	public String getSubSubChannelNames() {
		return subSubChannelNames;
	}

	/**
	 * Gets created by user name
	 *
	 * @return created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * Gets created at
	 *
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Gets changed by user name
	 *
	 * @return changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * Gets changed at
	 *
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
