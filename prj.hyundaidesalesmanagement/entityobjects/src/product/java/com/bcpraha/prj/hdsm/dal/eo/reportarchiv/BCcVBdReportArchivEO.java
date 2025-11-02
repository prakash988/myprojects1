package com.bcpraha.prj.hdsm.dal.eo.reportarchiv;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVBdReportArchivEO}
 * </p>
 * <p>
 * Description: Report archiv EO which is mapping V_BD_REPORT_ARCHIV database view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/22/2019 5:20 PM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.ENTITY_NAME)
public class BCcVBdReportArchivEO extends BCcCommonEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.ID_REPORT_ARCHIV__NAME, unique = true)
	private Long idReportArchiv;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.REPORT_TYP_BEZEICHNUNG__NAME)
	private String reportTypBezeichnung;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.DATENSTAND_DATUM__NAME)
	private Date datenstandDatum;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.AUSGEFUEHRT_AM__NAME)
	private Date ausgefuehrtAm;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.AUSGEFUEHRT_DURCH__NAME)
	private String ausgefuehrtDurch;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.ROLLE_BEZEICHNUNG__NAME)
	private String rolleBezeichnung;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.PARAMETER__NAME)
	private String parameter;

	@Column(name = BCcgDbMetadata.V_BD_REPORT_ARCHIV_ENTITY.PARAMETER_BESCHREIBUNG__NAME)
	private String parameterBeschreibung;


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
	 * @return the reportTypBezeichnung
	 */
	public String getReportTypBezeichnung() {
		return reportTypBezeichnung;
	}

	/**
	 * @param aReportTypBezeichnung the reportTypBezeichnung
	 */
	public void setReportTypBezeichnung(String aReportTypBezeichnung) {
		reportTypBezeichnung = aReportTypBezeichnung;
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

	/**
	 * @return the ausgefuehrtAm
	 */
	public Date getAusgefuehrtAm() {
		return ausgefuehrtAm;
	}

	/**
	 * @param aAusgefuehrtAm the ausgefuehrtAm
	 */
	public void setAusgefuehrtAm(Date aAusgefuehrtAm) {
		ausgefuehrtAm = aAusgefuehrtAm;
	}

	/**
	 * @return the ausgefuehrtDurch
	 */
	public String getAusgefuehrtDurch() {
		return ausgefuehrtDurch;
	}

	/**
	 * @param aAusgefuehrtDurch the ausgefuehrtDurch
	 */
	public void setAusgefuehrtDurch(String aAusgefuehrtDurch) {
		ausgefuehrtDurch = aAusgefuehrtDurch;
	}

	/**
	 * @return the rolleBezeichnung
	 */
	public String getRolleBezeichnung() {
		return rolleBezeichnung;
	}

	/**
	 * @param aRolleBezeichnung the rolleBezeichnung
	 */
	public void setRolleBezeichnung(String aRolleBezeichnung) {
		rolleBezeichnung = aRolleBezeichnung;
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
}
