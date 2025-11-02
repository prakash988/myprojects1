package com.bcpraha.prj.sdsc.dal.eo.community.gallery;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.community.BCcKeywordEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryKeywordEO}
 * </p>
 * <p>
 * Description: Gallery keyword EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 10:37
 */
@Entity
@Table(name = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.SEQUENCE_NAME)
})
public class BCcGalleryKeywordEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_KEYWORD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_KEYWORD_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_KEYWORD_ID_NULLABLE, unique = true)
	private BCcDataId galleryKeywordId;

	@Nullable(BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.GALLERY_ID_NULLABLE)
	private BCcGalleryEO gallery;

	@Nullable(BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.KEYWORD_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.KEYWORD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.KEYWORD_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_KEYWORD_ENTITY.KEYWORD_ID_NULLABLE)
	private BCcKeywordEO keyword;

	@Override
	protected Object getBusinessKey() {
		return getGalleryKeywordId();
	}

	/**
	 * Constructs {@link BCcGalleryKeywordEO}
	 */
	public BCcGalleryKeywordEO() {
	}

	/**
	 * Gets galleryKeywordId
	 *
	 * @return galleryKeywordId
	 */
	public BCcDataId getGalleryKeywordId() {
		return galleryKeywordId;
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
	 * Gets keyword
	 *
	 * @return keyword
	 */
	public BCcKeywordEO getKeyword() {
		return keyword;
	}

	/**
	 * Sets keyword
	 *
	 * @param aKeyword keyword
	 */
	public void setKeyword(BCcKeywordEO aKeyword) {
		keyword = aKeyword;
	}
}
