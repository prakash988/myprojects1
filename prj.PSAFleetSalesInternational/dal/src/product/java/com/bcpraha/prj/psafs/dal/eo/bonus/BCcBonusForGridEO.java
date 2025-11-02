package com.bcpraha.prj.psafs.dal.eo.bonus;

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
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusCalculationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusPerimeterEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusRecipientTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcReferenceDateTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcMandantEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusForGridEO}
 * </p>
 * <p>
 * Description: bonus for grid eo
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/26/2021 1:34 PM
 */
@Entity
@Table(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcBonusForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_ENTITY.BONUS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_ID_FIELD_NAME, unique = true)
	private BCcDataId bonusId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketMandantId;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcMandantEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.MANDANT_CODE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCnMandant mandant;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String bonusCode;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String bonusName;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_SHORT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String bonusShortName;

	@Type(type = BCcBonusTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusType bonusType;

	@Type(type = BCcBonusPerimeterEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_PERIMETER_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusPerimeter bonusPerimeter;

	@Type(type = BCcBonusRecipientTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_RECIPIENT_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusRecipientType bonusRecipientType;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_RECIPIENT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String bonusRecipientCode;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_RECIPIENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String bonusRecipientName;

	@Type(type = BCcBonusCalculationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_CALCULATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusCalculationType bonusCalculationType;

	@Type(type = BCcReferenceDateTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.REFERENCE_DATE_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnReferenceDateType referenceDateType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.OWNER_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId ownerUserId;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.OWNER_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerUserName;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.OWNER_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String ownerAreaName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.VALID_SINCE_FIELD_NAME, insertable = false, updatable = false)
	private Date validSince;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Type(type = BCcBonusStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.BONUS_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnBonusState bonusState;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.CAR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer carCount;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.TOTAL_AMOUNT_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalAmount;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_BONUS_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Constructs {@link BCcBonusForGridEO}
	 */
	public BCcBonusForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getBonusId();
	}

	/**
	 * @return bonus id
	 */
	public BCcDataId getBonusId() {
		return bonusId;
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
	 * @return bonus code
	 */
	public String getBonusCode() {
		return bonusCode;
	}

	/**
	 * @return bonus name
	 */
	public String getBonusName() {
		return bonusName;
	}

	/**
	 * @return bonus short name
	 */
	public String getBonusShortName() {
		return bonusShortName;
	}

	/**
	 * @return bonus type
	 */
	public BCnBonusType getBonusType() {
		return bonusType;
	}

	/**
	 * @return bonus perimeter
	 */
	public BCnBonusPerimeter getBonusPerimeter() {
		return bonusPerimeter;
	}

	/**
	 * @return bonus recipient type
	 */
	public BCnBonusRecipientType getBonusRecipientType() {
		return bonusRecipientType;
	}

	/**
	 * @return the bonusRecipientCode
	 */
	public String getBonusRecipientCode() {
		return bonusRecipientCode;
	}

	/**
	 * @return the bonusRecipientName
	 */
	public String getBonusRecipientName() {
		return bonusRecipientName;
	}

	/**
	 * @return bonus calculation type
	 */
	public BCnBonusCalculationType getBonusCalculationType() {
		return bonusCalculationType;
	}

	/**
	 * @return reference date type
	 */
	public BCnReferenceDateType getReferenceDateType() {
		return referenceDateType;
	}

	/**
	 * @return owner user id
	 */
	public BCcDataId getOwnerUserId() {
		return ownerUserId;
	}

	/**
	 * @return owner user name
	 */
	public String getOwnerUserName() {
		return ownerUserName;
	}

	/**
	 * @return owner area name
	 */
	public String getOwnerAreaName() {
		return ownerAreaName;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return bonus state
	 */
	public BCnBonusState getBonusState() {
		return bonusState;
	}

	/**
	 * @return car count
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @return total amount
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	/**
	 * @return created by user name
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return changed by user name
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
