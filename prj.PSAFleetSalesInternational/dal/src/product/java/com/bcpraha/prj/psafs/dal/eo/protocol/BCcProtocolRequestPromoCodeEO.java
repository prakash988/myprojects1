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
 * Title: {@link BCcProtocolRequestPromoCodeEO}
 * </p>
 * <p>
 * Description: Protocol request promo code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.11.2022 12:59
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolRequestPromoCodeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROTOCOL_REQUEST_PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROTOCOL_REQUEST_PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROTOCOL_REQUEST_PROMO_CODE_ID_NULLABLE, unique = true)
	private BCcDataId protocolRequestPromoCodeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_CURRENT_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_CURRENT_SELECTED_NULLABLE)
	private Boolean isCurrentSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_SELECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_SELECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_SELECTED_NULLABLE)
	private Boolean isSelected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_PROMO_CODE_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	/**
	 * {@link BCcProtocolRequestPromoCodeEO}
	 */
	public BCcProtocolRequestPromoCodeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolRequestPromoCodeId();
	}

	/**
	 * Gets protocol request promo code id.
	 *
	 * @return the protocol request promo code id
	 */
	public BCcDataId getProtocolRequestPromoCodeId() {
		return protocolRequestPromoCodeId;
	}

	/**
	 * Gets protocol request.
	 *
	 * @return the protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * Sets protocol request.
	 *
	 * @param aProtocolRequest the protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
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

	/**
	 * Gets current selected.
	 *
	 * @return the current selected
	 */
	public Boolean getCurrentSelected() {
		return isCurrentSelected;
	}

	/**
	 * Sets current selected.
	 *
	 * @param aCurrentSelected the current selected
	 */
	public void setCurrentSelected(Boolean aCurrentSelected) {
		isCurrentSelected = aCurrentSelected;
	}

	/**
	 * Gets selected.
	 *
	 * @return the selected
	 */
	public Boolean getSelected() {
		return isSelected;
	}

	/**
	 * Sets selected.
	 *
	 * @param aSelected the selected
	 */
	public void setSelected(Boolean aSelected) {
		isSelected = aSelected;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}
}
