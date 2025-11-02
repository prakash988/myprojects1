package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcKamDistrictForGridEO}
 * </p>
 * <p>
 * Description: KAM district for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 18/12/2020 12:46
 */
@Entity
@Table(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcKamDistrictForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, unique = true)
	private BCcDataId kamDistrictId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.KAM_DISTRICT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String kamDistrictName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId responsibleUserId;

	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.RESPONSIBLE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserName;

	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.INCLUDED_ZIP_RULES_FIELD_NAME, insertable = false, updatable = false)
	private String includedZipRules;

	@Column(name = BCcgMetadata.V_KAM_DISTRICT_FOR_GRID_ENTITY.EXCLUDED_ZIP_RULES_FIELD_NAME, insertable = false, updatable = false)
	private String excludedZipRules;

	/**
	 * Constructs {@link BCcKamDistrictForGridEO}
	 */
	public BCcKamDistrictForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getKamDistrictId();
	}

	/**
	 * @return the kamDistrictId
	 */
	public BCcDataId getKamDistrictId() {
		return kamDistrictId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the kamDistrictName
	 */
	public String getKamDistrictName() {
		return kamDistrictName;
	}

	/**
	 * @return the responsibleUserId
	 */
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	/**
	 * @return the responsibleUserName
	 */
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * @return the includedZipRules
	 */
	public String getIncludedZipRules() {
		return includedZipRules;
	}

	/**
	 * @return the excludedZipRules
	 */
	public String getExcludedZipRules() {
		return excludedZipRules;
	}
}
