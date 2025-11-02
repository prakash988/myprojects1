package com.bcpraha.prj.sdsc.dal.eo.community.highlight;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcHighlightForGridEO}
 * </p>
 * <p>
 * Description: The highlight for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.2.2019 21:28:58
 */
@Entity
@Table(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcHighlightForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.COMMUNITY_HIGHLIGHT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.COMMUNITY_HIGHLIGHT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId highlightId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.DEPARTMENT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId departmentId;

	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.TITLE_FIELD_NAME, insertable = false, updatable = false)
	private String title;

	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.TEXT_FIELD_NAME, insertable = false, updatable = false)
	private String text;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_IMAGE_ENTITY.IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.IMAGE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId imageId;

	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.LINK_URL_FIELD_NAME, insertable = false, updatable = false)
	private String linkUrl;

	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.SORT_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private Integer sortOrder;

	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_COMMUNITY_HIGHLIGHT_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	/**
	 * Construct {@link BCcHighlightForGridEO}
	 */
	public BCcHighlightForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return highlightId;
	}

	/**
	 * @return the highlightId
	 */
	public BCcDataId getHighlightId() {
		return highlightId;
	}

	/**
	 * @return the departmentId
	 */
	public BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @return the imageId
	 */
	public BCcDataId getImageId() {
		return imageId;
	}

	/**
	 * @return the linkUrl
	 */
	public String getLinkUrl() {
		return linkUrl;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}
}
