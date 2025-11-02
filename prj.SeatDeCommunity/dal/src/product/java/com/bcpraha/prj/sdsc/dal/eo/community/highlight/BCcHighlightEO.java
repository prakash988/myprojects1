package com.bcpraha.prj.sdsc.dal.eo.community.highlight;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdsc.dal.eo.community.article.BCcArticleEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcHighlightEO}
 * </p>
 * <p>
 * Description: Member EO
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
 * @date 14. 10. 2016 14:38:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SEQUENCE_NAME)
})
public class BCcHighlightEO extends BCcCommonPersistentEO implements BCiSortableEO, BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.COMMUNITY_HIGHLIGHT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.COMMUNITY_HIGHLIGHT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.COMMUNITY_HIGHLIGHT_ID_NULLABLE, unique = true)
	private BCcDataId highlightId;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ARTICLE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ARTICLE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ARTICLE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ARTICLE_ID_NULLABLE)
	private BCcArticleEO article;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_NULLABLE)
	@Size(max = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_LENGTH)
	@Column(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_NULLABLE, length = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.LINK_URL_LENGTH)
	private String linkUrl;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_COMMUNITY_HIGHLIGHT_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcHighlightEO}
	 */
	public BCcHighlightEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getHighlightId();
	}

	/**
	 * @return the highlightId
	 */
	public BCcDataId getHighlightId() {
		return highlightId;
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
	 * @return the article
	 */
	public BCcArticleEO getArticle() {
		return article;
	}

	/**
	 * @param aArticle the article
	 */
	public void setArticle(BCcArticleEO aArticle) {
		article = aArticle;
	}

	/**
	 * @return the image
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * @param aImage the image
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
	}

	/**
	 * @return the linkUrl
	 */
	public String getLinkUrl() {
		return linkUrl;
	}

	/**
	 * @param aLinkUrl the linkUrl
	 */
	public void setLinkUrl(String aLinkUrl) {
		linkUrl = aLinkUrl;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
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

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
