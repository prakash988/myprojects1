package com.bcpraha.prj.sdbp.dal.eo.planning;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcPlanningYearEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */
@Entity
@Table(name = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningYearEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.PLANNING_YEAR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.PLANNING_YEAR_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.PLANNING_YEAR_ID_NULLABLE, unique = true)
	private BCcDataId planningYearId;

	@Column(name = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_INSTRUMENT_EO.PLANNING_YEAR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPlanningInstrumentEO> planningInstrumentCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPlanningYearEO}
	 */
	public BCcPlanningYearEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningYearId();
	}

	/**
	 * @return the planningYearId
	 */
	public BCcDataId getPlanningYearId() {
		return planningYearId;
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

	/**
	 * @return the planningInstrumentCollection
	 */
	public Collection<BCcPlanningInstrumentEO> getPlanningInstrumentCollection() {
		return planningInstrumentCollection;
	}
}

