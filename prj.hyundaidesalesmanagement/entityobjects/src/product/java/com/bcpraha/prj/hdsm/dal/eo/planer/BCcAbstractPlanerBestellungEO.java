package com.bcpraha.prj.hdsm.dal.eo.planer;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerBestellungEO}
 * </p>
 * <p>
 * Description: Abstract entity representing basic EOs properties for PlanerBestellungen.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 20.04.2020 22:52
 */
@Immutable
@MappedSuperclass
public abstract class BCcAbstractPlanerBestellungEO extends BCcAbstractCommonEO implements Serializable, Cloneable {

	@Id
	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.ID_BESTELLUNG__NAME)
	private Long idBestellung;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.MODELL_NAME__NAME)
	private String modellName;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.MODELL_BEZEICHNUNG__NAME)
	private String modellBezeichnung;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.FGN__NAME)
	private String fgn;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.BESTELLUNG_NUMMER__NAME)
	private String bestellungNummer;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.ID_HAENDLER_ALS_HAUPT__NAME)
	private Long idHaendlerAlsHaupt;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.DATUM_VON__NAME)
	@Temporal(TemporalType.DATE)
	private Date datumVon;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.DATUM_BIS__NAME)
	@Temporal(TemporalType.DATE)
	private Date datumBis;

	@Column(name = BCcgDbMetadata.V_LW_BESTELLUNG_2020_ENTITY.KARENZZEIT_IN_TAGEN__NAME)
	private Integer karenzzeitInTagen;

	/**
	 * Constructs {@link BCcAbstractPlanerBestellungEO}
	 */
	public BCcAbstractPlanerBestellungEO() {
	}

	/**
	 * @return the idBestellung
	 */
	public Long getIdBestellung() {
		return idBestellung;
	}

	/**
	 * @param aIdBestellung the idBestellung
	 */
	public void setIdBestellung(Long aIdBestellung) {
		idBestellung = aIdBestellung;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @param aIdModellSet the idModellSet
	 */
	public void setIdModellSet(Long aIdModellSet) {
		idModellSet = aIdModellSet;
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
	 * @return the modellBezeichnung
	 */
	public String getModellBezeichnung() {
		return modellBezeichnung;
	}

	/**
	 * @param aModellBezeichnung the modellBezeichnung
	 */
	public void setModellBezeichnung(String aModellBezeichnung) {
		modellBezeichnung = aModellBezeichnung;
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return fgn;
	}

	/**
	 * @param aFgn the fgn
	 */
	public void setFgn(String aFgn) {
		fgn = aFgn;
	}

	/**
	 * @return the bestellungNummer
	 */
	public String getBestellungNummer() {
		return bestellungNummer;
	}

	/**
	 * @param aBestellungNummer the bestellungNummer
	 */
	public void setBestellungNummer(String aBestellungNummer) {
		bestellungNummer = aBestellungNummer;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @param aIdHaendler the idHaendler
	 */
	public void setIdHaendler(Long aIdHaendler) {
		idHaendler = aIdHaendler;
	}

	/**
	 * @return the haendlerNummer
	 */
	public String getHaendlerNummer() {
		return haendlerNummer;
	}

	/**
	 * @param aHaendlerNummer the haendlerNummer
	 */
	public void setHaendlerNummer(String aHaendlerNummer) {
		haendlerNummer = aHaendlerNummer;
	}

	/**
	 * @return the idHaendlerAlsHaupt
	 */
	public Long getIdHaendlerAlsHaupt() {
		return idHaendlerAlsHaupt;
	}

	/**
	 * @param aIdHaendlerAlsHaupt the idHaendlerAlsHaupt
	 */
	public void setIdHaendlerAlsHaupt(Long aIdHaendlerAlsHaupt) {
		idHaendlerAlsHaupt = aIdHaendlerAlsHaupt;
	}

	/**
	 * @return the datumVon
	 */
	public Date getDatumVon() {
		return datumVon;
	}

	/**
	 * @param aDatumVon the datumVon
	 */
	public void setDatumVon(Date aDatumVon) {
		datumVon = aDatumVon;
	}

	/**
	 * @return the datumBis
	 */
	public Date getDatumBis() {
		return datumBis;
	}

	/**
	 * @param aDatumBis the datumBis
	 */
	public void setDatumBis(Date aDatumBis) {
		datumBis = aDatumBis;
	}

	/**
	 * @return the karenzzeitInTagen
	 */
	public Integer getKarenzzeitInTagen() {
		return karenzzeitInTagen;
	}

	/**
	 * @param aKarenzzeitInTagen the karenzzeitInTagen
	 */
	public void setKarenzzeitInTagen(Integer aKarenzzeitInTagen) {
		karenzzeitInTagen = aKarenzzeitInTagen;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdBestellung();
	}

	private static final long serialVersionUID = 5266789891251373542L;

}
