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
 * Title: {@link BCcPromoCodeSubSubChannelEO}
 * </p>
 * <p>
 * Description: Promo code sub sub channel EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 11:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoCodeSubSubChannelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_SUB_SUB_CHANNEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_SUB_SUB_CHANNEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_SUB_SUB_CHANNEL_ID_NULLABLE, unique = true)
	private BCcDataId promoCodeSubSubChannelId;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROMO_CODE_SUB_SUB_CHANNEL_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	private BCcSubSubChannelEO subSubChannel;

	/**
	 * Constructs {@link BCcPromoCodeSubSubChannelEO}
	 */
	public BCcPromoCodeSubSubChannelEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoCodeSubSubChannelId();
	}

	/**
	 * @return the promoCodeSubSubChannelId
	 */
	public BCcDataId getPromoCodeSubSubChannelId() {
		return promoCodeSubSubChannelId;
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
	 * @return the subSubChannel
	 */
	public BCcSubSubChannelEO getSubSubChannel() {
		return subSubChannel;
	}

	/**
	 * @param aSubSubChannel the subSubChannel
	 */
	public void setSubSubChannel(BCcSubSubChannelEO aSubSubChannel) {
		subSubChannel = aSubSubChannel;
	}
}
