package com.bcpraha.prj.sdbp.dal.eo.planning.salessupport;

import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetType;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcSalesSupportPlanningSheetEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:$
 */

@Entity
@Immutable
@Table(name = BCcgMetadata.DPL_SS_PLANNING_SHEET_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPL_SS_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_FIELD_NAME)
public class BCcSalesSupportPlanningSheetEO extends BCcPlanningSheetEO {

	/**
	 * Constructs {@link BCcSalesSupportPlanningSheetEO}
	 */
	public BCcSalesSupportPlanningSheetEO() {
	}

	@Override
	public BCnPlanningSheetType getPlanningSheetType() {
		return BCnPlanningSheetType.SALES_SUPPORT;
	}

}
