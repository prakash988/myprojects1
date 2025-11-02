package com.bcpraha.prj.sdsc.dal.eo.community.forum;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcForumEO}
 * </p>
 * <p>
 * Description: Forum EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 14. 10. 2016 15:24:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_FORUM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_FORUM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_FORUM_ENTITY.SEQUENCE_NAME)
})
public class BCcForumEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_FORUM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_ID_NULLABLE, unique = true)
	private BCcDataId forumId;

	@Nullable(BCcgMetadata.DCM_FORUM_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_FORUM_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_FORUM_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.DCM_FORUM_ENTITY.FORUM_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_NAME_NULLABLE, length = BCcgMetadata.DCM_FORUM_ENTITY.FORUM_NAME_LENGTH)
	private String forumName;

	@Nullable(BCcgMetadata.DCM_FORUM_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DCM_FORUM_ENTITY.VISIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Nullable(BCcgMetadata.DCM_FORUM_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCM_FORUM_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCM_FORUM_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.FORUM_CATEGORY_EO.FORUM, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcForumCategoryEO> forumCategoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcForumEO}
	 */
	public BCcForumEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getForumId();
	}

	/**
	 * @return the forumId
	 */
	public BCcDataId getForumId() {
		return forumId;
	}

	/**
	 * @return the department
	 */
	@Override
	public BCcDepartmentEO getDepartment() {
		return department;
	}

	/**
	 * @param aDepartment the department
	 */
	public void setDepartment(BCcDepartmentEO aDepartment) {
		department = aDepartment;
	}

	/**
	 * @return the forumName
	 */
	public String getForumName() {
		return forumName;
	}

	/**
	 * @param aForumName the forumName to set
	 */
	public void setForumName(String aForumName) {
		forumName = aForumName;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @param aVisible the visible to set
	 */
	public void setVisible(boolean aVisible) {
		visible = aVisible;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the forumCategoryCollection
	 */
	public Collection<BCcForumCategoryEO> getForumCategoryCollection() {
		return forumCategoryCollection;
	}

}
