package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionEO}
 * </p>
 * <p>
 * Description: Protocol accounting definition EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.05.2023 9:58
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolAccountingDefinitionEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROTOCOL_ACCOUNTING_DEFINITION_ID_NULLABLE, unique = true)
	private BCcDataId protocolAccountingDefinitionId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROMO_CODE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SUB_SUB_CHANNEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.SUB_SUB_CHANNEL_ID_NULLABLE)
	private BCcSubSubChannelEO subSubChannel;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.OPE_CODE_LENGTH)
	private String opeCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.EOTP_CODE_LENGTH)
	private String eotpCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_ACCOUNTING_DEFINITION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_ACCOUNTING_DEFINITION_EO.PROTOCOL_ACCOUNTING_DEFINITION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolAccountingDefinitionEO> externalProtocolAccountingDefinitionCollection = new ArrayList<>();

	/**
	 * Instantiates a new B cc protocol accounting definition eo.
	 */
	public BCcProtocolAccountingDefinitionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolAccountingDefinitionId();
	}

	/**
	 * Gets protocol accounting definition id.
	 *
	 * @return the protocol accounting definition id
	 */
	public BCcDataId getProtocolAccountingDefinitionId() {
		return protocolAccountingDefinitionId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		BCcPromoCodeEO promoCodeEO = getPromoCode();
		if (promoCodeEO == null) {
			return null;
		}

		return promoCodeEO.getMarketMandant();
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
	 * Gets sub sub channel.
	 *
	 * @return the sub sub channel
	 */
	public BCcSubSubChannelEO getSubSubChannel() {
		return subSubChannel;
	}

	/**
	 * Sets sub sub channel.
	 *
	 * @param aSubSubChannel the sub sub channel
	 */
	public void setSubSubChannel(BCcSubSubChannelEO aSubSubChannel) {
		subSubChannel = aSubSubChannel;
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
	 * Sets ope code.
	 *
	 * @param aOpeCode the ope code
	 */
	public void setOpeCode(String aOpeCode) {
		opeCode = aOpeCode;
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
	 * Sets eotp code.
	 *
	 * @param aEotpCode the eotp code
	 */
	public void setEotpCode(String aEotpCode) {
		eotpCode = aEotpCode;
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
	 * Sets valid since.
	 *
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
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
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * Gets external protocol accounting definition collection.
	 *
	 * @return external protocol accounting definition collection
	 */
	public Collection<BCcExternalProtocolAccountingDefinitionEO> getExternalProtocolAccountingDefinitionCollection() {
		return externalProtocolAccountingDefinitionCollection;
	}
}
