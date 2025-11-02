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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningMonthEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcMonthlyPlanningInstrumentEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.2$
 */
@Entity
@Table(name = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.SEQUENCE_NAME)
})
public class BCcMonthlyPlanningInstrumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTHLY_PI_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTHLY_PI_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTHLY_PI_ID_NULLABLE, unique = true)
	private BCcDataId monthlyPlanningInstrumentId;

	@Nullable(BCcgMetadata.DPL_MONTHLY_PI_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.PLANNING_INSTRUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	private BCcPlanningInstrumentEO planningInstrument;

	@Nullable(BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTH_NULLABLE)
	@Type(type = BCcPlanningMonthEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTH_FIELD_NAME, nullable = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTH_NULLABLE, length = BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTH_LENGTH)
	private BCnPlanningMonth month;

	/**
	 * Constructs {@link BCcMonthlyPlanningInstrumentEO}
	 */
	public BCcMonthlyPlanningInstrumentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getMonthlyPlanningInstrumentId();
	}

	/**
	 * @return the monthlyPlanningInstrumentId
	 */
	public BCcDataId getMonthlyPlanningInstrumentId() {
		return monthlyPlanningInstrumentId;
	}

	/**
	 * @return the planningInstrument
	 */
	public BCcPlanningInstrumentEO getPlanningInstrument() {
		return planningInstrument;
	}

	/**
	 * @param aPlanningInstrument the planningInstrument
	 */
	public void setPlanningInstrument(BCcPlanningInstrumentEO aPlanningInstrument) {
		planningInstrument = aPlanningInstrument;
	}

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
}
