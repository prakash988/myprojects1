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
 * Title: {@link BCcProtocolPromoCodeHistoryEO}
 * </p>
 * <p>
 * Description: Protocol promo code history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2021 12:16
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolPromoCodeHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_PROMO_CODE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_PROMO_CODE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_PROMO_CODE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolPromoCodeHistoryId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	private BCcProtocolHistoryEO protocolHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_HISTORY_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	/**
	 * {@link BCcProtocolPromoCodeHistoryEO}
	 */
	public BCcProtocolPromoCodeHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolPromoCodeHistoryId();
	}

	/**
	 * Gets protocol promo code history id.
	 *
	 * @return the protocol promo code history id
	 */
	public BCcDataId getProtocolPromoCodeHistoryId() {
		return protocolPromoCodeHistoryId;
	}

	/**
	 * Gets protocol history.
	 *
	 * @return the protocol history
	 */
	public BCcProtocolHistoryEO getProtocolHistory() {
		return protocolHistory;
	}

	/**
	 * Sets protocol history.
	 *
	 * @param aProtocolHistory the protocol history
	 */
	public void setProtocolHistory(BCcProtocolHistoryEO aProtocolHistory) {
		protocolHistory = aProtocolHistory;
	}

	/**
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	public BCcPromoCodeEO getPromoCode() {
		return promoCode;
	}

	/**
	 * Sets promo code.
	 *
	 * @param aPromoCode the promo code
	 */
	public void setPromoCode(BCcPromoCodeEO aPromoCode) {
		promoCode = aPromoCode;
	}
}
