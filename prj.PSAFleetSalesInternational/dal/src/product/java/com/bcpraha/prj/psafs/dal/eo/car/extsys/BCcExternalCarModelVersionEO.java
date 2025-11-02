package com.bcpraha.prj.psafs.dal.eo.car.extsys;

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
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.car.BCcCarModelDefinitionTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCarModelVersionEO}
 * </p>
 * <p>
 * Description: External car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.06.2018 15:29
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCarModelVersionEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiExternalCarModelData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAR_MODEL_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId externalCarModelVersionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_DEFINITION_TYPE_NULLABLE)
	@Type(type = BCcCarModelDefinitionTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_DEFINITION_TYPE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_DEFINITION_TYPE_NULLABLE)
	private BCnCarModelDefinitionType carModelDefinitionType;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH)
	private String carModelVersionCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_LINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_LINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_LINE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_LINE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_LINE_CODE_LENGTH)
	private String carLineCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_BODY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_BODY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_BODY_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_BODY_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_BODY_CODE_LENGTH)
	private String carBodyCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_DESIGN_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_DESIGN_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_DESIGN_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_DESIGN_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_DESIGN_CODE_LENGTH)
	private String carDesignCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_ENGINE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_ENGINE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_ENGINE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_ENGINE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_ENGINE_CODE_LENGTH)
	private String carEngineCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_GEAR_BOX_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_GEAR_BOX_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_GEAR_BOX_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_GEAR_BOX_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_GEAR_BOX_CODE_LENGTH)
	private String carGearBoxCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_COUNTRY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_COUNTRY_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_COUNTRY_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_COUNTRY_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_COUNTRY_CODE_LENGTH)
	private String carCountryCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_CUSTOMER_SEGMENT_CODE_LENGTH)
	private String carCustomerSegmentCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_CODE_LENGTH)
	private String carModelYearCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_VERSION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_VERSION_CODE_LENGTH)
	private String carModelYearVersionCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_YEAR_NAME_LENGTH)
	private String carModelYearName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_UTILIZATION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_UTILIZATION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_UTILIZATION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_UTILIZATION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_UTILIZATION_CODE_LENGTH)
	private String carUtilizationCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_FUEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_FUEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_FUEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_FUEL_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_FUEL_CODE_LENGTH)
	private String carFuelCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_TAX_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_TAX_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_TAX_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_TAX_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_TAX_CODE_LENGTH)
	private String carTaxCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_CODE_LENGTH)
	private String commercialCarModelCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.COMMERCIAL_CAR_MODEL_VERSION_CODE_LENGTH)
	private String commercialCarModelVersionCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LOGISTIC_CAR_MODEL_VERSION_CODE_LENGTH)
	private String logisticCarModelVersionCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SERIE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SERIE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SERIE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SERIE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SERIE_CODE_LENGTH)
	private String carModelSerieCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SPECIAL_SERIE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SPECIAL_SERIE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SPECIAL_SERIE_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SPECIAL_SERIE_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_SPECIAL_SERIE_CODE_LENGTH)
	private String carModelSpecialSerieCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_NAME_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_NAME_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_NAME_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_NAME_LENGTH)
	private String carModelVersionName;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.STATE_NULLABLE)
	@Type(type = BCcCarModelAttributeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.STATE_NULLABLE)
	private BCnCarModelAttributeState state;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.IS_SIGNIFICANT_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.IS_SIGNIFICANT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.IS_SIGNIFICANT_NULLABLE)
	private boolean isSignificant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.INCOMPLETE_NULLABLE)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.INCOMPLETE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.INCOMPLETE_NULLABLE)
	private boolean incomplete;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_ID_NULLABLE)
	private BCcExternalCapReferenceEO externalCapReference;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_EFFECTIVE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_EFFECTIVE_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.EXTERNAL_CAP_REFERENCE_EFFECTIVE_DATE_NULLABLE)
	private Date externalCapReferenceEffectiveDate;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	@Override
	protected Object getBusinessKey() {
		return getExternalCarModelVersionId();
	}

	/**
	 * Gets externalCarModelVersionId
	 *
	 * @return value of externalCarModelVersionId
	 */
	public BCcDataId getExternalCarModelVersionId() {
		return externalCarModelVersionId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the carModelDefinitionType
	 */
	public BCnCarModelDefinitionType getCarModelDefinitionType() {
		return carModelDefinitionType;
	}

	/**
	 * @param aCarModelDefinitionType the carModelDefinitionType
	 */
	public void setCarModelDefinitionType(BCnCarModelDefinitionType aCarModelDefinitionType) {
		carModelDefinitionType = aCarModelDefinitionType;
	}

	/**
	 * Gets car model version code
	 *
	 * @return value of car model version code
	 */
	public String getCarModelVersionCode() {
		return carModelVersionCode;
	}

	/**
	 * Sets carModelVersionCode
	 *
	 * @param aCarModelVersionCode car model version code
	 */
	public void setCarModelVersionCode(String aCarModelVersionCode) {
		carModelVersionCode = aCarModelVersionCode;
	}

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets carLineCode
	 *
	 * @param aCarLineCode carLineCode
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	/**
	 * Gets carBodyCode
	 *
	 * @return value of carBodyCode
	 */
	public String getCarBodyCode() {
		return carBodyCode;
	}

	/**
	 * Sets carBodyCode
	 *
	 * @param aCarBodyCode carBodyCode
	 */
	public void setCarBodyCode(String aCarBodyCode) {
		carBodyCode = aCarBodyCode;
	}

	/**
	 * Gets carDesignCode
	 *
	 * @return value of carDesignCode
	 */
	public String getCarDesignCode() {
		return carDesignCode;
	}

	/**
	 * Sets carDesignCode
	 *
	 * @param aCarDesignCode carDesignCode
	 */
	public void setCarDesignCode(String aCarDesignCode) {
		carDesignCode = aCarDesignCode;
	}

	/**
	 * Gets carEngineCode
	 *
	 * @return value of carEngineCode
	 */
	public String getCarEngineCode() {
		return carEngineCode;
	}

	/**
	 * Sets carEngineCode
	 *
	 * @param aCarEngineCode carEngineCode
	 */
	public void setCarEngineCode(String aCarEngineCode) {
		carEngineCode = aCarEngineCode;
	}

	/**
	 * Gets carGearBoxCode
	 *
	 * @return value of carGearBoxCode
	 */
	public String getCarGearBoxCode() {
		return carGearBoxCode;
	}

	/**
	 * Sets carGearBoxCode
	 *
	 * @param aCarGearBoxCode carGearBoxCode
	 */
	public void setCarGearBoxCode(String aCarGearBoxCode) {
		carGearBoxCode = aCarGearBoxCode;
	}

	/**
	 * Gets carCountryCode
	 *
	 * @return value of carCountryCode
	 */
	public String getCarCountryCode() {
		return carCountryCode;
	}

	/**
	 * Sets carCountryCode
	 *
	 * @param aCarCountryCode carCountryCode
	 */
	public void setCarCountryCode(String aCarCountryCode) {
		carCountryCode = aCarCountryCode;
	}

	/**
	 * Gets carCustomerSegmentCode
	 *
	 * @return value of carCustomerSegmentCode
	 */
	public String getCarCustomerSegmentCode() {
		return carCustomerSegmentCode;
	}

	/**
	 * Sets carCustomerSegmentCode
	 *
	 * @param aCarCustomerSegmentCode carCustomerSegmentCode
	 */
	public void setCarCustomerSegmentCode(String aCarCustomerSegmentCode) {
		carCustomerSegmentCode = aCarCustomerSegmentCode;
	}

	/**
	 * Gets carModelYearCode
	 *
	 * @return value of carModelYearCode
	 */
	public String getCarModelYearCode() {
		return carModelYearCode;
	}

	/**
	 * Sets carModelYearCode
	 *
	 * @param aCarModelYearCode carModelYearCode
	 */
	public void setCarModelYearCode(String aCarModelYearCode) {
		carModelYearCode = aCarModelYearCode;
	}

	/**
	 * Gets carModelYearVersionCode
	 *
	 * @return value of carModelYearVersionCode
	 */
	public String getCarModelYearVersionCode() {
		return carModelYearVersionCode;
	}

	/**
	 * Sets carModelYearVersionCode
	 *
	 * @param aCarModelYearVersionCode carModelYearVersionCode
	 */
	public void setCarModelYearVersionCode(String aCarModelYearVersionCode) {
		carModelYearVersionCode = aCarModelYearVersionCode;
	}

	/**
	 * Gets carModelYearName
	 *
	 * @return value of carModelYearName
	 */
	public String getCarModelYearName() {
		return carModelYearName;
	}

	/**
	 * Sets carModelYearName
	 *
	 * @param aCarModelYearName carModelYearName
	 */
	public void setCarModelYearName(String aCarModelYearName) {
		carModelYearName = aCarModelYearName;
	}

	/**
	 * Gets carUtilizationCode
	 *
	 * @return value of carUtilizationCode
	 */
	public String getCarUtilizationCode() {
		return carUtilizationCode;
	}

	/**
	 * Sets carUtilizationCode
	 *
	 * @param aCarUtilizationCode carUtilizationCode
	 */
	public void setCarUtilizationCode(String aCarUtilizationCode) {
		carUtilizationCode = aCarUtilizationCode;
	}

	/**
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	public String getCarFuelCode() {
		return carFuelCode;
	}

	/**
	 * Sets carFuelCode
	 *
	 * @param aCarFuelCode carFuelCode
	 */
	public void setCarFuelCode(String aCarFuelCode) {
		carFuelCode = aCarFuelCode;
	}

	/**
	 * Gets carTaxCode
	 *
	 * @return value of carTaxCode
	 */
	public String getCarTaxCode() {
		return carTaxCode;
	}

	/**
	 * Sets carTaxCode
	 *
	 * @param aCarTaxCode carTaxCode
	 */
	public void setCarTaxCode(String aCarTaxCode) {
		carTaxCode = aCarTaxCode;
	}

	/**
	 * @return commercial car model code
	 */
	public String getCommercialCarModelCode() {
		return commercialCarModelCode;
	}

	/**
	 * @param aCommercialCarModelCode commercial car model code
	 */
	public void setCommercialCarModelCode(String aCommercialCarModelCode) {
		commercialCarModelCode = aCommercialCarModelCode;
	}

	/**
	 * @return commercial car model version code
	 */
	public String getCommercialCarModelVersionCode() {
		return commercialCarModelVersionCode;
	}

	/**
	 * @param aCommercialCarModelVersionCode commercial car model version code
	 */
	public void setCommercialCarModelVersionCode(String aCommercialCarModelVersionCode) {
		commercialCarModelVersionCode = aCommercialCarModelVersionCode;
	}

	/**
	 * @return logistic car model version code
	 */
	public String getLogisticCarModelVersionCode() {
		return logisticCarModelVersionCode;
	}

	/**
	 * @param aLogisticCarModelVersionCode logistic car model version code
	 */
	public void setLogisticCarModelVersionCode(String aLogisticCarModelVersionCode) {
		logisticCarModelVersionCode = aLogisticCarModelVersionCode;
	}

	/**
	 * @return car model serie code
	 */
	public String getCarModelSerieCode() {
		return carModelSerieCode;
	}

	/**
	 * F
	 *
	 * @param aCarModelSerieCode car model serie code
	 */
	public void setCarModelSerieCode(String aCarModelSerieCode) {
		carModelSerieCode = aCarModelSerieCode;
	}

	/**
	 * @return car model serie code
	 */
	public String getCarModelSpecialSerieCode() {
		return carModelSpecialSerieCode;
	}

	/**
	 * @param aCarModelSpecialSerieCode car model special serie code
	 */
	public void setCarModelSpecialSerieCode(String aCarModelSpecialSerieCode) {
		carModelSpecialSerieCode = aCarModelSpecialSerieCode;
	}

	/**
	 * Gets carModelVersionName
	 *
	 * @return value of carModelVersionName
	 */
	public String getCarModelVersionName() {
		return carModelVersionName;
	}

	/**
	 * Sets carModelVersionName
	 *
	 * @param aCarModelVersionName carModelVersionName
	 */
	public void setCarModelVersionName(String aCarModelVersionName) {
		carModelVersionName = aCarModelVersionName;
	}

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * @return the significant flag
	 */
	public boolean isSignificant() {
		return isSignificant;
	}

	/**
	 * @param aSignificant the significant flag
	 */
	public void setSignificant(boolean aSignificant) {
		isSignificant = aSignificant;
	}

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sortOrder
	 *
	 * @param aSortOrder sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * Gets importDate
	 *
	 * @return value of importDate
	 */
	public Date getImportDate() {
		return importDate;
	}

	/**
	 * Sets import date
	 *
	 * @param aImportDate importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}

	/**
	 * @return the incomplete
	 */
	public boolean isIncomplete() {
		return incomplete;
	}

	/**
	 * @param aIncomplete the incomplete
	 */
	public void setIncomplete(boolean aIncomplete) {
		incomplete = aIncomplete;
	}

	/**
	 * @return the externalCapReference
	 */
	public BCcExternalCapReferenceEO getExternalCapReference() {
		return externalCapReference;
	}

	/**
	 * @param aExternalCapReference the externalCapReference
	 */
	public void setExternalCapReference(BCcExternalCapReferenceEO aExternalCapReference) {
		externalCapReference = aExternalCapReference;
	}

	/**
	 * @return the externalCapReferenceEffectiveDate
	 */
	public Date getExternalCapReferenceEffectiveDate() {
		return externalCapReferenceEffectiveDate;
	}

	/**
	 * @param aExternalCapReferenceEffectiveDate the externalCapReferenceEffectiveDate
	 */
	public void setExternalCapReferenceEffectiveDate(Date aExternalCapReferenceEffectiveDate) {
		externalCapReferenceEffectiveDate = aExternalCapReferenceEffectiveDate;
	}

	/**
	 * @return the lastExternalSystemLog
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * @param aLastExternalSystemLog the lastExternalSystemLog
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
