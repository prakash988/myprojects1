package com.bcpraha.prj.hdsm.dal.eo.reportarchiv;

import java.math.BigInteger;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcRolleEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcReportArchivEO}
 * </p>
 * <p>
 * Description: Report Archiv EO which map REPORT_ARCHIV database table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 9:30 AM
 */
@Entity
@Table(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ENTITY_NAME)
public class BCcReportArchivEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_REPORT_ARCHIV__NAME, unique = true)
	private Long idReportArchiv;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_REPORT_TYP__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_REPORT_TYP__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_REPORT_TYP__NULLABLE)
	private BCcReportTypEO reportTyp;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_REPORT_TYP__NULLABLE)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_REPORT_TYP__NAME)
	private Long idReportTyp;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_ROLLE__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_ROLLE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_ROLLE__NULLABLE)
	private BCcRolleEO benutzerRolle;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_ROLLE__NULLABLE)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_ROLLE__NAME)
	private Long idBenutzerRolle;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_DOKUMENT__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_DOKUMENT__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_DOKUMENT__NULLABLE)
	private BCcDokumentEO dokument;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_DOKUMENT__NULLABLE)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.ID_DOKUMENT__NAME)
	private Long idDokument;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.PARAMETER__NULLABLE)
	@Size(max = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.PARAMETER__LENGTH)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.PARAMETER__NAME)
	private String parameter;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.PARAMETER_BESCHREIBUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.PARAMETER_BESCHREIBUNG__LENGTH)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.PARAMETER_BESCHREIBUNG__NAME)
	private String parameterBeschreibung;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.BEMERKUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.BEMERKUNG__LENGTH)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.BEMERKUNG__NAME)
	private String bemerkung;

	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.DAUER__NULLABLE)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.DAUER__NAME)
	private BigInteger dauer;

	@Temporal(TemporalType.TIMESTAMP)
	@Nullable(value = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.DATENSTAND_DATUM__NULLABLE)
	@Column(name = BCcgDbMetadata.REPORT_ARCHIV_ENTITY.DATENSTAND_DATUM__NAME)
	private Date datenstandDatum;

	@Override
	protected Object getBusinessKey() {
		return idReportArchiv;
	}

	/**
	 * @return the idReportArchiv
	 */
	public Long getIdReportArchiv() {
		return idReportArchiv;
	}

	/**
	 * @param aIdReportArchiv the idReportArchiv
	 */
	public void setIdReportArchiv(Long aIdReportArchiv) {
		idReportArchiv = aIdReportArchiv;
	}

	/**
	 * @return the reportTyp
	 */
	public BCcReportTypEO getReportTyp() {
		return reportTyp;
	}

	/**
	 * @param aReportTyp the reportTyp
	 */
	public void setReportTyp(BCcReportTypEO aReportTyp) {
		reportTyp = aReportTyp;
		if (aReportTyp != null) {
			idReportTyp = aReportTyp.getIdReportTyp();
		}
	}

	/**
	 * @return the idReportTyp
	 */
	public Long getIdReportTyp() {
		return idReportTyp;
	}

	/**
	 * @param aIdReportTyp the idReportTyp
	 */
	public void setIdReportTyp(Long aIdReportTyp) {
		idReportTyp = aIdReportTyp;
	}

	/**
	 * @return the benutzerRolle
	 */
	public BCcRolleEO getBenutzerRolle() {
		return benutzerRolle;
	}

	/**
	 * @return the idBenutzerRolle
	 */
	public Long getIdBenutzerRolle() {
		return idBenutzerRolle;
	}

	/**
	 * @param aIdBenutzerRolle the idBenutzerRolle
	 */
	public void setIdBenutzerRolle(Long aIdBenutzerRolle) {
		idBenutzerRolle = aIdBenutzerRolle;
	}

	/**
	 * @param aBenutzerRolle the benutzerRolle
	 */
	public void setBenutzerRolle(BCcRolleEO aBenutzerRolle) {
		benutzerRolle = aBenutzerRolle;
		if (aBenutzerRolle != null) {
			idBenutzerRolle = aBenutzerRolle.getIdRolle();
		}
	}

	/**
	 * @return the dokument
	 */
	public BCcDokumentEO getDokument() {
		return dokument;
	}

	/**
	 * @param aDokument the dokument
	 */
	public void setDokument(BCcDokumentEO aDokument) {
		dokument = aDokument;
		if (dokument != null) {
			idDokument = aDokument.getIdDokument();
		}
	}

	/**
	 * @return the idDokument
	 */
	public Long getIdDokument() {
		return idDokument;
	}

	/**
	 * @param aIdDokument the idDokument
	 */
	public void setIdDokument(Long aIdDokument) {
		idDokument = aIdDokument;
	}

	/**
	 * @return the parameter
	 */
	public String getParameter() {
		return parameter;
	}

	/**
	 * @param aParameter the parameter
	 */
	public void setParameter(String aParameter) {
		parameter = aParameter;
	}

	/**
	 * @return the parameterBeschreibung
	 */
	public String getParameterBeschreibung() {
		return parameterBeschreibung;
	}

	/**
	 * @param aParameterBeschreibung the parameterBeschreibung
	 */
	public void setParameterBeschreibung(String aParameterBeschreibung) {
		parameterBeschreibung = aParameterBeschreibung;
	}

	/**
	 * @return the bemerkung
	 */
	public String getBemerkung() {
		return bemerkung;
	}

	/**
	 * @param aBemerkung the bemerkung
	 */
	public void setBemerkung(String aBemerkung) {
		bemerkung = aBemerkung;
	}

	/**
	 * @return the dauer
	 */
	public BigInteger getDauer() {
		return dauer;
	}

	/**
	 * @param aDauer the dauer
	 */
	public void setDauer(BigInteger aDauer) {
		dauer = aDauer;
	}

	/**
	 * @return the datenstandDatum
	 */
	public Date getDatenstandDatum() {
		return datenstandDatum;
	}

	/**
	 * @param aDatenstandDatum the datenstandDatum
	 */
	public void setDatenstandDatum(Date aDatenstandDatum) {
		datenstandDatum = aDatenstandDatum;
	}

}
