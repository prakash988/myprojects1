package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpHaendlerVertragEO}
 * </p>
 * <p>
 * Description: Haendler Vertrag EO for external import
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 2019-09-17 12:16
 */

@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.ENTITY_NAME)
public class BCcVExtImpHaendlerVertragEO extends BCcCommonEO {

	@EmbeddedId
	private BCcVExtImpHaendlerVertragIdEO extImpHaendlerVertragPK;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_BEZEICHNUNG__NAME)
	private String vertragArtBezeichnung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.IST_AKTIV__NAME)
	private Boolean aktiv;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.DATUM_BEGINN__NAME)
	private Date datumBeginn;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.DATUM_ENDE__NAME)
	private Date datumEnde;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.BEMERKUNG__NAME)
	private String bemerkung;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.DATE_INS__NAME)
	private Date dateIns;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.DATE_UPD__NAME)
	private Date dateUpd;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.DATE_DEL__NAME)
	private Date dateDel;

	@Column(name = BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.DATE_CHG__NAME)
	private Date dateChg;

	/**
	 * Default constructor
	 */
	public BCcVExtImpHaendlerVertragEO(){
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return extImpHaendlerVertragPK;
	}

	/**
	 * @return the extImpHaendlerVertragPK
	 */
	public BCcVExtImpHaendlerVertragIdEO getExtImpHaendlerVertragPK() {
		return extImpHaendlerVertragPK;
	}

	/**
	 * @return the vertragArtBezeichnung
	 */
	public String getVertragArtBezeichnung() {
		return vertragArtBezeichnung;
	}

	/**
	 * @return the aktiv
	 */
	public Boolean getAktiv() {
		return aktiv;
	}

	/**
	 * @return the datumBeginn
	 */
	public Date getDatumBeginn() {
		return datumBeginn;
	}

	/**
	 * @return the datumEnde
	 */
	public Date getDatumEnde() {
		return datumEnde;
	}

	/**
	 * @return the bemerkung
	 */
	public String getBemerkung() {
		return bemerkung;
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

	/**
	 * @return the dateChg
	 */
	public Date getDateChg() {
		return dateChg;
	}

}
