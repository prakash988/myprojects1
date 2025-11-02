package com.bcpraha.prj.sdbp.dal.eo.planning.volume;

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
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCommonValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcPlanningSheetVolumeValueEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.4$
 */

@Entity
@Table(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SEQUENCE_NAME)
})
public class BCcPlanningSheetVolumeValueEO extends BCcPlanningSheetCommonValueEO<BCcVolumePlanningSheetEO> {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PS_VOLUME_VALUE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PS_VOLUME_VALUE_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PS_VOLUME_VALUE_ID_NULLABLE, unique = true)
	private BCcDataId planningSheetVolumeValueId;

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcVolumePlanningSheetEO volumePlanningSheet;

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_CONTEXT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_CONTEXT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_CONTEXT_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_CONTEXT_ID_NULLABLE)
	private BCcValueContextEO valueContext;

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.VALUE_NULLABLE)
	private Integer value;

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SPECIAL_MODEL_PORTION_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SPECIAL_MODEL_PORTION_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SPECIAL_MODEL_PORTION_NULLABLE)
	private Integer specialModelPortion;

	@Nullable(BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SERIAL_MODEL_PORTION_NULLABLE)
	@Column(name = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SERIAL_MODEL_PORTION_FIELD_NAME, nullable = BCcgMetadata.DPL_PS_VOLUME_VALUE_ENTITY.SERIAL_MODEL_PORTION_NULLABLE)
	private Integer serialModelPortion;

	/**
	 * Constructs {@link BCcPlanningSheetVolumeValueEO}
	 */
	public BCcPlanningSheetVolumeValueEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPlanningSheetVolumeValueId();
	}

	/**
	 * @return the planningSheetVolumeValueId
	 */
	public BCcDataId getPlanningSheetVolumeValueId() {
		return planningSheetVolumeValueId;
	}

	@Override
	public BCcDataId getPlanningSheetValueId() {
		return planningSheetVolumeValueId;
	}

	@Override
	public BCcVolumePlanningSheetEO getPlanningSheet() {
		return volumePlanningSheet;
	}

	@Override
	public void setPlanningSheet(BCcVolumePlanningSheetEO aPlanningSheetEO) {
		volumePlanningSheet = aPlanningSheetEO;
	}

	@Override
	public BCcValueContextEO getValueContext() {
		return valueContext;
	}

	@Override
	public void setValueContext(BCcValueContextEO aValueContext) {
		valueContext = aValueContext;
	}

	/**
	 * @return the value
	 */
	public Integer getValue() {
		return value;
	}

	/**
	 * @param aValue the value to set
	 */
	public void setValue(Integer aValue) {
		value = aValue;
	}

	/**
	 * @return the specialModelPortion
	 */
	public Integer getSpecialModelPortion() {
		return specialModelPortion;
	}

	/**
	 * @param aSpecialModelPortion the specialModelPortion to set
	 */
	public void setSpecialModelPortion(Integer aSpecialModelPortion) {
		specialModelPortion = aSpecialModelPortion;
	}

	/**
	 * @return the serialModelPortion
	 */
	public Integer getSerialModelPortion() {
		return serialModelPortion;
	}

	/**
	 * @param aSerialModelPortion the serialModelPortion to set
	 */
	public void setSerialModelPortion(Integer aSerialModelPortion) {
		serialModelPortion = aSerialModelPortion;
	}

}
