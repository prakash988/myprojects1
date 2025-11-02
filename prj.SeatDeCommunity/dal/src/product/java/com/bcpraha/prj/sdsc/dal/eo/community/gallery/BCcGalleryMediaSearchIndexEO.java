package com.bcpraha.prj.sdsc.dal.eo.community.gallery;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;
import org.hibernate.search.annotations.Analyzer;
import org.hibernate.search.annotations.Field;
import org.hibernate.search.annotations.FieldBridge;
import org.hibernate.search.annotations.Indexed;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.search.BCcCommonDataIdFieldBridge;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryMediaSearchIndexEO}
 * </p>
 * <p>
 * Description: Gallery media search index EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 25. 3. 2019 12:26:07
 */
@Entity
@Table(name = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.ENTITY_NAME)
@Indexed
public class BCcGalleryMediaSearchIndexEO extends BCcCommonPersistentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_NULLABLE, unique = true)
	@FieldBridge(impl = BCcCommonDataIdFieldBridge.class)
	private BCcDataId galleryMediaId;

	@Nullable(BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	private BCcGalleryMediaEO galleryMedia;

	@Nullable(BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_NAME_FIELD_NAME, nullable = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_NAME_NULLABLE, length = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_NAME_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String mediaName;

	@Nullable(BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_DESCRIPTION_NULLABLE, length = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.MEDIA_DESCRIPTION_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String mediaDescription;

	@Nullable(BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_NULLABLE)
	@Size(max = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_LENGTH)
	@Column(name = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_FIELD_NAME, nullable = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_NULLABLE, length = BCcgMetadata.DCM_GM_SEARCH_INDEX_ENTITY.KEYWORDS_LENGTH)
	@Field
	@Analyzer(definition = BCsCommonDaoConsts.FULL_TEXT_SEARCH_HTML_ANALYZER_NAME)
	private String keywords;

	/**
	 * Constructs {@link BCcGalleryMediaSearchIndexEO}
	 */
	public BCcGalleryMediaSearchIndexEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getGalleryMediaId();
	}

	/**
	 * Gets galleryMediaId
	 *
	 * @return galleryMediaId
	 */
	public BCcDataId getGalleryMediaId() {
		return galleryMediaId;
	}

	/**
	 * Gets galleryMedia
	 *
	 * @return galleryMedia
	 */
	public BCcGalleryMediaEO getGalleryMedia() {
		return galleryMedia;
	}

	/**
	 * Sets galleryMedia
	 *
	 * @param aGalleryMedia galleryMedia
	 */
	public void setGalleryMedia(BCcGalleryMediaEO aGalleryMedia) {
		galleryMedia = aGalleryMedia;
		galleryMediaId = aGalleryMedia != null ? aGalleryMedia.getGalleryMediaId() : null;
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
	 * Gets keywords
	 *
	 * @return keywords
	 */
	public String getKeywords() {
		return keywords;
	}

	/**
	 * Sets keywords
	 *
	 * @param aKeywords keywords
	 */
	public void setKeywords(String aKeywords) {
		keywords = aKeywords;
	}
}
