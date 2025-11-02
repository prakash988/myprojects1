package com.bcpraha.prj.psafs.dal.eo.resource;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcResourceKeyEO}
 * </p>
 * <p>
 * Description: Resource key EO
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
@Table(name = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.SEQUENCE_NAME)
})
public class BCcResourceKeyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_ID_NULLABLE, unique = true)
	private BCcDataId resourceKeyId;

	@Nullable(BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_BUNDLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_BUNDLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_BUNDLE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_BUNDLE_ID_NULLABLE)
	private BCcResourceBundleEO resourceBundle;

	@Nullable(BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_CODE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_CODE_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_CODE_LENGTH)
	private String resourceKeyCode;

	@Nullable(BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_NAME_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_NAME_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_KEY_ENTITY.RESOURCE_KEY_NAME_LENGTH)
	private String resourceKeyName;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOCALIZED_VALUE_EO.RESOURCE_KEY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcLocalizedValueEO> localizedValueCollection = new ArrayList<>();

	/**
	 * {@link BCcResourceKeyEO}
	 */
	public BCcResourceKeyEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getResourceKeyId();
	}

	/**
	 * Gets resource key id.
	 *
	 * @return the resource key id
	 */
	public BCcDataId getResourceKeyId() {
		return resourceKeyId;
	}

	/**
	 * Gets resource bundle.
	 *
	 * @return the resource bundle
	 */
	public BCcResourceBundleEO getResourceBundle() {
		return resourceBundle;
	}

	/**
	 * Sets resource bundle.
	 *
	 * @param aResourceBundle the resource bundle
	 */
	public void setResourceBundle(BCcResourceBundleEO aResourceBundle) {
		resourceBundle = aResourceBundle;
	}

	/**
	 * Gets resource key code.
	 *
	 * @return the resource key code
	 */
	public String getResourceKeyCode() {
		return resourceKeyCode;
	}

	/**
	 * Sets resource key code.
	 *
	 * @param aResourceKeyCode the resource key code
	 */
	public void setResourceKeyCode(String aResourceKeyCode) {
		resourceKeyCode = aResourceKeyCode;
	}

	/**
	 * Gets resource key name.
	 *
	 * @return the resource key name
	 */
	public String getResourceKeyName() {
		return resourceKeyName;
	}

	/**
	 * Sets resource key name.
	 *
	 * @param aResourceKeyName the resource key name
	 */
	public void setResourceKeyName(String aResourceKeyName) {
		resourceKeyName = aResourceKeyName;
	}

	/**
	 * Gets localized value collection.
	 *
	 * @return the localized value collection
	 */
	public Collection<BCcLocalizedValueEO> getLocalizedValueCollection() {
		return localizedValueCollection;
	}

}
