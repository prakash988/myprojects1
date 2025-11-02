package com.bcpraha.prj.psafs.dal.eo.resource;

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
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLocalizedValueEO}
 * </p>
 * <p>
 * Description: Localized value EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 10:28
 */
@Entity
@Table(name = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.SEQUENCE_NAME)
})
public class BCcLocalizedValueEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALIZED_VALUE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALIZED_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALIZED_VALUE_ID_NULLABLE, unique = true)
	private BCcDataId localizedValueId;

	@Nullable(BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.LOCALE_ID_NULLABLE)
	private BCcLocaleEO locale;

	@Nullable(BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.RESOURCE_KEY_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.RESOURCE_KEY_ID_NULLABLE)
	private BCcResourceKeyEO resourceKey;

	@Nullable(BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.VALUE_FIELD_NAME, nullable = BCcgMetadata.DRE_LOCALIZED_VALUE_ENTITY.VALUE_NULLABLE)
	private String value;

	/**
	 * {@link BCcLocalizedValueEO}
	 */
	public BCcLocalizedValueEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getLocalizedValueId();
	}

	/**
	 * Gets localized value id.
	 *
	 * @return the localized value id
	 */
	public BCcDataId getLocalizedValueId() {
		return localizedValueId;
	}

	/**
	 * Gets locale.
	 *
	 * @return the locale
	 */
	public BCcLocaleEO getLocale() {
		return locale;
	}

	/**
	 * Sets locale.
	 *
	 * @param aLocale the locale
	 */
	public void setLocale(BCcLocaleEO aLocale) {
		locale = aLocale;
	}

	/**
	 * Gets resource key.
	 *
	 * @return the resource key
	 */
	public BCcResourceKeyEO getResourceKey() {
		return resourceKey;
	}

	/**
	 * Sets resource key.
	 *
	 * @param aResourceKey the resource key
	 */
	public void setResourceKey(BCcResourceKeyEO aResourceKey) {
		resourceKey = aResourceKey;
	}

	/**
	 * Gets value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * Sets value.
	 *
	 * @param aValue the value
	 */
	public void setValue(String aValue) {
		value = aValue;
	}
}
