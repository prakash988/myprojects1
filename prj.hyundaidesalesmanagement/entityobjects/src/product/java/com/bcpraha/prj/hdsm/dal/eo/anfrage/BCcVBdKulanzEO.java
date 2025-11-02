package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageStatus;
import com.bcpraha.prj.hdsm.dal.common.common.BCcAnfrageStatusEnumUserType;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcVBdKulanzEO}
 * </p>
 * <p>
 * Description: kulanz view for browse
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hp
 * @date 18-05-2023 10:49
 */
@javax.persistence.Entity
@Table(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ENTITY_NAME)
public class BCcVBdKulanzEO extends BCcAbstractCommonEO implements Cloneable, Serializable {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ID_KULANZ__NAME)
	private Long idKulanz;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.IST_NEU_FUER_ADMIN__NAME)
	private Boolean istNeuFuerAdmin;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.IST_MIT_KULANZ__NAME)
	private Boolean istMitKulanz;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ANFRAGE_NR__NAME)
	private String anfrageNr;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.KULANZ_TYP_BEZEICHNUNG__NAME)
	private String anfrageTyp;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ID_ANFRAGE_TYPE__NAME)
	private Long idAnfrageType;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.KULANZ_ANLASS_BEZEICHNUNG__NAME)
	private String anlass;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.REGION__NAME)
	private String region;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.DISTRIKT__NAME)
	private String distrikt;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.DLV__NAME)
	private String dlv;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.STATUS__NAME)
	@Type(type = BCcAnfrageStatusEnumUserType.PATH)
	private BCnAnfrageStatus status;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.HAENDLERNAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.HDL_NR__NAME)
	private String hdlNr;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.HDL_ORT__NAME)
	private String hdlOrt;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ZUSTANDIG_BENUTZER_GRP_NAME__NAME)
	private String zustandigBenutzerGrpName;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ID_ZUSTANDIG_BENUTZER_GRP__NAME)
	private String IdZustandigBenutzerGrp;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.BEARBEITER__NAME)
	private String bearbeiter;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.KULANZ_CORE__NAME)
	private String kulanzCore;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.OFFENE_FREIGABE__NAME)
	private String offerFreigabe;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.LESEBESTAETIGUNG_FEHLT_VON__NAME)
	private String lesebestaetigungFehltVon;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.IST_STATUS_FINAL__NAME)
	private Boolean istStatusFinal;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ERSTELLT_ROLLE__NAME)
	private String erstelltRolle;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ERSTELLT_AM__NAME)
	@Temporal(TemporalType.TIMESTAMP)
	private Date erstelltAm;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.ERSTELLT_DURCH__NAME)
	private String erstelltDurch;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.GEAENDERT_AM__NAME)
	@Temporal(TemporalType.TIMESTAMP)
	private Date geaendertAm;

	@Column(name = BCcgDbMetadata.V_BD_KULANZ_ENTITY.GEAENDERT_DURCH__NAME)
	private String geaendertDurch;

	@OneToMany(mappedBy = BCcgEOMetadata.KULANZ_NEUE_BEMERKUNG_EO.KULANZ, fetch = FetchType.LAZY)
	private Set<BCcKulanzNeueBemerkungEO> kulanzNeueBemerkung;

	/**
	 * @return the idKulanz
	 */
	public Long getIdKulanz() {
		return idKulanz;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanz();
	}
	/**
	 * @return the istNeuFuerAdmin
	 */
	public Boolean getIstNeuFuerAdmin() {
		return istNeuFuerAdmin;
	}

	/**
	 * @return the istMitKulanz
	 */
	public Boolean getIstMitKulanz() {
		return istMitKulanz;
	}

	/**
	 * @return the anfrageNr
	 */
	public String getAnfrageNr() {
		return anfrageNr;
	}

	/**
	 * @return the anfrageTyp
	 */
	public String getAnfrageTyp() {
		return anfrageTyp;
	}

	/**
	 * @return the idAnfrageTyp
	 */
	public Long getIdAnfrageType() {
		return idAnfrageType;
	}

	/**
	 * @return the anlass
	 */
	public String getAnlass() {
		return anlass;
	}

	/**
	 * @return the region
	 */
	public String getRegion() {
		return region;
	}

	/**
	 * @return the distrikt
	 */
	public String getDistrikt() {
		return distrikt;
	}

	/**
	 * @return the dlv
	 */
	public String getDlv() {
		return dlv;
	}

	/**
	 * @return the status
	 */
	public BCnAnfrageStatus getStatus() {
		return status;
	}

	/**
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @return the hdlNr
	 */
	public String getHdlNr() {
		return hdlNr;
	}

	/**
	 * @return the hdlOrt
	 */
	public String getHdlOrt() {
		return hdlOrt;
	}

	/**
	 * @return the zustandigBenutzerGrpName
	 */
	public String getZustandigBenutzerGrpName() {
		return zustandigBenutzerGrpName;
	}

	/**
	 * @return the idzustandigBenutzerGrp
	 */
	public String getIdZustandigBenutzerGrp() {
		return IdZustandigBenutzerGrp;
	}

	/**
	 * @return the bearbeiter
	 */
	public String getBearbeiter() {
		return bearbeiter;
	}

	/**
	 * @return the kulanzCore
	 */
	public String getKulanzCore() {
		return kulanzCore;
	}

	/**
	 * @return the offerFreigabe
	 */
	public String getOfferFreigabe() {
		return offerFreigabe;
	}

	/**
	 * @return the lesebestaetigungFehltVon
	 */
	public String getLesebestaetigungFehltVon() {
		return lesebestaetigungFehltVon;
	}

	/**
	 * @return the istStatusFinal
	 */
	public Boolean getIstStatusFinal() {
		return istStatusFinal;
	}

	/**
	 * @return the erstelltRolle
	 */
	public String getErstelltRolle() {
		return erstelltRolle;
	}

	/**
	 * @return the erstelltAm
	 */
	public Date getErstelltAm() {
		return erstelltAm;
	}

	/**
	 * @return the erstelltDurch
	 */
	public String getErstelltDurch() {
		return erstelltDurch;
	}

	/**
	 * @return the geaendertAm
	 */
	public Date getGeaendertAm() {
		return geaendertAm;
	}

	/**
	 * @return the geaendertDurch
	 */
	public String getGeaendertDurch() {
		return geaendertDurch;
	}

	/**
	 * @return the kulanzNeueBemerkung
	 */
	public Set<BCcKulanzNeueBemerkungEO> getKulanzNeueBemerkung() {
		return kulanzNeueBemerkung;
	}
}
