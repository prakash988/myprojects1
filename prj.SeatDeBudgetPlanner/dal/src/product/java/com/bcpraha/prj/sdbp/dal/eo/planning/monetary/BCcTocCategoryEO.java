package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTocCategoryEO}
 * </p>
 * <p>
 * Description: Toc Category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.09.2022 7:29
 */
@Entity
@Table(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcTocCategoryEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.TOC_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.TOC_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.TOC_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId tocCategoryId;

	@Nullable(BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_CODE_NULLABLE, length = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_CODE_LENGTH)
	private String categoryCode;

	@Nullable(BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_NAME_NULLABLE, length = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.CATEGORY_NAME_LENGTH)
	private String categoryName;

	@Nullable(BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.EXTERNAL_OKAPI_CATEGORY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.EXTERNAL_OKAPI_CATEGORY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.EXTERNAL_OKAPI_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.EXTERNAL_OKAPI_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.EXTERNAL_OKAPI_CATEGORY_NAME_LENGTH)
	private String externalOkapiCategoryName;

	@Nullable(BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Override
	protected Object getBusinessKey() {
		return getTocCategoryId();
	}

	/**
	 * Gets toc category id
	 *
	 * @return toc category id
	 */
	public BCcDataId getTocCategoryId() {
		return tocCategoryId;
	}

	/**
	 * @return the categoryCode
	 */
	public String getCategoryCode() {
		return categoryCode;
	}

	/**
	 * @param aCategoryCode the categoryCode
	 */
	public void setCategoryCode(String aCategoryCode) {
		categoryCode = aCategoryCode;
	}

	/**
	 * Gets category name
	 *
	 * @return category name
	 */
	public String getCategoryName() {
		return categoryName;
	}

	/**
	 * Sets category name
	 *
	 * @param aCategoryName category name
	 */
	public void setCategoryName(String aCategoryName) {
		categoryName = aCategoryName;
	}

	/**
	 * @return the externalOkapiCategoryName
	 */
	public String getExternalOkapiCategoryName() {
		return externalOkapiCategoryName;
	}

	/**
	 * @param aExternalOkapiCategoryName the externalOkapiCategoryName
	 */
	public void setExternalOkapiCategoryName(String aExternalOkapiCategoryName) {
		externalOkapiCategoryName = aExternalOkapiCategoryName;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}
}
