package com.bcpraha.prj.sdsc.dal.eo.community.activity;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcMemberActivityEO}
 * </p>
 * <p>
 * Description: Member activity EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29. 11. 2016 22:45:07
 * @version $Rev$
 */
@Entity
@Table(name = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.ACTIVITY_ID_FIELD_NAME)
public class BCcMemberActivityEO extends BCcActivityEO {

	@Nullable(BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.MEMBER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.MEMBER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.MEMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.MEMBER_ID_NULLABLE)
	private BCcMemberEO member;

	@Nullable(BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DCM_MEMBER_ACTIVITY_ENTITY.IMAGE_ID_NULLABLE)
	private BCcImageEO image;

	/**
	 * Constructs {@link BCcMemberActivityEO}
	 */
	public BCcMemberActivityEO() {}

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
