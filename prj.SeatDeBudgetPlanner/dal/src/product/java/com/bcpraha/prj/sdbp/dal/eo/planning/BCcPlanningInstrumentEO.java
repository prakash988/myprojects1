package com.bcpraha.prj.sdbp.dal.eo.planning;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningInstrumentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcPlanningInstrumentEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.2$
 */
@Entity
@Table(name = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningInstrumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE, unique = true)
	private BCcDataId planningInstrumentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	private BCcPlanningYearEO planningYear;

	@Nullable(BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE)
	@Type(type = BCcPlanningInstrumentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_TYPE_NULLABLE, length = BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_TYPE_LENGTH)
	private BCnPlanningInstrumentType planningInstrumentType;

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_INSTRUMENT_INPUT_EO.PLANNING_INSTRUMENT, fetch = FetchType.LAZY)
	@OrderBy(value = BCcgEntityMetadata.PLANNING_INSTRUMENT_INPUT_EO.INPUT_NAME)
	private final Collection<BCcPlanningInstrumentInputEO> planningInstrumentInputCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPlanningInstrumentEO}
	 */
	public BCcPlanningInstrumentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningInstrumentId();
	}

	/**
	 * @return the planningInstrumentId
	 */
	public BCcDataId getPlanningInstrumentId() {
		return planningInstrumentId;
	}

	/**
	 * @return the planningYear
	 */
	public BCcPlanningYearEO getPlanningYear() {
		return planningYear;
	}

	/**
	 * @param aPlanningYear the planningYear to set
	 */
	public void setPlanningYear(BCcPlanningYearEO aPlanningYear) {
		planningYear = aPlanningYear;
	}

	/**
	 * @return the planningInstrumentType
	 */
	public BCnPlanningInstrumentType getPlanningInstrumentType() {
		return planningInstrumentType;
	}

	/**
	 * @param aPlanningInstrumentType the planningInstrumentType to set
	 */
	public void setPlanningInstrumentType(BCnPlanningInstrumentType aPlanningInstrumentType) {
		planningInstrumentType = aPlanningInstrumentType;

	}

	/**
	 * @return the planningInstrumentInputCollection
	 */
	public Collection<BCcPlanningInstrumentInputEO> getPlanningInstrumentInputCollection() {
		return planningInstrumentInputCollection;
	}

}
