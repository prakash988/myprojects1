package com.bcpraha.prj.sdbp.dal.eo.planning;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcMonthlyPlanningInstrumentInputEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

@Entity
@Table(name = BCcgMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.PI_INPUT_ID_FIELD_NAME)
public class BCcMonthlyPlanningInstrumentInputEO extends BCcPlanningInstrumentInputEO {

	@Nullable(BCcgMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.MONTHLY_PI_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.MONTHLY_PI_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.MONTHLY_PI_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_MONTHLY_PI_INPUT_ENTITY.MONTHLY_PI_ID_NULLABLE)
	private BCcMonthlyPlanningInstrumentEO monthlyPlanningInstrument;

	/**
	 * Constructs {@link BCcMonthlyPlanningInstrumentInputEO}
	 */
	public BCcMonthlyPlanningInstrumentInputEO() {
	}

	/**
	 * Gets monthlyPlanningInstrument
	 *
	 * @return monthlyPlanningInstrument
	 */
	public BCcMonthlyPlanningInstrumentEO getMonthlyPlanningInstrument() {
		return monthlyPlanningInstrument;
	}

	/**
	 * Sets monthlyPlanningInstrument
	 *
	 * @param aMonthlyPlanningInstrument monthlyPlanningInstrument
	 */
	public void setMonthlyPlanningInstrument(BCcMonthlyPlanningInstrumentEO aMonthlyPlanningInstrument) {
		monthlyPlanningInstrument = aMonthlyPlanningInstrument;
	}
}
