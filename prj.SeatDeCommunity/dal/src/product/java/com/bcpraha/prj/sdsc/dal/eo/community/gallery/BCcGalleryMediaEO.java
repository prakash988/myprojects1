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
import javax.persistence.OneToOne;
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
import com.bcpraha.prj.sdsc.dal.eo.community.activity.BCcGalleryMediaActivityEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryMediaEO}
 * </p>
 * <p>
 * Description: Gallery media EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 10:06
 */
@Entity
@Table(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.SEQUENCE_NAME)
})
public class BCcGalleryMediaEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_MEDIA_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_MEDIA_ID_NULLABLE, unique = true)
	private BCcDataId galleryMediaId;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.GALLERY_ID_NULLABLE)
	private BCcGalleryEO gallery;

	@OneToOne(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_SEARCH_INDEX_EO.GALLERY_MEDIA, fetch = FetchType.LAZY, cascade = {
			CascadeType.ALL
	}, optional = true)
	private BCcGalleryMediaSearchIndexEO galleryMediaSearchIndex;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_NULLABLE, length = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_NAME_LENGTH)
	private String mediaName;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_NULLABLE, length = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	private String mediaDescription;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.THUMBNAIL_IMAGE_ID_NULLABLE)
	private BCcImageEO thumbnailImage;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.VISIBLE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IS_MAIN_MEDIA_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IS_MAIN_MEDIA_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IS_MAIN_MEDIA_NULLABLE)
	private boolean isMainMedia;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IS_DOWNLOAD_ALLOWED_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IS_DOWNLOAD_ALLOWED_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.IS_DOWNLOAD_ALLOWED_NULLABLE)
	private boolean isDownloadAllowed;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_KEYWORD_EO.GALLERY_MEDIA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryMediaKeywordEO> galleryMediaKeywordCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_LIKE_EO.GALLERY_MEDIA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryMediaLikeEO> galleryMediaLikeCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_ACTIVITY_EO.GALLERY_MEDIA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryMediaActivityEO> galleryMediaActivityCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.GALLERY_MEDIA_ARTICLE_EO.GALLERY_MEDIA, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcGalleryMediaArticleEO> galleryMediaArticleCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcGalleryMediaEO}
	 */
	public BCcGalleryMediaEO() {
	}

	/**
	 * @return the business key
	 */
	@Override
	protected Object getBusinessKey() {
		return getGalleryMediaId();
	}

	/**
	 * @return galleryMediaId
	 */
	public BCcDataId getGalleryMediaId() {
		return galleryMediaId;
	}

	/**
	 * Gets gallery
	 *
	 * @return gallery
	 */
	public BCcGalleryEO getGallery() {
		return gallery;
	}

	/**
	 * Sets gallery
	 *
	 * @param aGallery gallery
	 */
	public void setGallery(BCcGalleryEO aGallery) {
		gallery = aGallery;
	}

	/**
	 * Gets galleryMediaSearchIndex
	 *
	 * @return galleryMediaSearchIndex
	 */
	public BCcGalleryMediaSearchIndexEO getGalleryMediaSearchIndex() {
		return galleryMediaSearchIndex;
	}

	/**
	 * Sets galleryMediaSearchIndex
	 *
	 * @param aGalleryMediaSearchIndex galleryMediaSearchIndex
	 */
	public void setGalleryMediaSearchIndex(BCcGalleryMediaSearchIndexEO aGalleryMediaSearchIndex) {
		galleryMediaSearchIndex = aGalleryMediaSearchIndex;
	}

	/**
	 * Gets mediaName
	 *
	 * @return mediaName
	 */
	public String getMediaName() {
		return mediaName;
	}

	/**
	 * Sets mediaName
	 *
	 * @param aMediaName mediaName
	 */
	public void setMediaName(String aMediaName) {
		mediaName = aMediaName;
	}

	/**
	 * Gets mediaDescription
	 *
	 * @return mediaDescription
	 */
	public String getMediaDescription() {
		return mediaDescription;
	}

	/**
	 * Sets mediaDescription
	 *
	 * @param aMediaDescription mediaDescription
	 */
	public void setMediaDescription(String aMediaDescription) {
		mediaDescription = aMediaDescription;
	}

	/**
	 * Gets image
	 *
	 * @return image
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * Sets image
	 *
	 * @param aImage image
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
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
	 * Gets isMainMedia
	 *
	 * @return isMainMedia
	 */
	public boolean isMainMedia() {
		return isMainMedia;
	}

	/**
	 * Sets isMainMedia
	 *
	 * @param aMainMedia isMainMedia
	 */
	public void setMainMedia(boolean aMainMedia) {
		isMainMedia = aMainMedia;
	}

	/**
	 * Gets isDownloadAllowed
	 *
	 * @return isDownloadAllowed
	 */
	public boolean isDownloadAllowed() {
		return isDownloadAllowed;
	}

	/**
	 * Sets isDownloadAllowed
	 *
	 * @param aDownloadAllowed isDownloadAllowed
	 */
	public void setDownloadAllowed(boolean aDownloadAllowed) {
		isDownloadAllowed = aDownloadAllowed;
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
	 * Gets galleryMediaKeywordCollection
	 *
	 * @return galleryMediaKeywordCollection
	 */
	public Collection<BCcGalleryMediaKeywordEO> getGalleryMediaKeywordCollection() {
		return galleryMediaKeywordCollection;
	}

	/**
	 * Gets galleryMediaLikeCollection
	 *
	 * @return galleryMediaLikeCollection
	 */
	public Collection<BCcGalleryMediaLikeEO> getGalleryMediaLikeCollection() {
		return galleryMediaLikeCollection;
	}

	/**
	 * @return the galleryMediaActivityCollection
	 */
	public Collection<BCcGalleryMediaActivityEO> getGalleryMediaActivityCollection() {
		return galleryMediaActivityCollection;
	}

	/**
	 * @return the galleryMediaArticleCollection
	 */
	public Collection<BCcGalleryMediaArticleEO> getGalleryMediaArticleCollection() {
		return galleryMediaArticleCollection;
	}
}
