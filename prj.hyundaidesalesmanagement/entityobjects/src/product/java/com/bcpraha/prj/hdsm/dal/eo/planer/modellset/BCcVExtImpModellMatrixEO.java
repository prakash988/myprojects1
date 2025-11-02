package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpModellMatrixEO}
 * </p>
 * <p>
 * Description: Entity object for view V_EXT_MODELL_MATRIX
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/17/2019 10:51 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.ENTITY_NAME)
@NamedQuery(name = BCsNamedQueries.NQ_GET_MODELL_MATRIX_TO_IMPORT, query = "select mmi  from " + BCcgEOMetadata.V_EXT_IMP_MODELL_MATRIX_EO.ENTITY + " as mmi"
		+ " left join " + BCcgEOMetadata.MODELL_MATRIX_EO.ENTITY + " as mm on mm." + BCcgEOMetadata.MODELL_MATRIX_EO.FSC_CODE + " = mmi." + BCcgEOMetadata.V_EXT_IMP_MODELL_MATRIX_EO.FSC_CODE
		+ " where mm." + BCcgEOMetadata.MODELL_MATRIX_EO.DWH_DATE_CHG + " is null or mm." + BCcgEOMetadata.MODELL_MATRIX_EO.DWH_DATE_CHG + " < mmi."+ BCcgEOMetadata.V_EXT_IMP_MODELL_MATRIX_EO.DATE_CHG)
public class BCcVExtImpModellMatrixEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.FSC_CODE__NAME, unique = true)
	private String fscCode;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modelGruppeName;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.MODELL_NAME__NAME)
	private String modelName;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.DATE_CHG__NAME)
	private Date dateChg;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.DATE_INS__NAME)
	private Date dateIns;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.DATE_UPD__NAME)
	private Date dateUpd;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.DATE_DEL__NAME)
	private Date dateDel;

	/**
	 * Default constructor
	 */
	public BCcVExtImpModellMatrixEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return fscCode;
	}

	/**
	 * @return the fscCode
	 */
	public String getFscCode() {
		return fscCode;
	}

	/**
	 * @return the modelGruppeName
	 */
	public String getModelGruppeName() {
		return modelGruppeName;
	}

	/**
	 * @return the modelName
	 */
	public String getModelName() {
		return modelName;
	}

	/**
	 * @return the dateChg
	 */
	public Date getDateChg() {
		return dateChg;
	}

	/**
	 * @return the dateIns
	 */
	public Date getDateIns() {
		return dateIns;
	}

	/**
	 * @return the dateUpd
	 */
	public Date getDateUpd() {
		return dateUpd;
	}

	/**
	 * @return the dateDel
	 */
	public Date getDateDel() {
		return dateDel;
	}
}
