package com.bcpraha.prj.sdsc.dal.eo.community.member;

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
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMemberImageEO}
 * </p>
 * <p>
 * Description: Member image EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29. 11. 2016 15:03:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcMemberImageEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_IMAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_IMAGE_ID_NULLABLE, unique = true)
	private BCcDataId memberImageId;

	@Nullable(BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_IMAGE_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	/**
	 * Constructs {@link BCcMemberImageEO}
	 */
	public BCcMemberImageEO() {}

	@Override
	protected Object getBusinessKey() {
		return getMemberImageId();
	}

	/**
	 * @return the memberImageId
	 */
	public BCcDataId getMemberImageId() {
		return memberImageId;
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
	 * @return the image
	 */
	public BCcImageEO getImage() {
		return image;
	}

	/**
	 * @param aImage the image to set
	 */
	public void setImage(BCcImageEO aImage) {
		image = aImage;
	}

}
