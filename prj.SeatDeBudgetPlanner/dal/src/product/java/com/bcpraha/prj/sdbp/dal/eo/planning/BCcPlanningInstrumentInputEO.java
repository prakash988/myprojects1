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
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcPlanningInstrumentInputEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.3$
 */

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PI_INPUT_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningInstrumentInputEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PI_INPUT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PI_INPUT_ENTITY.PI_INPUT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.PI_INPUT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_INPUT_ENTITY.PI_INPUT_ID_NULLABLE, unique = true)
	private BCcDataId planningInstrumentInputId;

	@Nullable(BCcgMetadata.DPL_PI_INPUT_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PI_INPUT_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.PLANNING_INSTRUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_INPUT_ENTITY.PLANNING_INSTRUMENT_ID_NULLABLE)
	private BCcPlanningInstrumentEO planningInstrument;

	@Nullable(BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_NAME_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_NAME_NULLABLE, length = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_NAME_LENGTH)
	private String inputName;

	@Nullable(BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_COMMENT_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_COMMENT_LENGTH)
	@Column(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_COMMENT_FIELD_NAME, length = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_COMMENT_LENGTH, nullable = BCcgMetadata.DPL_PI_INPUT_ENTITY.INPUT_COMMENT_NULLABLE)
	private String inputComment;

	@Column(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.IS_FINAL_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_INPUT_ENTITY.IS_FINAL_NULLABLE)
	private boolean isFinal;

	@Nullable(BCcgMetadata.DPL_PI_INPUT_ENTITY.VOLUME_BASIS_VERSION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PI_INPUT_ENTITY.VOLUME_BASIS_VERSION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PI_INPUT_ENTITY.VOLUME_BASIS_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_INPUT_ENTITY.VOLUME_BASIS_VERSION_ID_NULLABLE)
	private BCcPlanningInstrumentVersionEO volumeBasisVersion;

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_INSTRUMENT_VERSION_EO.PLANNING_INSTRUMENT_INPUT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(BCcgEntityMetadata.PLANNING_INSTRUMENT_VERSION_EO.VERSION_NAME)
	private final Collection<BCcPlanningInstrumentVersionEO> planningInstrumentVersions = new ArrayList<>();

	/**
	 * Constructs {@link BCcPlanningInstrumentInputEO}
	 */
	public BCcPlanningInstrumentInputEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningInstrumentInputId();
	}

	/**
	 * @return the planningInstrumentInputId
	 */
	public BCcDataId getPlanningInstrumentInputId() {
		return planningInstrumentInputId;
	}

	/**
	 * @return the planningInstrument
	 */
	public BCcPlanningInstrumentEO getPlanningInstrument() {
		return planningInstrument;
	}

	/**
	 * @param aPlanningInstrument the planningInstrument to set
	 */
	public void setPlanningInstrument(BCcPlanningInstrumentEO aPlanningInstrument) {
		planningInstrument = aPlanningInstrument;
	}

	/**
	 * @return the inputName
	 */
	public String getInputName() {
		return inputName;
	}

	/**
	 * @param aInputName the inputName to set
	 */
	public void setInputName(String aInputName) {
		inputName = aInputName;
	}

	/**
	 * @return the inputComment
	 */
	public String getInputComment() {
		return inputComment;
	}

	/**
	 * @param aInputComment the inputComment to set
	 */
	public void setInputComment(String aInputComment) {
		inputComment = aInputComment;
	}

	/**
	 * @return the final
	 */
	public boolean isFinal() {
		return isFinal;
	}

	/**
	 * @param aFinal the final to set
	 */
	public void setFinal(boolean aFinal) {
		isFinal = aFinal;
	}

	/**
	 * @return the volumeBasisVersion
	 */
	public BCcPlanningInstrumentVersionEO getVolumeBasisVersion() {
		return volumeBasisVersion;
	}

	/**
	 * @param aVolumeBasisVersion the volumeBasisVersion to set
	 */
	public void setVolumeBasisVersion(BCcPlanningInstrumentVersionEO aVolumeBasisVersion) {
		volumeBasisVersion = aVolumeBasisVersion;
	}

	/**
	 * @return the planningInstrumentVersions
	 */
	public Collection<BCcPlanningInstrumentVersionEO> getPlanningInstrumentVersions() {
		return planningInstrumentVersions;
	}

}
