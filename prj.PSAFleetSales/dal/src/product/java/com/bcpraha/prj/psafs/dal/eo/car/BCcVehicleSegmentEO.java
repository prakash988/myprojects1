package com.bcpraha.prj.psafs.dal.eo.car;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcVehicleSegmentEO}
 * </p>
 * <p>
 * Description: Vehicle segment EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 133 $
 */

@Entity
@Table(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcVehicleSegmentEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_ID_NULLABLE, unique = true)
	private BCcDataId vehicleSegmentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;

	@Nullable(BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_CODE_NULLABLE, length = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_CODE_LENGTH)
	private String vehicleSegmentCode;

	@Nullable(BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_NULLABLE, length = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_NAME_LENGTH)
	private String vehicleSegmentName;

	@Nullable(BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_DESCRIPTION_NULLABLE, length = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.VEHICLE_SEGMENT_DESCRIPTION_LENGTH)
	private String vehicleSegmentDescription;
	
	@Nullable(BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.IS_ESTIMATED_TOTAL_NULLABLE)
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.IS_ESTIMATED_TOTAL_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.IS_ESTIMATED_TOTAL_NULLABLE)
	private boolean isEstimatedTotal;

	@Nullable(BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.LCA_VEHICLE_SEGMENT_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	/**
	 * Constructs {@link BCcVehicleSegmentEO}
	 */
	public BCcVehicleSegmentEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getVehicleSegmentId();
	}

	@Override
	public BCcDataId getItemId() {
		return getVehicleSegmentId();
	}

	@Override
	public String getItemCode() {
		return getVehicleSegmentCode();
	}

	@Override
	public String getItemName() {
		return getVehicleSegmentName();
	}

	/**
	 * @return the vehicleSegmentId
	 */
	public BCcDataId getVehicleSegmentId() {
		return vehicleSegmentId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
	}

	/**
	 * @return the vehicleSegmentCode
	 */
	public String getVehicleSegmentCode() {
		return vehicleSegmentCode;
	}

	/**
	 * @param aVehicleSegmentCode the vehicleSegmentCode to set
	 */
	public void setVehicleSegmentCode(String aVehicleSegmentCode) {
		vehicleSegmentCode = aVehicleSegmentCode;
	}

	/**
	 * @return the vehicleSegmentName
	 */
	public String getVehicleSegmentName() {
		return vehicleSegmentName;
	}

	/**
	 * @param aVehicleSegmentName the vehicleSegmentName to set
	 */
	public void setVehicleSegmentName(String aVehicleSegmentName) {
		vehicleSegmentName = aVehicleSegmentName;
	}

	/**
	 * @return the vehicleSegmentDescription
	 */
	public String getVehicleSegmentDescription() {
		return vehicleSegmentDescription;
	}

	/**
	 * @param aVehicleSegmentDescription the vehicleSegmentDescription to set
	 */
	public void setVehicleSegmentDescription(String aVehicleSegmentDescription) {
		vehicleSegmentDescription = aVehicleSegmentDescription;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the isEstimatedTotal
	 */
	public boolean isEstimatedTotal() {
		return isEstimatedTotal;
	}

	/**
	 * @param aIsEstimatedTotal the isEstimatedTotal to set
	 */
	public void setEstimatedTotal(boolean aIsEstimatedTotal) {
		isEstimatedTotal = aIsEstimatedTotal;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

}
