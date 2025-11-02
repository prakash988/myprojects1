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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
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
 * <p>Title: {@link BCcPlanningInstrumentVersionEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.2$
 */

@Entity
@Table(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PI_VERSION_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningInstrumentVersionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PI_VERSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_VERSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_VERSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_VERSION_ID_NULLABLE, unique = true)
	private BCcDataId planningInstrumentVersionId;

	@Nullable(BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_INPUT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_INPUT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_INPUT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_INPUT_ID_NULLABLE)
	private BCcPlanningInstrumentInputEO planningInstrumentInput;

	@Nullable(BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_NAME_NULLABLE, length = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_NAME_LENGTH)
	private String versionName;

	@Nullable(BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_COMMENT_NULLABLE)
	@Size(max = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_COMMENT_LENGTH)
	@Column(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_COMMENT_NULLABLE, length = BCcgMetadata.DPL_PI_VERSION_ENTITY.VERSION_COMMENT_LENGTH)
	private String versionComment;

	@Column(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.IS_TRANSMITTED_TO_DWH_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_VERSION_ENTITY.IS_TRANSMITTED_TO_DWH_NULLABLE)
	private boolean transmittedToDwh;

	@Column(name = BCcgMetadata.DPL_PI_VERSION_ENTITY.IS_FINAL_FIELD_NAME, nullable = BCcgMetadata.DPL_PI_VERSION_ENTITY.IS_FINAL_NULLABLE)
	private boolean isFinal;

	@OneToMany(mappedBy = BCcgEntityMetadata.PLANNING_SHEET_EO.PLANNING_INSTRUMENT_VERSION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcPlanningSheetEO> planningSheetCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPlanningInstrumentVersionEO}
	 */
	public BCcPlanningInstrumentVersionEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningInstrumentVersionId();
	}

	/**
	 * @return the planningInstrumentVersionId
	 */
	public BCcDataId getPlanningInstrumentVersionId() {
		return planningInstrumentVersionId;
	}

	/**
	 * @return the planningInstrumentInput
	 */
	public BCcPlanningInstrumentInputEO getPlanningInstrumentInput() {
		return planningInstrumentInput;
	}

	/**
	 * @param aPlanningInstrumentInput the planningInstrumentInput to set
	 */
	public void setPlanningInstrumentInput(BCcPlanningInstrumentInputEO aPlanningInstrumentInput) {
		planningInstrumentInput = aPlanningInstrumentInput;
	}

	/**
	 * @return the versionName
	 */
	public String getVersionName() {
		return versionName;
	}

	/**
	 * @param aVersionName the versionName to set
	 */
	public void setVersionName(String aVersionName) {
		versionName = aVersionName;
	}

	/**
	 * @return the versionComment
	 */
	public String getVersionComment() {
		return versionComment;
	}

	/**
	 * @param aVersionComment the versionComment to set
	 */
	public void setVersionComment(String aVersionComment) {
		versionComment = aVersionComment;
	}

	/**
	 * @return the transmittedToDwh
	 */
	public boolean isTransmittedToDwh() {
		return transmittedToDwh;
	}

	/**
	 * @param aTransmittedToDwh the transmittedToDwh to set
	 */
	public void setTransmittedToDwh(boolean aTransmittedToDwh) {
		transmittedToDwh = aTransmittedToDwh;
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
	 * @return the planningSheetCollection
	 */
	public Collection<BCcPlanningSheetEO> getPlanningSheetCollection() {
		return planningSheetCollection;
	}
}
