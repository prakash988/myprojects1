package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>Title: {@link BCcVBdBenutzerEO}</p>
 * <p>Description: Task for grid EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 658 $
 * @date 3.2.2013 20:08:58
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.ENTITY_NAME)
public class BCcVBdBenutzerEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.ID_BENUTZER__NAME, unique = true)
	private Long idBenutzer;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.SSO_GUID__NAME)
	private String ssoGuid;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.SSO_USER_NAME__NAME)
	private String ssoUserName;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.VORNAME__NAME)
	private String vorName;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.NACHNAME__NAME)
	private String nachName;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.EMAIL__NAME)
	private String email;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAENDLER_NAME__NAME)
	private String haendlerName;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAENDLER_ORT__NAME)
	private String ort;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAENDLER_AKTIV__NAME)
	private Boolean aktiv;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAUPT_HAENDLER_NUMMER__NAME)
	private String hauptHaendlerNummer;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAUPT_HAENDLER_NAME__NAME)
	private String hauptHaendlerName;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.TELEFON__NAME)
	private String telefon;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.FUNKTION_BEZEICHNUNG__NAME)
	private String funktionBezeichnungName;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.FUNKTION_CODE__NAME)
	private Integer funktionCode;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.SSO_ROLLEN__NAME)
	private String ssoRollen;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.SMS_ROLLEN__NAME)
	private String smsRollen;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.DISTRIKT_LISTE__NAME)
	private String distriktListe;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.REGION_LISTE__NAME)
	private String regionListe;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.HAENDLER_ART_BEZEICHNUNG__NAME)
	private String haendlerArt;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.ANGELEGT_AM__NAME)
	private Date angelegtAm;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.GEAENDERT_AM__NAME)
	private Date geaendertAm;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.LETZTER_LOGIN__NAME)
	private Date letzterLogin;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.SSO_AENDERUNG_DATUM__NAME)
	private Date ssoAenderungDatum;

	@Column(name = BCcgDbMetadata.V_BD_BENUTZER_ENTITY.SSO_ERSTELLUNG_DATUM__NAME)
	private Date ssoErstellungDatum;

	/**
	 * Constructs {@link BCcVBdBenutzerEO}
	 */
	public BCcVBdBenutzerEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdBenutzer();
	}

	/**
	 * @return the idBenutzer
	 */
	public Long getIdBenutzer() {
		return idBenutzer;
	}

	/**
	 * @param aIdBenutzer the idBenutzer
	 */
	public void setIdBenutzer(Long aIdBenutzer) {
		idBenutzer = aIdBenutzer;
	}

	/**
	 * @return the ssoGuid
	 */
	public String getSsoGuid() {
		return ssoGuid;
	}

	/**
	 * @param aSsoGuid the ssoGuid
	 */
	public void setSsoGuid(String aSsoGuid) {
		ssoGuid = aSsoGuid;
	}

	/**
	 * @return the ssoUserName
	 */
	public String getSsoUserName() {
		return ssoUserName;
	}

	/**
	 * @param aSsoUserName the ssoUserName
	 */
	public void setSsoUserName(String aSsoUserName) {
		ssoUserName = aSsoUserName;
	}

	/**
	 * @return the vorName
	 */
	public String getVorName() {
		return vorName;
	}

	/**
	 * @param aVorName the vorName
	 */
	public void setVorName(String aVorName) {
		vorName = aVorName;
	}

	/**
	 * @return the nachName
	 */
	public String getNachName() {
		return nachName;
	}

	/**
	 * @param aNachName the nachName
	 */
	public void setNachName(String aNachName) {
		nachName = aNachName;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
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
	 * @return the haendlerName
	 */
	public String getHaendlerName() {
		return haendlerName;
	}

	/**
	 * @param aHaendlerName the haendlerName
	 */
	public void setHaendlerName(String aHaendlerName) {
		haendlerName = aHaendlerName;
	}

	/**
	 * @return the ort
	 */
	public String getOrt() {
		return ort;
	}

	/**
	 * @param aOrt the ort
	 */
	public void setOrt(String aOrt) {
		ort = aOrt;
	}

	/**
	 * @return the haendlerArt
	 */
	public String getHaendlerArt() {
		return haendlerArt;
	}

	/**
	 * @param aHaendlerArt the haendlerArt
	 */
	public void setHaendlerArt(String aHaendlerArt) {
		haendlerArt = aHaendlerArt;
	}

	/**
	 * @return the dealerActive
	 */
	public Boolean getAktiv() {
		return aktiv != null ? aktiv : false;
	}

	/**
	 * @param aAktiv the dealerActive
	 */
	public void setAktiv(Boolean aAktiv) {
		aktiv = aAktiv;
	}

	/**
	 * @return the hauptHaendlerNummer
	 */
	public String getHauptHaendlerNummer() {
		return hauptHaendlerNummer;
	}

	/**
	 * @param aHauptHaendlerNummer the hauptHaendlerNummer
	 */
	public void setHauptHaendlerNummer(String aHauptHaendlerNummer) {
		hauptHaendlerNummer = aHauptHaendlerNummer;
	}

	/**
	 * @return the hauptHaendlerName
	 */
	public String getHauptHaendlerName() {
		return hauptHaendlerName;
	}

	/**
	 * @param aHauptHaendlerName the hauptHaendlerName
	 */
	public void setHauptHaendlerName(String aHauptHaendlerName) {
		hauptHaendlerName = aHauptHaendlerName;
	}

	/**
	 * @return the telefon
	 */
	public String getTelefon() {
		return telefon;
	}

	/**
	 * @param aTelefon the telefon
	 */
	public void setTelefon(String aTelefon) {
		telefon = aTelefon;
	}

	/**
	 * @return the funktionBezeichnungName
	 */
	public String getFunktionBezeichnungName() {
		return funktionBezeichnungName;
	}

	/**
	 * @param aFunktionBezeichnungName the funktionBezeichnungName
	 */
	public void setFunktionBezeichnungName(String aFunktionBezeichnungName) {
		funktionBezeichnungName = aFunktionBezeichnungName;
	}

	/**
	 * @return the funktionCode
	 */
	public Integer getFunktionCode() {
		return funktionCode;
	}

	/**
	 * @param aFunktionCode the funktionCode
	 */
	public void setFunktionCode(Integer aFunktionCode) {
		funktionCode = aFunktionCode;
	}

	/**
	 * @return the ssoRollen
	 */
	public String getSsoRollen() {
		return ssoRollen;
	}

	/**
	 * @param aSsoRollen the ssoRollen
	 */
	public void setSsoRollen(String aSsoRollen) {
		ssoRollen = aSsoRollen;
	}

	/**
	 * @return the smsRollen
	 */
	public String getSmsRollen() {
		return smsRollen;
	}

	/**
	 * @param aSmsRollen the smsRollen
	 */
	public void setSmsRollen(String aSmsRollen) {
		smsRollen = aSmsRollen;
	}

	/**
	 * @return the distriktListe
	 */
	public String getDistriktListe() {
		return distriktListe;
	}

	/**
	 * @param aDistriktListe the distriktListe
	 */
	public void setDistriktListe(String aDistriktListe) {
		distriktListe = aDistriktListe;
	}

	/**
	 * @return the regionListe
	 */
	public String getRegionListe() {
		return regionListe;
	}

	/**
	 * @param aRegionListe the regionListe
	 */
	public void setRegionListe(String aRegionListe) {
		regionListe = aRegionListe;
	}

	/**
	 * @return the angelegtAm
	 */
	public Date getAngelegtAm() {
		return angelegtAm;
	}

	/**
	 * @param aAngelegtAm the angelegtAm
	 */
	public void setAngelegtAm(Date aAngelegtAm) {
		angelegtAm = aAngelegtAm;
	}

	/**
	 * @return the geaendertAm
	 */
	public Date getGeaendertAm() {
		return geaendertAm;
	}

	/**
	 * @param aGeaendertAm the geaendertAm
	 */
	public void setGeaendertAm(Date aGeaendertAm) {
		geaendertAm = aGeaendertAm;
	}

	/**
	 * @return the letzterLogin
	 */
	public Date getLetzterLogin() {
		return letzterLogin;
	}

	/**
	 * @param aLetzterLogin the letzterLogin
	 */
	public void setLetzterLogin(Date aLetzterLogin) {
		letzterLogin = aLetzterLogin;
	}

	/**
	 * @return the ssoAenderungDatum
	 */
	public Date getSsoAenderungDatum() {
		return ssoAenderungDatum;
	}

	/**
	 * @param aSsoAenderungDatum the ssoAenderungDatum
	 */
	public void setSsoAenderungDatum(Date aSsoAenderungDatum) {
		ssoAenderungDatum = aSsoAenderungDatum;
	}

	/**
	 * @return the ssoErstellungDatum
	 */
	public Date getSsoErstellungDatum() {
		return ssoErstellungDatum;
	}

	/**
	 * @param aSsoErstellungDatum the ssoErstellungDatum
	 */
	public void setSsoErstellungDatum(Date aSsoErstellungDatum) {
		ssoErstellungDatum = aSsoErstellungDatum;
	}
}
