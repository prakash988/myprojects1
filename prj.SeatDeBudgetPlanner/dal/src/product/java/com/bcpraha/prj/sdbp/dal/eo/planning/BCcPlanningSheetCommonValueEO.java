package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningMonthEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcPlanningSheetCommonValueEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.4$
 */

@MappedSuperclass
public abstract class BCcPlanningSheetCommonValueEO<PlanningSheetEO extends BCcPlanningSheetEO> extends BCcCommonPersistentEO {

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.MONTH_NULLABLE)
	@Type(type = BCcPlanningMonthEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.MONTH_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.MONTH_NULLABLE)
	private BCnPlanningMonth month;

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	/**
	 * Constructs {@link BCcPlanningSheetCommonValueEO}
	 */
	public BCcPlanningSheetCommonValueEO() {
	}

	/**
	 * Gets identifier of the planning sheet value
	 *
	 * @return identifier of the planning sheet value
	 */
	public abstract BCcDataId getPlanningSheetValueId();

	/**
	 * Gets planning sheet identifier
	 *
	 * @return planning sheet identifier
	 */
	public final BCcDataId getPlanningSheetId() {
		PlanningSheetEO planningSheetEO = getPlanningSheet();
		if (planningSheetEO == null) {
			return null;
		}
		else {
			return planningSheetEO.getPlanningSheetId();
		}
	}

	/**
	 * Gets planning sheet
	 *
	 * @return planning sheet
	 */
	public abstract PlanningSheetEO getPlanningSheet();

	/**
	 * Sets planning sheet
	 *
	 * @param aPlanningSheetEO Planning sheet
	 */
	public abstract void setPlanningSheet(PlanningSheetEO aPlanningSheetEO);

	/**
	 * Gets identifier of value context
	 *
	 * @return identifier of value context
	 */
	public final BCcDataId getValueContextId() {
		BCcValueContextEO valueContextEO = getValueContext();
		if (valueContextEO == null) {
			return null;
		}
		else {
			return valueContextEO.getValueContextId();
		}
	}

	/**
	 * Gets value context
	 *
	 * @return value context
	 */
	public abstract BCcValueContextEO getValueContext();

	/**
	 * Sets value context
	 *
	 * @param aValueContext value context
	 */
	public abstract void setValueContext(BCcValueContextEO aValueContext);

	/**
	 * @return the month
	 */
	public BCnPlanningMonth getMonth() {
		return month;
	}

	/**
	 * @param aMonth the month
	 */
	public void setMonth(BCnPlanningMonth aMonth) {
		month = aMonth;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear the year to set
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}
}
