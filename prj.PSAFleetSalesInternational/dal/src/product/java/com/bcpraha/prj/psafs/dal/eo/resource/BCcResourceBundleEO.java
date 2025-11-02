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
 * Title: {@link BCcResourceBundleEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 10:27
 */
@Entity
@Table(name = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.SEQUENCE_NAME)
})
public class BCcResourceBundleEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_ID_NULLABLE, unique = true)
	private BCcDataId resourceBundleId;

	@Nullable(BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_CODE_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_CODE_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_CODE_LENGTH)
	private String resourceBundleCode;

	@Nullable(BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_NAME_LENGTH)
	@Column(name = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_NAME_FIELD_NAME, nullable = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_NAME_NULLABLE, length = BCcgMetadata.DRE_RESOURCE_BUNDLE_ENTITY.RESOURCE_BUNDLE_NAME_LENGTH)
	private String resourceBundleName;

	@OneToMany(mappedBy = BCcgEntityMetadata.RESOURCE_KEY_EO.RESOURCE_BUNDLE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcResourceKeyEO> resourceKeyCollection = new ArrayList<>();

	/**
	 * {@link BCcResourceBundleEO}
	 */
	public BCcResourceBundleEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getResourceBundleId();
	}

	/**
	 * Gets resource bundle id.
	 *
	 * @return the resource bundle id
	 */
	public BCcDataId getResourceBundleId() {
		return resourceBundleId;
	}

	/**
	 * Gets resource bundle code.
	 *
	 * @return the resource bundle code
	 */
	public String getResourceBundleCode() {
		return resourceBundleCode;
	}

	/**
	 * Sets resource bundle code.
	 *
	 * @param aResourceBundleCode the resource bundle code
	 */
	public void setResourceBundleCode(String aResourceBundleCode) {
		resourceBundleCode = aResourceBundleCode;
	}

	/**
	 * Gets resource bundle name.
	 *
	 * @return the resource bundle name
	 */
	public String getResourceBundleName() {
		return resourceBundleName;
	}

	/**
	 * Sets resource bundle name.
	 *
	 * @param aResourceBundleName the resource bundle name
	 */
	public void setResourceBundleName(String aResourceBundleName) {
		resourceBundleName = aResourceBundleName;
	}

	/**
	 * Gets resource key collection.
	 *
	 * @return the resource key collection
	 */
	public Collection<BCcResourceKeyEO> getResourceKeyCollection() {
		return resourceKeyCollection;
	}
}
