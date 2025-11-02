package com.bcpraha.prj.sdbp.dal.eo.planning.volume;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcVolumePlanningSheetDwhTransmissionEO}
 * </p>
 * <p>
 * Description: Volume planning sheet dwh transmission EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/1/2019 10:23 AM
 */
@Entity
@Table(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.SEQUENCE_NAME)
})
public class BCcVolumePlanningSheetDwhTransmissionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.VPS_DWH_TRANSMISSION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.VPS_DWH_TRANSMISSION_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.VPS_DWH_TRANSMISSION_ID_NULLABLE, unique = true)
	private BCcDataId volumePlanningSheetDwhTransmissionId;

	@Nullable(BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.PLANNING_SHEET_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.PLANNING_SHEET_ID_NULLABLE)
	private BCcVolumePlanningSheetEO volumePlanningSheet;

	@Nullable(BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.IS_TRANSMITTED_NULLABLE)
	@Column(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.IS_TRANSMITTED_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.IS_TRANSMITTED_NULLABLE)
	private boolean transmitted;

	@Type(type = BCcDateTimeUserType.PATH)
	@Nullable(BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_DATE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_DATE_NULLABLE)
	private Date dwhTransmissionDate;

	@Nullable(BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_USER_ID_NULLABLE)
	private BCcUserEO dwhTransmissionUser;

	@Type(type = BCcDateTimeUserType.PATH)
	@Nullable(BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_DATE_NULLABLE)
	@Column(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_DATE_NULLABLE)
	private Date dwhTransmissionEndDate;

	@Nullable(BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DPL_VPS_DWH_TRANSMISSION_ENTITY.DWH_TRANSMISSION_END_USER_ID_NULLABLE)
	private BCcUserEO dwhTransmissionEndUser;

	/**
	 * Constructs a {@link BCcVolumePlanningSheetDwhTransmissionEO}
	 */
	public BCcVolumePlanningSheetDwhTransmissionEO() {}


	@Override
	protected Object getBusinessKey() {
		return getVolumePlanningSheetDwhTransmissionId();
	}

	/**
	 * Gets the volume planning sheet Dwh transmission id
	 * @return an Id
	 */
	public BCcDataId getVolumePlanningSheetDwhTransmissionId() {
		return volumePlanningSheetDwhTransmissionId;
	}

	/**
	 * @return the volume planning sheet
	 */
	public BCcVolumePlanningSheetEO getVolumePlanningSheet() {
		return volumePlanningSheet;
	}

	/**
	 * @param aVolumePlanningSheet the volumePlanningSheet to set
	 */
	public void setVolumePlanningSheet(BCcVolumePlanningSheetEO aVolumePlanningSheet) {
		volumePlanningSheet = aVolumePlanningSheet;
	}


	/**
	 * @return the transmitted
	 */
	public boolean isTransmitted() {
		return transmitted;
	}

	/**
	 * @param aTransmitted the transmitted to set
	 */
	public void setTransmitted(boolean aTransmitted) {
		transmitted = aTransmitted;
	}


	/**
	 * @return the dwhTransmissionDate
	 */
	public Date getDwhTransmissionDate() {
		return dwhTransmissionDate;
	}

	/**
	 * @param aDwhTransmissionDate the dwhTransmissionDate to set
	 */
	public void setDwhTransmissionDate(Date aDwhTransmissionDate) {
		dwhTransmissionDate = aDwhTransmissionDate;
	}


	/**
	 * @return the dwhTransmissionUser
	 */
	public BCcUserEO getDwhTransmissionUser() {
		return dwhTransmissionUser;
	}

	/**
	 * @param aDwhTransmissionUser the dwhTransmissionUser to set
	 */
	public void setDwhTransmissionUser(BCcUserEO aDwhTransmissionUser) {
		dwhTransmissionUser = aDwhTransmissionUser;
	}


	/**
	 * @return the dwhTransmissionEndDate
	 */
	public Date getDwhTransmissionEndDate() {
		return dwhTransmissionEndDate;
	}

	/**
	 * @param aDwhTransmissionEndDate the dwhTransmissionEndDate to set
	 */
	public void setDwhTransmissionEndDate(Date aDwhTransmissionEndDate) {
		dwhTransmissionEndDate = aDwhTransmissionEndDate;
	}


	/**
	 * @return the dwhTransmissionEndUser
	 */
	public BCcUserEO getDwhTransmissionEndUser() {
		return dwhTransmissionEndUser;
	}

	/**
	 * @param aDwhTransmissionEndUser the dwhTransmissionEndUser to set
	 */
	public void setDwhTransmissionEndUser(BCcUserEO aDwhTransmissionEndUser) {
		dwhTransmissionEndUser = aDwhTransmissionEndUser;
	}
}
