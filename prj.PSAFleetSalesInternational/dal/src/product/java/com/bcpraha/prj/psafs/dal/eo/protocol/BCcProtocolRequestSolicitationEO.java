package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolFinancingTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolRequestSolicitationEO}
 * </p>
 * <p>
 * Description: The protocol request solicitation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.12.2020 21:55:00
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME)
public class BCcProtocolRequestSolicitationEO extends BCcProtocolRequestEO {

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO protocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.COUNTRY_ISO2_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.COUNTRY_ISO2_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.COUNTRY_ISO2_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.COUNTRY_ISO2_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.COUNTRY_ISO2_CODE_LENGTH)
	private String countryIso2Code;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PSA_BRAND_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PSA_BRAND_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PSA_BRAND_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PSA_BRAND_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PSA_BRAND_CODE_LENGTH)
	private String psaBrandCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CURRENCY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CURRENCY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CURRENCY_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CURRENCY_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CURRENCY_NAME_LENGTH)
	private String currencyName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_MODE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_MODE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_MODE_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_MODE_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_MODE_NAME_LENGTH)
	private String financingModeName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.IS_STELLANTIS_FINANCING_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.IS_STELLANTIS_FINANCING_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.IS_STELLANTIS_FINANCING_NULLABLE)
	private boolean stellantisFinancing;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_TYPE_NULLABLE)
	@Type(type = BCcProtocolFinancingTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.FINANCING_TYPE_NULLABLE)
	private BCnProtocolFinancingType solicitationProtocolFinancingType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROMO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROMO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROMO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROMO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.PROMO_CODE_LENGTH)
	private String promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ORIGINAL_CAR_POOL_TOTAL_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ORIGINAL_CAR_POOL_TOTAL_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ORIGINAL_CAR_POOL_TOTAL_COUNT_NULLABLE)
	private Integer originalCarPoolTotalCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CAR_POOL_TOTAL_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CAR_POOL_TOTAL_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.CAR_POOL_TOTAL_COUNT_NULLABLE)
	private Integer carPoolTotalCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ORIGINAL_OTHER_CAR_MODELS_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ORIGINAL_OTHER_CAR_MODELS_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.ORIGINAL_OTHER_CAR_MODELS_COUNT_NULLABLE)
	private Integer originalOtherCarModelsCount;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.OTHER_CAR_MODELS_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.OTHER_CAR_MODELS_COUNT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_REQUEST_SOLICITATION_ENTITY.OTHER_CAR_MODELS_COUNT_NULLABLE)
	private Integer otherCarModelsCount;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_REQUEST_SOLICITATION_SCORING_KPI_VALUE_EO.PROTOCOL_REQUEST_SOLICITATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolRequestSolicitationScoringKpiValueEO> protocolRequestSolicitationScoringKpiValueCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolRequestSolicitationEO}
	 */
	public BCcProtocolRequestSolicitationEO() {
		super();
	}

	/**
	 * @return protocol solicitation
	 */
	public BCcProtocolSolicitationEO getProtocolSolicitation() {
		return protocolSolicitation;
	}

	/**
	 * @param aProtocolSolicitation protocol solicitation
	 */
	public void setProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitation) {
		protocolSolicitation = aProtocolSolicitation;
	}

	/**
	 * @return the countryIso2Code
	 */
	public String getCountryIso2Code() {
		return countryIso2Code;
	}

	/**
	 * @param aCountryIso2Code the countryIso2Code
	 */
	public void setCountryIso2Code(String aCountryIso2Code) {
		countryIso2Code = aCountryIso2Code;
	}

	/**
	 * @return the psaBrandCode
	 */
	public String getPsaBrandCode() {
		return psaBrandCode;
	}

	/**
	 * @param aPsaBrandCode the psaBrandCode
	 */
	public void setPsaBrandCode(String aPsaBrandCode) {
		psaBrandCode = aPsaBrandCode;
	}

	/**
	 * @return the currencyName
	 */
	public String getCurrencyName() {
		return currencyName;
	}

	/**
	 * @param aCurrencyName the currencyName
	 */
	public void setCurrencyName(String aCurrencyName) {
		currencyName = aCurrencyName;
	}

	/**
	 * @return the financingModeName
	 */
	public String getFinancingModeName() {
		return financingModeName;
	}

	/**
	 * @param aFinancingModeName the financingModeName
	 */
	public void setFinancingModeName(String aFinancingModeName) {
		financingModeName = aFinancingModeName;
	}

	/**
	 * @return the stellantisFinancing
	 */
	public boolean isStellantisFinancing() {
		return stellantisFinancing;
	}

	/**
	 * @param aStellantisFinancing the psaFinancing
	 */
	public void setStellantisFinancing(boolean aStellantisFinancing) {
		stellantisFinancing = aStellantisFinancing;
	}

	/**
	 * @return the protocol financing type
	 */
	public BCnProtocolFinancingType getSolicitationProtocolFinancingType() {
		return solicitationProtocolFinancingType;
	}

	/**
	 * @param aProtocolFinancingType the protocol financing type
	 */
	public void setSolicitationProtocolFinancingType(BCnProtocolFinancingType aProtocolFinancingType) {
		solicitationProtocolFinancingType = aProtocolFinancingType;
	}

	/**
	 * @return the promoCode
	 */
	public String getPromoCode() {
		return promoCode;
	}

	/**
	 * @param aPromoCode the promoCode
	 */
	public void setPromoCode(String aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * @return the originalCarPoolTotalCount
	 */
	public Integer getOriginalCarPoolTotalCount() {
		return originalCarPoolTotalCount;
	}

	/**
	 * @param aOriginalCarPoolTotalCount the originalCarPoolTotalCount
	 */
	public void setOriginalCarPoolTotalCount(Integer aOriginalCarPoolTotalCount) {
		originalCarPoolTotalCount = aOriginalCarPoolTotalCount;
	}

	/**
	 * @return the carPoolTotalCount
	 */
	public Integer getCarPoolTotalCount() {
		return carPoolTotalCount;
	}

	/**
	 * @param aCarPoolTotalCount the carPoolTotalCount
	 */
	public void setCarPoolTotalCount(Integer aCarPoolTotalCount) {
		carPoolTotalCount = aCarPoolTotalCount;
	}

	/**
	 * @return the originalOtherCarModelsCount
	 */
	public Integer getOriginalOtherCarModelsCount() {
		return originalOtherCarModelsCount;
	}

	/**
	 * @param aOriginalOtherCarModelsCount the originalOtherCarModelsCount
	 */
	public void setOriginalOtherCarModelsCount(Integer aOriginalOtherCarModelsCount) {
		originalOtherCarModelsCount = aOriginalOtherCarModelsCount;
	}

	/**
	 * @return the otherCarModelsCount
	 */
	public Integer getOtherCarModelsCount() {
		return otherCarModelsCount;
	}

	/**
	 * @param aOtherCarModelsCount the otherCarModelsCount
	 */
	public void setOtherCarModelsCount(Integer aOtherCarModelsCount) {
		otherCarModelsCount = aOtherCarModelsCount;
	}

	/**
	 * @return protocol request solicitation scoring kpi value
	 */
	public Collection<BCcProtocolRequestSolicitationScoringKpiValueEO> getProtocolRequestSolicitationScoringKpiValueCollection() {
		return protocolRequestSolicitationScoringKpiValueCollection;
	}
}
