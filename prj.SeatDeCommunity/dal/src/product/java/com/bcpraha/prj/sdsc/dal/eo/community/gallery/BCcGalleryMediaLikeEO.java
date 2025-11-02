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
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcGalleryMediaLikeEO}
 * </p>
 * <p>
 * Description: Gallery media like EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.03.2019 10:51
 */
@Entity
@Table(name = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.SEQUENCE_NAME)
})
public class BCcGalleryMediaLikeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_LIKE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_LIKE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_LIKE_ID_NULLABLE, unique = true)
	private BCcDataId galleryMediaLikeId;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.GALLERY_MEDIA_ID_NULLABLE)
	private BCcGalleryMediaEO galleryMedia;

	@Nullable(BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_MEDIA_LIKE_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	/**
	 * Constructs {@link BCcGalleryMediaLikeEO}
	 */
	public BCcGalleryMediaLikeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getGalleryMediaLikeId();
	}

	/**
	 * Gets galleryMediaLikeId
	 *
	 * @return galleryMediaLikeId
	 */
	public BCcDataId getGalleryMediaLikeId() {
		return galleryMediaLikeId;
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
}
