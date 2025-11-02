package com.bcpraha.prj.sdsc.dal.eo.community.gallery;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import org.hibernate.search.annotations.Analyzer;
import org.hibernate.search.annotations.Field;
import org.hibernate.search.annotations.FieldBridge;
import org.hibernate.search.annotations.Indexed;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.search.BCcCommonDataIdFieldBridge;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCiDepartmentDependentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryEO}
 * </p>
 * <p>
 * Description: Gallery EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 9:54
 */
@Entity
@Table(name = BCcgMetadata.DCM_GALLERY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_GALLERY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_GALLERY_ENTITY.SEQUENCE_NAME)
})
@Indexed
public class BCcGalleryEO extends BCcCommonPersistentEO implements BCiDepartmentDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_GALLERY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_ID_NULLABLE, unique = true)
	@FieldBridge(impl = BCcCommonDataIdFieldBridge.class)
	private BCcDataId galleryId;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.DEPARTMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_ENTITY.DEPARTMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_ENTITY.DEPARTMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.DEPARTMENT_ID_NULLABLE)
	private BCcDepartmentEO department;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_NULLABLE, length = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_NAME_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String galleryName;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_NULLABLE, length = BCcgMetadata.DCM_GALLERY_ENTITY.GALLERY_DESCRIPTION_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String galleryDescription;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_ENTITY.THUMBNAIL_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	private BCcImageEO thumbnailImage;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.VISIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_GALLERY_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_GALLERY_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_EO.GALLERY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryMediaEO> galleryMediaCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_ACTIVITY_EO.GALLERY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryActivityEO> galleryActivityCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_SETTING_EO.GALLERY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGallerySettingEO> gallerySettingCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_KEYWORD_EO.GALLERY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryKeywordEO> galleryKeywordCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcGalleryEO}
	 */
	public BCcGalleryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getGalleryId();
	}

	/**
	 * @return galleryId
	 */
	public BCcDataId getGalleryId() {
		return galleryId;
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
	 * Gets galleryName
	 *
	 * @return galleryName
	 */
	public String getGalleryName() {
		return galleryName;
	}

	/**
	 * Sets galleryName
	 *
	 * @param aGalleryName galleryName
	 */
	public void setGalleryName(String aGalleryName) {
		galleryName = aGalleryName;
	}

	/**
	 * Gets galleryDescription
	 *
	 * @return galleryDescription
	 */
	public String getGalleryDescription() {
		return galleryDescription;
	}

	/**
	 * Sets galleryDescription
	 *
	 * @param aGalleryDescription galleryDescription
	 */
	public void setGalleryDescription(String aGalleryDescription) {
		galleryDescription = aGalleryDescription;
	}

	/**
	 * Gets thumbnailImage
	 *
	 * @return thumbnailImage
	 */
	public BCcImageEO getThumbnailImage() {
		return thumbnailImage;
	}

	/**
	 * Sets thumbnailImage
	 *
	 * @param aThumbnailImage thumbnailImage
	 */
	public void setThumbnailImage(BCcImageEO aThumbnailImage) {
		thumbnailImage = aThumbnailImage;
	}

	/**
	 * Gets active
	 *
	 * @return active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets active
	 *
	 * @param aActive active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets visible
	 *
	 * @return visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * Sets visible
	 *
	 * @param aVisible visible
	 */
	public void setVisible(boolean aVisible) {
		visible = aVisible;
	}

	/**
	 * Gets sortOrder
	 *
	 * @return sortOrder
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
	 * Gets member
	 *
	 * @return member
	 */
	public BCcMemberEO getMember() {
		return member;
	}

	/**
	 * Sets member
	 *
	 * @param aMember member
	 */
	public void setMember(BCcMemberEO aMember) {
		member = aMember;
	}

	/**
	 * Gets createdAt
	 *
	 * @return createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets createdAt
	 *
	 * @param aCreatedAt createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets galleryMediaCollection
	 *
	 * @return galleryMediaCollection
	 */
	public Collection<BCcGalleryMediaEO> getGalleryMediaCollection() {
		return galleryMediaCollection;
	}

	/**
	 * Gets galleryActivityCollection
	 *
	 * @return galleryActivityCollection
	 */
	public Collection<BCcGalleryActivityEO> getGalleryActivityCollection() {
		return galleryActivityCollection;
	}

	/**
	 * Gets gallerySettingCollection
	 *
	 * @return gallerySettingCollection
	 */
	public Collection<BCcGallerySettingEO> getGallerySettingCollection() {
		return gallerySettingCollection;
	}

	/**
	 * Gets galleryKeywordCollection
	 *
	 * @return galleryKeywordCollection
	 */
	public Collection<BCcGalleryKeywordEO> getGalleryKeywordCollection() {
		return galleryKeywordCollection;
	}
}
