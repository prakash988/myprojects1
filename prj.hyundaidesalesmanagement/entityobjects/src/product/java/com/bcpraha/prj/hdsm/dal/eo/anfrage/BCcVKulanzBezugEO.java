package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Type;


import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageTypProgramCodeEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVKulanzBezugEO}
 * </p>
 * <p>
 * Description: kulanzBezug view for browse
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-10-2023 13:10
 */

@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.ENTITY_NAME)
public class BCcVKulanzBezugEO extends BCcAbstractCommonEO implements Cloneable, Serializable {

	@Id
	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.ID_KULANZ_BEZUG__NAME)
	private Long idKulanzBezug;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.ID_KULANZ__NAME)
	private Long idKulanz;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.FGN__NAME)
	private String fgn;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.KULANZ_TYP_PROGRAM_CODE__NAME)
	@Type(type = BCcAnfrageTypProgramCodeEnumUserType.PATH)
	private BCnAnfrageTypProgramCode programCode;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Column(name = BCcgDbMetadata.V_KULANZ_BEZUG_ENTITY.MODELL_SET_NAME__NAME)
	private String modellSetName;

	/**
	 * @return the idKulanzBezug
	 */
	public Long getIdKulanzBezug() {
		return idKulanzBezug;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanzBezug();
	}

	/**
	 * @return the idKulanz
	 */
	public Long getIdKulanz() {
		return idKulanz;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return fgn;
	}

	/**
	 * @return the programCode
	 */
	public BCnAnfrageTypProgramCode getProgramCode() {
		return programCode;
	}

	/**
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @return the modellSetName
	 */
	public String getModellSetName() {
		return modellSetName;
	}

}
