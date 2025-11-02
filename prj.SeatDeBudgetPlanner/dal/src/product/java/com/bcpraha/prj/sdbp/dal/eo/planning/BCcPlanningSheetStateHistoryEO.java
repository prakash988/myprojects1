package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningSheetStateEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetStateHistoryEO}
 * </p>
 * <p>
 * Description: Planning sheet state history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 4:39 PM
 */
@Entity
@Table(name = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetStateHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PS_STATE_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PS_STATE_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PS_STATE_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetStateHistoryId;

	@Nullable(BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO planningSheet;

	@Nullable(BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.STATE_NULLABLE)
	@Type(type = BCcPlanningSheetStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DPL_PS_STATE_HISTORY_ENTITY.STATE_LENGTH)
	private BCnPlanningSheetState state;

	/**
	 * Constructs {@link BCcPlanningSheetStateHistoryEO}
	 */
	public BCcPlanningSheetStateHistoryEO() {
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetHistoryId();
	}

	/**
	 * @return the planningSheetHistoryId
	 */
	public BCcDataId getPlanningSheetHistoryId() {
		return planningSheetStateHistoryId;
	}

	/**
	 * @return the planningSheetId
	 */
	@Transient
	public BCcDataId getPlanningSheetId() {
		if (planningSheet == null) {
			return null;
		}
		else {
			return planningSheet.getPlanningSheetId();
		}
	}

	/**
	 * @return the planningSheet
	 */
	public BCcPlanningSheetEO getPlanningSheet() {
		return planningSheet;
	}

	/**
	 * @param aPlanningSheet the planningSheet to set
	 */
	public void setPlanningSheet(BCcPlanningSheetEO aPlanningSheet) {
		planningSheet = aPlanningSheet;
	}

	/**
	 * @return the state
	 */
	public BCnPlanningSheetState getState() {
		return state;
	}

	/**
	 * @param aState the state to set
	 */
	public void setState(BCnPlanningSheetState aState) {
		state = aState;
	}
}
