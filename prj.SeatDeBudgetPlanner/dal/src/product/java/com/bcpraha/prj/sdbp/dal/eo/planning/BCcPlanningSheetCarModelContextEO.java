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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetCarModelContextEO}
 * </p>
 * <p>
 * Description: Planning sheet car model context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 4:56 PM
 */
@Entity
@Table(name = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetCarModelContextEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PS_CM_CONTEXT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PS_CM_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PS_CM_CONTEXT_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetCarModelContextId;

	@Nullable(BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO planningSheet;

	@Nullable(BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_CM_CONTEXT_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	/**
	 * Constructs {@link BCcPlanningSheetCarModelContextEO}
	 */
	public BCcPlanningSheetCarModelContextEO() {
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetCarModelContextId();
	}

	/**
	 * @return the planningSheetCommentId
	 */
	public BCcDataId getPlanningSheetCarModelContextId() {
		return planningSheetCarModelContextId;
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
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel to set
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}
}
