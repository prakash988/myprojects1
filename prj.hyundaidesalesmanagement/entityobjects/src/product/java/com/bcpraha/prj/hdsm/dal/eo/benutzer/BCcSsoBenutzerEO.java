package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcSsoBenutzerEO}
 * </p>
 * <p>
 * Description: External SSO benutzer EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 22 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.ENTITY_NAME)
public class BCcSsoBenutzerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.ID_SSO_BENUTZER__NAME, unique = true)
	private Long idSsoBenutzerName;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.USER_NAME__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.USER_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.USER_NAME__NAME)
	private String ssoUserName;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.GUID__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.GUID__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.GUID__NAME)
	private String guid;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.ID_BENUTZER__NAME)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.ID_BENUTZER__NULLABLE)
	private BCcBenutzerEO benutzer;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.VORNAME__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.VORNAME__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.VORNAME__NAME)
	private String vorName;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.NACHNAME__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.NACHNAME__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.NACHNAME__NAME)
	private String nachName;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.HAENDLER_NUMMER__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.HAENDLER_NUMMER__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.HAENDLER_NUMMER__NAME)
	private String haendlerNummer;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.EMAIL__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.EMAIL__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.EMAIL__NAME)
	private String email;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.TELEFON__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.TELEFON__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.TELEFON__NAME)
	private String telefon;

	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.FUNKTION_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.FUNKTION_CODE__NAME)
	private Integer funktionCode;

	@Size(max = BCcgDbMetadata.SSO_BENUTZER_ENTITY.FUNKTION_BEZEICHNUNG__LENGTH)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.FUNKTION_BEZEICHNUNG__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.FUNKTION_BEZEICHNUNG__NAME)
	private String funktionBezeichnung;

	@OneToMany(mappedBy = BCcgEOMetadata.SSO_BENUTZER_SSO_ROLLE_EO.SSO_BENUTZER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private Collection<BCcSsoBenutzerSsoRolleEO> ssoBenutzerRolleCollection = new ArrayList<>();

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.ERSTELLUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.ERSTELLUNG_DATUM__NAME)
	private Date erstellungDatum;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.SSO_BENUTZER_ENTITY.AENDERUNG_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.SSO_BENUTZER_ENTITY.AENDERUNG_DATUM__NAME)
	private Date aenderungDatum;


	/**
	 * Constructs {@link BCcSsoBenutzerEO}
	 */
	public BCcSsoBenutzerEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdSsoBenutzerName();
	}

	/**
	 * @return the idSsoBenutzerName
	 */
	public Long getIdSsoBenutzerName() {
		return idSsoBenutzerName;
	}

	/**
	 * @return the benutzer
	 */
	public BCcBenutzerEO getBenutzer() {
		return benutzer;
	}

	/**
	 * @param aBenutzer the benutzer to set
	 */
	public void setBenutzer(BCcBenutzerEO aBenutzer) {
		benutzer = aBenutzer;
	}

	/**
	 * @return the vorName
	 */
	public String getVorName() {
		return vorName;
	}

	/**
	 * @param aVorName the vorName to set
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
	 * @param aNachName the nachName to set
	 */
	public void setNachName(String aNachName) {
		nachName = aNachName;
	}

	/**
	 * @return the ssoUserName
	 */
	public String getSsoUserName() {
		return ssoUserName;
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
	 * @param aSsoUserName the ssoUserName
	 */
	public void setSsoUserName(String aSsoUserName) {
		ssoUserName = aSsoUserName;
	}

	/**
	 * @param aIdSsoBenutzerName the idSsoBenutzerName
	 */
	public void setIdSsoBenutzerName(Long aIdSsoBenutzerName) {
		idSsoBenutzerName = aIdSsoBenutzerName;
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
	 * @return the funktionBezeichnung
	 */
	public String getFunktionBezeichnung() {
		return funktionBezeichnung;
	}

	/**
	 * @param aFunktionBezeichnung the funktionBezeichnung
	 */
	public void setFunktionBezeichnung(String aFunktionBezeichnung) {
		funktionBezeichnung = aFunktionBezeichnung;
	}

	/**
	 * @return the ssoBenutzerRolleCollection
	 */
	public Collection<BCcSsoBenutzerSsoRolleEO> getSsoBenutzerRolleCollection() {
		return ssoBenutzerRolleCollection;
	}

	/**
	 * @return the guid
	 */
	public String getGuid() {
		return guid;
	}

	/**
	 * @param aGuid the guid
	 */
	public void setGuid(String aGuid) {
		guid = aGuid;
	}

	/**
	 * @return the erstellungDatum
	 */
	public Date getErstellungDatum() {
		return erstellungDatum;
	}

	/**
	 * @param aErstellungDatum the erstellungDatum
	 */
	public void setErstellungDatum(Date aErstellungDatum) {
		erstellungDatum = aErstellungDatum;
	}

	/**
	 * @return the aenderungDatum
	 */
	public Date getAenderungDatum() {
		return aenderungDatum;
	}

	/**
	 * @param aAenderungDatum the aenderungDatum
	 */
	public void setAenderungDatum(Date aAenderungDatum) {
		aenderungDatum = aAenderungDatum;
	}
}
