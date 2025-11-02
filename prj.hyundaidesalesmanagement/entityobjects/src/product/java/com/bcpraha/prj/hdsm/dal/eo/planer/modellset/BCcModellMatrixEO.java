package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellMatrixEO}
 * </p>
 * <p>
 * Description: Model matrix EO which map fsc code to model gruppe name and model name
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 2:04 PM
 */
@Entity
@Table(name = BCcgDbMetadata.MODELL_MATRIX_ENTITY.ENTITY_NAME)
public class BCcModellMatrixEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_MATRIX_ENTITY.ID_MODELL_MATRIX__NAME, unique = true)
	private Long id;

	@Size(max = BCcgDbMetadata.MODELL_MATRIX_ENTITY.FSC_CODE__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_MATRIX_ENTITY.FSC_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_MATRIX_ENTITY.FSC_CODE__NAME)
	private String fscCode;

	@Size(max = BCcgDbMetadata.MODELL_MATRIX_ENTITY.MODELL_GRUPPE_NAME__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_MATRIX_ENTITY.MODELL_GRUPPE_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_MATRIX_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modellGruppeName;

	@Size(max = BCcgDbMetadata.MODELL_MATRIX_ENTITY.MODELL_NAME__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_MATRIX_ENTITY.MODELL_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_MATRIX_ENTITY.MODELL_NAME__NAME)
	private String modellName;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(BCcgDbMetadata.MODELL_MATRIX_ENTITY.DWH_DATE_CHG__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_MATRIX_ENTITY.DWH_DATE_CHG__NAME)
	private Date dwhDateChg;

	/**
	 * Default constructor
	 */
	public BCcModellMatrixEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return id;
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @param aId the id
	 */
	public void setId(Long aId) {
		id = aId;
	}

	/**
	 * @return the fscCode
	 */
	public String getFscCode() {
		return fscCode;
	}

	/**
	 * @param aFscCode the fscCode
	 */
	public void setFscCode(String aFscCode) {
		fscCode = aFscCode;
	}

	/**
	 * @return the modellGruppeName
	 */
	public String getModellGruppeName() {
		return modellGruppeName;
	}

	/**
	 * @param aModellGruppeName the modellGruppeName
	 */
	public void setModellGruppeName(String aModellGruppeName) {
		modellGruppeName = aModellGruppeName;
	}

	/**
	 * @return the modellName
	 */
	public String getModellName() {
		return modellName;
	}

	/**
	 * @param aModellName the modellName
	 */
	public void setModellName(String aModellName) {
		modellName = aModellName;
	}

	/**
	 * @return the dwhDateChg
	 */
	public Date getDwhDateChg() {
		return dwhDateChg;
	}

	/**
	 * @param aDwhDateChg the dwhDateChg
	 */
	public void setDwhDateChg(Date aDwhDateChg) {
		dwhDateChg = aDwhDateChg;
	}
}
