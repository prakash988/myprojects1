package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

import org.hibernate.annotations.NamedQuery;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCsNamedQueries;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerVertragEO}
 * </p>
 * <p>
 * Description: Haendler Vertrag EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 2019-09-17 11:38
 */
@Entity
@Table(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.ENTITY_NAME)
@NamedQuery(name = BCsNamedQueries.NQ_GET_HAENDLER_VERTRAG_LIST,
		query = "select h.sapNummer, hv.vertragArtId "
				+ "from BCcHaendlerVertragEO hv left join BCcHaendlerEO h with hv.idHaendler = h.idHaendler")
public class BCcHaendlerVertragEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.ID_HAENDLER_VERTRAG__NAME, unique = true)
	private Long idHaendlerVertrag;

	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_ID__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_ID__NAME)
	private Long vertragArtId;

	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_BEZEICHNUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_BEZEICHNUNG__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.VERTRAG_ART_BEZEICHNUNG__NAME)
	private String vertragArtBezeichnung;

	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.IST_AKTIV__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.IST_AKTIV__NAME)
	private Boolean aktiv;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.DATUM_BEGINN__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.DATUM_BEGINN__NAME)
	private Date datumBeginn;

	@Temporal(TemporalType.DATE)
	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.DATUM_ENDE__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.DATUM_ENDE__NAME)
	private Date datumEnde;

	@Nullable(BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.BEMERKUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.BEMERKUNG__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_VERTRAG_ENTITY.BEMERKUNG__NAME)
	private String bemerkung;

	/**
	 * @brief Constructs {@link BCcHaendlerVertragEO}
	 */
	public BCcHaendlerVertragEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return idHaendlerVertrag;
	}

	/**
	 * @return the idHaendlerVertrag
	 */
	public Long getIdHaendlerVertrag() {
		return idHaendlerVertrag;
	}

	/**
	 * @param aIdHaendlerVertrag the idHaendlerVertrag
	 */
	public void setIdHaendlerVertrag(Long aIdHaendlerVertrag) {
		idHaendlerVertrag = aIdHaendlerVertrag;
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
	 * @return the vertragArtId
	 */
	public Long getVertragArtId() {
		return vertragArtId;
	}

	/**
	 * @param aVertragArtId the vertragArtId
	 */
	public void setVertragArtId(Long aVertragArtId) {
		vertragArtId = aVertragArtId;
	}

	/**
	 * @return the vertragArtBezeichnung
	 */
	public String getVertragArtBezeichnung() {
		return vertragArtBezeichnung;
	}

	/**
	 * @param aVertragArtBezeichnung the vertragArtBezeichnung
	 */
	public void setVertragArtBezeichnung(String aVertragArtBezeichnung) {
		vertragArtBezeichnung = aVertragArtBezeichnung;
	}

	/**
	 * @return the aktiv
	 */
	public Boolean getAktiv() {
		return aktiv;
	}

	/**
	 * @param aAktiv the aktiv
	 */
	public void setAktiv(Boolean aAktiv) {
		aktiv = aAktiv;
	}

	/**
	 * @return the datumBeginn
	 */
	public Date getDatumBeginn() {
		return datumBeginn;
	}

	/**
	 * @param aDatumBeginn the datumBeginn
	 */
	public void setDatumBeginn(Date aDatumBeginn) {
		datumBeginn = aDatumBeginn;
	}

	/**
	 * @return the datumEnde
	 */
	public Date getDatumEnde() {
		return datumEnde;
	}

	/**
	 * @param aDatumEnde the datumEnde
	 */
	public void setDatumEnde(Date aDatumEnde) {
		datumEnde = aDatumEnde;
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

}
