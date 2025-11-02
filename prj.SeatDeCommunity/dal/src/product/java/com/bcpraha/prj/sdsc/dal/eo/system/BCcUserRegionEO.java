package com.bcpraha.prj.sdsc.dal.eo.system;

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
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserRegionEO}
 * </p>
 * <p>
 * Description: User Region EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/11/2019 9:31 AM
 */

@Entity
@Table(name = BCcgMetadata.DSY_USER_REGION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_USER_REGION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_USER_REGION_ENTITY.SEQUENCE_NAME)
})
public class BCcUserRegionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_USER_REGION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_REGION_ENTITY.USER_REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_USER_REGION_ENTITY.USER_REGION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_REGION_ENTITY.USER_REGION_ID_NULLABLE, unique = true)
	private BCcDataId userRegionId;

	@Nullable(BCcgMetadata.DSY_USER_REGION_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_REGION_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_REGION_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_REGION_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DSY_USER_REGION_ENTITY.REGION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_USER_REGION_ENTITY.REGION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_USER_REGION_ENTITY.REGION_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_USER_REGION_ENTITY.REGION_ID_NULLABLE)
	private BCcRegionEO region;

	/**
	 * Constructs {@link BCcUserRegionEO}
	 */
	public BCcUserRegionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserRegionId();
	}

	/**
	 * @return the userRegionId
	 */
	public BCcDataId getUserRegionId() {
		return userRegionId;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @return Identifier of the user
	 */
	public BCcDataId getUserId() {
		if (user == null) {
			return null;
		}
		else {
			return user.getUserId();
		}
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}

	/**
	 * @return Identifier of the region
	 */
	public BCcDataId getRegionId() {
		if (region == null) {
			return null;
		}
		else {
			return region.getRegionId();
		}
	}

	/**
	 * @param aRegion the region to set
	 */
	public void setRegion(BCcRegionEO aRegion) {
		region = aRegion;
	}
}
