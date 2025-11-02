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
 * Title: {@link BCcGallerySettingEO}
 * </p>
 * <p>
 * Description: Gallery setting EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 10. 4. 2019 22:50:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.SEQUENCE_NAME)
})
public class BCcGallerySettingEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_SETTING_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_SETTING_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_SETTING_ID_NULLABLE, unique = true)
	private BCcDataId gallerySettingId;

	@Nullable(BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.GALLERY_ID_NULLABLE)
	private BCcGalleryEO gallery;

	@Nullable(BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.IS_FAVOURITE_NULLABLE)
	@Column(name = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.IS_FAVOURITE_FIELD_NAME, nullable = BCcgMetadata.DCM_GALLERY_SETTING_ENTITY.IS_FAVOURITE_NULLABLE)
	private boolean isFavourite;


	/**
	 * Constructs {@link BCcGallerySettingEO}
	 */
	public BCcGallerySettingEO() {}

	@Override
	protected Object getBusinessKey() {
		return getGallerySettingId();
	}

	/**
	 * @return the gallerySettingId
	 */
	public BCcDataId getGallerySettingId() {
		return gallerySettingId;
	}

	/**
	 * @return the gallery
	 */
	public BCcGalleryEO getGallery() {
		return gallery;
	}

	/**
	 * @param aGallery the gallery to set
	 */
	public void setGallery(BCcGalleryEO aGallery) {
		gallery = aGallery;
	}

	/**
	 * @return the member
	 */
	public BCcMemberEO getMember() {
		return member;
	}

	/**
	 * @param aMember the member to set
	 */
	public void setMember(BCcMemberEO aMember) {
		member = aMember;
	}

	/**
	 * @return the isFavourite
	 */
	public boolean isFavourite() {
		return isFavourite;
	}

	/**
	 * @param aIsFavourite the isFavourite to set
	 */
	public void setFavourite(boolean aIsFavourite) {
		isFavourite = aIsFavourite;
	}


}
