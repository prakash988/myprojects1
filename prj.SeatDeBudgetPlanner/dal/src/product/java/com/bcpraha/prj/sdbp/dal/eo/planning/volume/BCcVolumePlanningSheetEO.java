package com.bcpraha.prj.sdbp.dal.eo.planning.volume;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcVolumePlanningSheetEO}
 * </p>
 * <p>
 * Description: Volume planning sheet EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/1/2019 10:16 AM
 */
@Entity
@Table(name = BCcgMetadata.DPL_VOLUME_PLANNING_SHEET_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPL_VOLUME_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_FIELD_NAME)
public class BCcVolumePlanningSheetEO extends BCcPlanningSheetEO {

	@Nullable(BCcgMetadata.DPL_VOLUME_PLANNING_SHEET_ENTITY.LAST_DWH_TRANSMISSION_ID_NULLABLE)
	@OneToOne(fetch = FetchType.EAGER, optional = BCcgMetadata.DPL_VOLUME_PLANNING_SHEET_ENTITY.LAST_DWH_TRANSMISSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_VOLUME_PLANNING_SHEET_ENTITY.LAST_DWH_TRANSMISSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_VOLUME_PLANNING_SHEET_ENTITY.LAST_DWH_TRANSMISSION_ID_NULLABLE)
	private BCcVolumePlanningSheetDwhTransmissionEO lastVolumePlanningSheetDwhTransmission;

	@OneToMany(mappedBy = BCcgEntityMetadata.VOLUME_PLANNING_SHEET_DWH_TRANSMISSION_EO.VOLUME_PLANNING_SHEET, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcVolumePlanningSheetDwhTransmissionEO> volumePlanningSheetDwhTransmissionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcVolumePlanningSheetEO}
	 */
	public BCcVolumePlanningSheetEO() {
	}

	/**
	 * @return the lastVolumePlanningSheetDwhTransmission
	 */
	public BCcVolumePlanningSheetDwhTransmissionEO getLastVolumePlanningSheetDwhTransmission() {
		return lastVolumePlanningSheetDwhTransmission;
	}

	/**
	 * @param aLastVolumePlanningSheetDwhTransmission the lastVolumePlanningSheetDwhTransmission to set
	 */
	public void setLastVolumePlanningSheetDwhTransmission(
			BCcVolumePlanningSheetDwhTransmissionEO aLastVolumePlanningSheetDwhTransmission) {
		lastVolumePlanningSheetDwhTransmission = aLastVolumePlanningSheetDwhTransmission;
	}

	/**
	 * @return the volumePlanningSheetDwhTransmissionCollection
	 */
	public Collection<BCcVolumePlanningSheetDwhTransmissionEO> getVolumePlanningSheetDwhTransmissionCollection() {
		return volumePlanningSheetDwhTransmissionCollection;
	}

	@Override
	public BCnPlanningSheetType getPlanningSheetType() {
		return BCnPlanningSheetType.VOLUME;
	}

//	@Override
//	protected Integer getSortOrder() {
//		BCnDataSourceType dataSourceType = getDataSourceType();
//		if (dataSourceType == null) {
//			return Integer.MAX_VALUE;
//		}
//		else {
//			return dataSourceType.ordinal() + 1;
//		}
//	}
}
