package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningSheetRelationEO}
 * </p>
 * <p>
 * Description: Planning sheet relation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/30/2019 2:41 PM
 */
@Entity
@Table(name = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetRelationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_RELATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_RELATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_RELATION_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetRelationId;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO planningSheet;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.COMPARED_PLANNING_SHEET_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.COMPARED_PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.COMPARED_PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.COMPARED_PLANNING_SHEET_ID_NULLABLE)
	private BCcPlanningSheetEO comparedPlanningSheet;

	@Nullable(BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.IS_DEFAULT_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.IS_DEFAULT_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_SHEET_RELATION_ENTITY.IS_DEFAULT_NULLABLE)
	private boolean isDefault;

	/**
	 * Constructs {@link BCcPlanningSheetRelationEO}
	 */
	public BCcPlanningSheetRelationEO() {
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetRelationId();
	}

	/**
	 * @return the planningSheetRelationId
	 */
	public BCcDataId getPlanningSheetRelationId() {
		return planningSheetRelationId;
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
	 * @return the comparedPlanningSheet
	 */
	public BCcPlanningSheetEO getComparedPlanningSheet() {
		return comparedPlanningSheet;
	}

	/**
	 * @param aComparedPlanningSheet the comparedPlanningSheet to set
	 */
	public void setComparedPlanningSheet(BCcPlanningSheetEO aComparedPlanningSheet) {
		comparedPlanningSheet = aComparedPlanningSheet;
	}

	/**
	 * @return the default
	 */
	public boolean isDefault() {
		return isDefault;
	}

	/**
	 * @param aIsDefault the default to set
	 */
	public void setDefault(boolean aIsDefault) {
		isDefault = aIsDefault;
	}

}
