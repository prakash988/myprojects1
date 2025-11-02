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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalCapReferenceEO}
 * </p>
 * <p>
 * Description: External CAP reference EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 01.02.2022 23:30
 */
@Entity
@Table(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalCapReferenceEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO, BCiExternalCarModelData {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.EXTERNAL_CAP_REFERENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.EXTERNAL_CAP_REFERENCE_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.EXTERNAL_CAP_REFERENCE_ID_NULLABLE, unique = true)
	private BCcDataId externalCapReferenceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_IDENT_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_IDENT_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_IDENT_LENGTH)
	private String capIdent;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_CODE_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_CODE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_CODE_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAP_CODE_LENGTH)
	private String capCode;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAR_MODEL_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAR_MODEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAR_MODEL_DESCRIPTION_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.CAR_MODEL_DESCRIPTION_LENGTH)
	private String capModelDescription;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MANUFACTURER_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MANUFACTURER_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MANUFACTURER_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MANUFACTURER_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.MANUFACTURER_LENGTH)
	private String manufacturer;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.DERIVATE_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.DERIVATE_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.DERIVATE_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.DERIVATE_DESCRIPTION_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.DERIVATE_DESCRIPTION_LENGTH)
	private String derivativeDescription;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.LATEST_CAR_MODEL_YEAR_NULLABLE)
	@Size(max = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.LATEST_CAR_MODEL_YEAR_LENGTH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.LATEST_CAR_MODEL_YEAR_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.LATEST_CAR_MODEL_YEAR_NULLABLE, length = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.LATEST_CAR_MODEL_YEAR_LENGTH)
	private String latestCarModelYear;

	@Nullable(BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.IMPORT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.IMPORT_DATE_FIELD_NAME, nullable = BCcgMetadata.ECA_EXTERNAL_CAP_REFERENCE_ENTITY.IMPORT_DATE_NULLABLE)
	private Date importDate;

	/**
	 * Constructs {@link BCcExternalCapReferenceEO}
	 */
	public BCcExternalCapReferenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalCapReferenceId();
	}

	/**
	 * @return the externalCarModelOptionCategoryId
	 */
	public BCcDataId getExternalCapReferenceId() {
		return externalCapReferenceId;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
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
	 * @return the capIdent
	 */
	public String getCapIdent() {
		return capIdent;
	}

	/**
	 * @param aCapIdent the capIdent
	 */
	public void setCapIdent(String aCapIdent) {
		capIdent = aCapIdent;
	}

	/**
	 * @return the capCode
	 */
	public String getCapCode() {
		return capCode;
	}

	/**
	 * @param aCapCode the capCode
	 */
	public void setCapCode(String aCapCode) {
		capCode = aCapCode;
	}

	/**
	 * @return the capModelDescription
	 */
	public String getCapModelDescription() {
		return capModelDescription;
	}

	/**
	 * @param aCapModelDescription the capModelDescription
	 */
	public void setCapModelDescription(String aCapModelDescription) {
		capModelDescription = aCapModelDescription;
	}

	/**
	 * @return the manufacturer
	 */
	public String getManufacturer() {
		return manufacturer;
	}

	/**
	 * @param aManufacturer the manufacturer
	 */
	public void setManufacturer(String aManufacturer) {
		manufacturer = aManufacturer;
	}

	/**
	 * @return the derivativeDescription
	 */
	public String getDerivativeDescription() {
		return derivativeDescription;
	}

	/**
	 * @param aDerivativeDescription the derivativeDescription
	 */
	public void setDerivativeDescription(String aDerivativeDescription) {
		derivativeDescription = aDerivativeDescription;
	}

	/**
	 * @return the latestCarModelYear
	 */
	public String getLatestCarModelYear() {
		return latestCarModelYear;
	}

	/**
	 * @param aLatestCarModelYear the latestCarModelYear
	 */
	public void setLatestCarModelYear(String aLatestCarModelYear) {
		latestCarModelYear = aLatestCarModelYear;
	}

	/**
	 * @return the importDate
	 */
	public Date getImportDate() {
		return importDate;
	}

	/**
	 * @param aImportDate the importDate
	 */
	public void setImportDate(Date aImportDate) {
		importDate = aImportDate;
	}
}
