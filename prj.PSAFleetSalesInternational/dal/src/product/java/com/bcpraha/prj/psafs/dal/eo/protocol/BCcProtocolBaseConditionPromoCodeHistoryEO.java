package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionPromoCodeHistoryEO}
 * </p>
 * <p>
 * Description: Protocol base condition promo code history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.6.2021 23:25
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolBaseConditionPromoCodeHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolBaseConditionPromoCodeHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_BASE_CONDITION_HISTORY_ID_NULLABLE)
	private BCcProtocolBaseConditionHistoryEO protocolBaseConditionHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_BASE_CONDITION_PROMO_CODE_HISTORY_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;


	/**
	 * {@link BCcProtocolBaseConditionPromoCodeHistoryEO}
	 */
	public BCcProtocolBaseConditionPromoCodeHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolBaseConditionPromoCodeHistoryId();
	}

	/**
	 * Gets protocol promo code history id.
	 *
	 * @return the protocol promo code history id
	 */
	public BCcDataId getProtocolBaseConditionPromoCodeHistoryId() {
		return protocolBaseConditionPromoCodeHistoryId;
	}

	/**
	 * @return the protocolBaseConditionHistory
	 */
	public BCcProtocolBaseConditionHistoryEO getProtocolBaseConditionHistory() {
		return protocolBaseConditionHistory;
	}

	/**
	 * @param aProtocolBaseConditionHistory the protocolBaseConditionHistory
	 */
	public void setProtocolBaseConditionHistory(BCcProtocolBaseConditionHistoryEO aProtocolBaseConditionHistory) {
		protocolBaseConditionHistory = aProtocolBaseConditionHistory;
	}

	/**
	 * @return the promoCode
	 */
	public BCcPromoCodeEO getPromoCode() {
		return promoCode;
	}

	/**
	 * @param aPromoCode the promoCode
	 */
	public void setPromoCode(BCcPromoCodeEO aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aDefault the default
	 */
	public void setDefault(boolean aDefault) {
		isDefault = aDefault;
	}

}
