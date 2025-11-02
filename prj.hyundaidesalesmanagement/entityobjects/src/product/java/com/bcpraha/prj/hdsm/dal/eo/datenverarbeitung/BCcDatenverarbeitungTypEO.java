package com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungArt;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.dal.common.datenverarbeitung.BCcDatenverarbeitungArtEnumUserType;
import com.bcpraha.prj.hdsm.dal.common.datenverarbeitung.BCcDatenverarbeitungTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungTypEO}
 * </p>
 * <p>
 * Description: Base data for Datenverarbeitung type EO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/9/2019 10:54 AM
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.ENTITY_NAME)
public class BCcDatenverarbeitungTypEO extends BCcAbstractCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.ID_DATENVERARBEITUNG_TYP__NAME, unique = true)
	private Long id;

	@Type(type = BCcDatenverarbeitungArtEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.ART__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.ART__NAME)
	private BCnDatenverarbeitungArt art;

	@Size(max = BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.BEZEICHNUNG__LENGTH)
	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.BEZEICHNUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.BEZEICHNUNG__NAME)
	private String bezeichnung;

	@Type(type = BCcDatenverarbeitungTypEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.PROGRAM_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_TYP_ENTITY.PROGRAM_CODE__NAME)
	private BCnDatenverarbeitungTyp programCode;

	/**
	 * Constructor
	 */
	public BCcDatenverarbeitungTypEO() {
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
	 * @return the art
	 */
	public BCnDatenverarbeitungArt getArt() {
		return art;
	}


	/**
	 * @return the bezeichnung
	 */
	public String getBezeichnung() {
		return bezeichnung;
	}

	/**
	 * @return the programCode
	 */
	public BCnDatenverarbeitungTyp getProgramCode() {
		return programCode;
	}

}
