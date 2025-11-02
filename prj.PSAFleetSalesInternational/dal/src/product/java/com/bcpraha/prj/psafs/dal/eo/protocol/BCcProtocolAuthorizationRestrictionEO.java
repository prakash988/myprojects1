package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.Numeric;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationRestrictionValueTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationRestrictionEO}
 * </p>
 * <p>
 * Description: Protocol authorization restriction EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 7.10.2021 15:00:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolAuthorizationRestrictionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_RESTRICTION_ID_NULLABLE, unique = true)
	private BCcDataId protocolAuthorizationRestrictionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID_NULLABLE)
	private BCcProtocolAuthorizationCarModelEO protocolAuthorizationCarModel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROMO_CODE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_TYPE_NULLABLE)
	@Type(type = BCcProtocolAuthorizationRestrictionValueTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_TYPE_LENGTH)
	private BCnProtocolAuthorizationRestrictionValueType restrictionValueType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_NULLABLE)
	@Numeric(precision = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_PRECISION, scale = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_SCALE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.RESTRICTION_VALUE_NULLABLE)
	private BigDecimal restrictionValue;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.IS_CONFLICT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.IS_CONFLICT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.IS_CONFLICT_NULLABLE)
	private boolean isConflict;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.IS_IMPORT_ERROR_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.IS_IMPORT_ERROR_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_AUTHORIZATION_RESTRICTION_ENTITY.IS_IMPORT_ERROR_NULLABLE)
	private boolean isImportError;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_EO.PROTOCOL_AUTHORIZATION_RESTRICTION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolAuthorizationRestrictionHistoryEO> protocolAuthorizationRestrictionHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolAuthorizationRestrictionEO}
	 */
	public BCcProtocolAuthorizationRestrictionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAuthorizationRestrictionId();
	}

	/**
	 * @return the protocolAuthorizationRestrictionId
	 */
	public BCcDataId getProtocolAuthorizationRestrictionId() {
		return protocolAuthorizationRestrictionId;
	}

	/**
	 * @return the protocolAuthorizationCarModel
	 */
	public BCcProtocolAuthorizationCarModelEO getProtocolAuthorizationCarModel() {
		return protocolAuthorizationCarModel;
	}

	/**
	 * @param aProtocolAuthorizationCarModel the protocolAuthorizationCarModel
	 */
	public void setProtocolAuthorizationCarModel(BCcProtocolAuthorizationCarModelEO aProtocolAuthorizationCarModel) {
		protocolAuthorizationCarModel = aProtocolAuthorizationCarModel;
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
	 * @return the restriction value type
	 */
	public BCnProtocolAuthorizationRestrictionValueType getRestrictionValueType() {
		return restrictionValueType;
	}

	/**
	 * @param aRestrictionValueType the restriction value type
	 */
	public void setRestrictionValueType(BCnProtocolAuthorizationRestrictionValueType aRestrictionValueType) {
		restrictionValueType = aRestrictionValueType;
	}

	/**
	 * @return the restriction value
	 */
	public BigDecimal getRestrictionValue() {
		return restrictionValue;
	}

	/**
	 * @param aRestrictionValue the restriction value
	 */
	public void setRestrictionValue(BigDecimal aRestrictionValue) {
		restrictionValue = aRestrictionValue;
	}

	/**
	 * @return the conflict
	 */
	public boolean isConflict() {
		return isConflict;
	}

	/**
	 * @param aConflict the conflict
	 */
	public void setConflict(boolean aConflict) {
		isConflict = aConflict;
	}

	/**
	 * @return the importError
	 */
	public boolean isImportError() {
		return isImportError;
	}

	/**
	 * @param aImportError the importError
	 */
	public void setImportError(boolean aImportError) {
		isImportError = aImportError;
	}

	/**
	 * @return the protocolAuthorizationRestrictionHistoryCollection
	 */
	public Collection<BCcProtocolAuthorizationRestrictionHistoryEO> getProtocolAuthorizationRestrictionHistoryCollection() {
		return protocolAuthorizationRestrictionHistoryCollection;
	}
}
