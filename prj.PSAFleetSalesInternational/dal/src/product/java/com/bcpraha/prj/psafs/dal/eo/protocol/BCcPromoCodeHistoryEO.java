package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoCodeHistoryEO}
 * </p>
 * <p>
 * Description: promo code history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/4/2021 1:09 PM
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoCodeHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId promoCodeHistoryId;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCodeEO;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_GROUP_ID_NULLABLE)
	private BCcPromoCodeGroupEO promoCodeGroup;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_LENGTH)
	private String promoCode;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NAME_NULLABLE, length = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_NAME_LENGTH)
	private String promoCodeName;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcPromoCodeHistoryEO}
	 */
	public BCcPromoCodeHistoryEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoCodeHistoryId();
	}

	/**
	 * @return teh promo code history id
	 */
	public BCcDataId getPromoCodeHistoryId() {
		return promoCodeHistoryId;
	}

	/**
	 * @return the promo code eo
	 */
	public BCcPromoCodeEO getPromoCodeEO() {
		return promoCodeEO;
	}

	/**
	 * @param aPromoCodeEO the promo code EO
	 */
	public void setPromoCodeEO(BCcPromoCodeEO aPromoCodeEO) {
		promoCodeEO = aPromoCodeEO;
	}

	/**
	 * @return promo code group
	 */
	public BCcPromoCodeGroupEO getPromoCodeGroup() {
		return promoCodeGroup;
	}

	/**
	 * @param aPromoCodeGroup promo code group
	 */
	public void setPromoCodeGroup(BCcPromoCodeGroupEO aPromoCodeGroup) {
		promoCodeGroup = aPromoCodeGroup;
	}

	/**
	 * @return promo code
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * @param aPromoCode promo code
	 */
	public void setPromoCode(String aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * @return promo code name
	 */
	public String getPromoCodeName() {
		return promoCodeName;
	}

	/**
	 * @param aPromoCodeName promo code name
	 */
	public void setPromoCodeName(String aPromoCodeName) {
		promoCodeName = aPromoCodeName;
	}

	/**
	 * @return valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
