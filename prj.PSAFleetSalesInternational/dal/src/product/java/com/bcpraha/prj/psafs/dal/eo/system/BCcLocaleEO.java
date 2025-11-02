package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLocaleEO}
 * </p>
 * <p>
 * Description: Locale EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 10:26
 */
@Entity
@Table(name = BCcgMetadata.LSY_LOCALE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_LOCALE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_LOCALE_ENTITY.SEQUENCE_NAME)
})
public class BCcLocaleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_LOCALE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_LOCALE_ENTITY.LOCALE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_LOCALE_ENTITY.LOCALE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_LOCALE_ENTITY.LOCALE_ID_NULLABLE, unique = true)
	private BCcDataId localeId;

	@Nullable(BCcgMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_LOCALE_ENTITY.LANGUAGE_ID_NULLABLE)
	private BCcLanguageEO language;

	@Nullable(BCcgMetadata.LSY_LOCALE_ENTITY.COUNTRY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_LOCALE_ENTITY.COUNTRY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_LOCALE_ENTITY.COUNTRY_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_LOCALE_ENTITY.COUNTRY_ID_NULLABLE)
	private BCcCountryEO country;

	@Nullable(BCcgMetadata.LSY_LOCALE_ENTITY.VARIANT_NULLABLE)
	@Size(max = BCcgMetadata.LSY_LOCALE_ENTITY.VARIANT_LENGTH)
	@Column(name = BCcgMetadata.LSY_LOCALE_ENTITY.VARIANT_FIELD_NAME, nullable = BCcgMetadata.LSY_LOCALE_ENTITY.VARIANT_NULLABLE, length = BCcgMetadata.LSY_LOCALE_ENTITY.VARIANT_LENGTH)
	private String variant;

	@Override
	protected Object getBusinessKey() {
		return getLocaleId();
	}

	/**
	 * Gets locale id.
	 *
	 * @return the locale id
	 */
	public BCcDataId getLocaleId() {
		return localeId;
	}

	/**
	 * Gets language.
	 *
	 * @return the language
	 */
	public BCcLanguageEO getLanguage() {
		return language;
	}

	/**
	 * Sets language.
	 *
	 * @param aLanguage the language
	 */
	public void setLanguage(BCcLanguageEO aLanguage) {
		language = aLanguage;
	}

	/**
	 * Gets country.
	 *
	 * @return the country
	 */
	public BCcCountryEO getCountry() {
		return country;
	}

	/**
	 * Sets country.
	 *
	 * @param aCountry the country
	 */
	public void setCountry(BCcCountryEO aCountry) {
		country = aCountry;
	}

	/**
	 * Gets variant.
	 *
	 * @return the variant
	 */
	public String getVariant() {
		return variant;
	}

	/**
	 * Sets variant.
	 *
	 * @param aVariant the variant
	 */
	public void setVariant(String aVariant) {
		variant = aVariant;
	}
}
