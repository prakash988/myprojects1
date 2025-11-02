package com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung;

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

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.dal.common.datenverarbeitung.BCcDatenverarbeitungMeldungTypEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungMeldungEO}
 * </p>
 * <p>
 * Description: Base data for Datenverarbeitung Meldung definition.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/9/2019 11:12 AM
 */
@Entity
@Table(name = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.ENTITY_NAME)
public class BCcDatenverarbeitungMeldungEO extends BCcAbstractCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.ID_DATENVERARBEITUNG_MELDUNG__NAME, unique = true)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.ID_DATENVERARBEITUNG__NAME)
	@Nullable(value = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.ID_DATENVERARBEITUNG__NULLABLE)
	private BCcDatenverarbeitungEO datenverarbeitung;

	@Type(type = BCcDatenverarbeitungMeldungTypEnumUserType.PATH)
	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.TYP__NAME)
	private BCnDatenverarbeitungMeldungTyp typ;

	@Nullable(BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.MELDUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.MELDUNG__LENGTH)
	@Column(name = BCcgDbMetadata.DATENVERARBEITUNG_MELDUNG_ENTITY.MELDUNG__NAME)
	private String meldung;

	/**
	 * Default constructor
	 */
	public BCcDatenverarbeitungMeldungEO() {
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
	 * @return the datenverarbeitung
	 */
	public BCcDatenverarbeitungEO getDatenverarbeitung() {
		return datenverarbeitung;
	}

	/**
	 * @param aDatenverarbeitung the datenverarbeitung
	 */
	public void setDatenverarbeitung(BCcDatenverarbeitungEO aDatenverarbeitung) {
		datenverarbeitung = aDatenverarbeitung;
	}

	/**
	 * @param aId the id
	 */
	public void setId(Long aId) {
		id = aId;
	}

	/**
	 * @return the typ
	 */
	public BCnDatenverarbeitungMeldungTyp getTyp() {
		return typ;
	}

	/**
	 * @param aTyp the typ
	 */
	public void setTyp(BCnDatenverarbeitungMeldungTyp aTyp) {
		typ = aTyp;
	}

	/**
	 * @return the meldung
	 */
	public String getMeldung() {
		return meldung;
	}

	/**
	 * @param aMeldung the meldung
	 */
	public void setMeldung(String aMeldung) {
		meldung = aMeldung;
	}
}
