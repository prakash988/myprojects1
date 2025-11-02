package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionVersionStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTocTextBlockPromoteActionForGridEO}
 * </p>
 * <p>
 * Description: Toc Text Block Promote Action For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.10.2023 15:35
 */
@Entity
@Table(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcTocTextBlockPromoteActionForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PA_TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.PA_TOC_TEXT_BLOCK_ID_FIELD_NAME, unique = true)
	private BCcDataId tocTextBlockPromoteActionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.TOC_TEXT_BLOCK_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId tocTextBlockId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.PROMOTE_ACTION_VERSION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoteActionVersionId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.PROMOTE_ACTION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId promoteActionId;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.PROMOTE_ACTION_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionCode;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.PROMOTE_ACTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String promoteActionName;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private int year;

	@Type(type = BCcPromoteActionVersionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.PROMOTE_ACTION_VERSION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnPromoteActionVersionState promoteActionVersionState;

	@Column(name = BCcgMetadata.V_TOC_TEXT_BLOCK_PA_FOR_GRID_ENTITY.VERSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private int versionNumber;

	@Override
	protected Object getBusinessKey() {
		return getTocTextBlockPromoteActionId();
	}

	/**
	 * @return the tocTextBlockPromoteActionId
	 */
	public BCcDataId getTocTextBlockPromoteActionId() {
		return tocTextBlockPromoteActionId;
	}

	/**
	 * @return the tocTextBlockId
	 */
	public BCcDataId getTocTextBlockId() {
		return tocTextBlockId;
	}

	/**
	 * @return the promoteActionVersionId
	 */
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	/**
	 * @return the promoteActionId
	 */
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	/**
	 * @return the promoteActionCode
	 */
	public String getPromoteActionCode() {
		return promoteActionCode;
	}

	/**
	 * @return the promoteActionName
	 */
	public String getPromoteActionName() {
		return promoteActionName;
	}

	/**
	 * @return the year
	 */
	public int getYear() {
		return year;
	}

	/**
	 * @return the promoteActionVersionState
	 */
	public BCnPromoteActionVersionState getPromoteActionVersionState() {
		return promoteActionVersionState;
	}

	/**
	 * @return the versionNumber
	 */
	public int getVersionNumber() {
		return versionNumber;
	}
}
